#!/usr/bin/env node
//
// Created by BONNe
// Copyright - 2026
//
// Builds release branches and uploads their jars to Modrinth and CurseForge.
//
//   node publish.mjs                      dry run for every release branch: builds, prints what would be uploaded
//   node publish.mjs 1.20.1 26.3-fabric   only the given branches
//   node publish.mjs --publish            builds and uploads
//
// Options:
//   --publish           upload; without it nothing is sent anywhere
//   --skip-build        use jars already in build/publish instead of building
//   --modrinth-only     upload only to Modrinth
//   --curseforge-only   upload only to CurseForge
//   --type=<type>       release (default), beta or alpha
//   --sync-body         also replace the Modrinth project description with README.md of the last branch
//
// Environment:
//   MODRINTH_TOKEN, CURSEFORGE_TOKEN        API tokens (needed only with --publish)
//   MODRINTH_PROJECT, CURSEFORGE_PROJECT    project slug/id and numeric project id, if not set in CONFIG below
//   GRADLE_USER_HOME                        where the Gradle wrapper distributions are (default ~/.gradle)
//   JAVA_17_HOME, JAVA_21_HOME, JAVA_25_HOME
//                                           JDKs to run Gradle with (default JAVA_HOME)
//
// Each branch is built from its committed state in a temporary git worktree, so local changes are never published
// and the current checkout is left alone. ./libs is copied into the worktree for unpublished Animal Pen builds.
// Uploads are recorded in .publish-state.json, so a rerun skips files that are already up.
//


import { spawnSync, execFileSync } from 'node:child_process';
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { fileURLToPath } from 'node:url';


// ---------------------------------------------------------------------
// Section: Configuration
// ---------------------------------------------------------------------


const CONFIG = {
    modrinthProject: process.env.MODRINTH_PROJECT || '',
    curseforgeProject: process.env.CURSEFORGE_PROJECT || '',

    // Release branches, oldest first: uploads keep this order, so the newest version ends up on top.
    branches: [
        '1.18.2', '1.19', '1.19.2', '1.19.3', '1.19.4', '1.20.1',
        '1.20.1-fabric',
        '1.20.6-neoforge', '1.20.6-fabric',
        '1.21-neoforge', '1.21-fabric',
        '1.21.2-neoforge', '1.21.2-fabric',
        '1.21.4-neoforge', '1.21.4-fabric',
        '1.21.5-neoforge', '1.21.5-fabric',
        '1.21.6-neoforge', '1.21.6-fabric',
        '1.21.9-neoforge', '1.21.9-fabric',
        '1.21.11-neoforge', '1.21.11-fabric',
        '26.1-neoforge', '26.1-fabric',
        '26.2-neoforge', '26.2-fabric',
        '26.3-neoforge', '26.3-fabric',
    ],

    // Minecraft versions each build is listed for, by its minecraft_version. Missing ones list only themselves.
    gameVersions: {
        '1.21': ['1.21', '1.21.1'],
        '1.21.2': ['1.21.2', '1.21.3'],
        '1.21.6': ['1.21.6', '1.21.7', '1.21.8'],
        '1.21.9': ['1.21.9', '1.21.10'],
    },

    // Required mods, by loader. Modrinth takes project slugs, CurseForge takes project slugs too.
    dependencies: {
        forge: { modrinth: ['animalpens', 'alexs-mobs'], curseforge: ['animal-pens', 'alexs-mobs'] },
        neoforge: { modrinth: ['animalpens', 'alexs-mobs-continued'], curseforge: ['animal-pens', 'alexs-mobs-continued'] },
        fabric: {
            modrinth: ['animalpens', 'alexs-mobs-continued', 'fabric-api'],
            curseforge: ['animal-pens', 'alexs-mobs-continued', 'fabric-api'],
        },
    },
};

const LOADER_NAMES = { forge: 'Forge', neoforge: 'NeoForge', fabric: 'Fabric' };

const USER_AGENT = 'mod-publish-script/1.0';

const ROOT = path.dirname(fileURLToPath(import.meta.url));

const OUTPUT_DIR = path.join(ROOT, 'build', 'publish');

const STATE_FILE = path.join(ROOT, '.publish-state.json');


// ---------------------------------------------------------------------
// Section: Branch data
// ---------------------------------------------------------------------


function git(...args)
{
    return execFileSync('git', args, { cwd: ROOT, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024 });
}


function readProperties(text)
{
    const properties = {};

    for (const line of text.split(/\r?\n/))
    {
        const match = line.match(/^\s*([^#=\s][^=]*?)\s*=\s*(.*)$/);

        if (match)
        {
            properties[match[1]] = match[2].trim();
        }
    }

    return properties;
}


function describeBranch(branch)
{
    const properties = readProperties(git('show', `${branch}:gradle.properties`));
    const loader = branch.endsWith('-fabric') ? 'fabric' : branch.endsWith('-neoforge') ? 'neoforge' : 'forge';
    const minecraft = properties.minecraft_version;
    // Forge branches compile for Java 17 through their toolchain and have no java_version property.
    const java = Number(properties.java_version || 17);

    return {
        branch,
        loader,
        minecraft,
        java,
        modId: properties.mod_id,
        modName: properties.mod_name,
        modVersion: properties.mod_version,
        localAnimalPen: properties.animal_pens_local || '',
        gameVersions: CONFIG.gameVersions[minecraft] || [minecraft],
        versionNumber: `${properties.mod_version}+${minecraft}-${loader}`,
        displayName: `${properties.mod_name} ${properties.mod_version} (${LOADER_NAMES[loader]} ${minecraft})`,
        changelog: git('show', `${branch}:CHANGELOG_LATEST.md`),
        readme: git('show', `${branch}:README.md`),
        gradleVersion: git('show', `${branch}:gradle/wrapper/gradle-wrapper.properties`).
            match(/gradle-([0-9.]+)-(bin|all)\.zip/)[1],
    };
}


// ---------------------------------------------------------------------
// Section: Build
// ---------------------------------------------------------------------


function findGradle(version)
{
    const home = process.env.GRADLE_USER_HOME || path.join(os.homedir(), '.gradle');
    const dists = path.join(home, 'wrapper', 'dists');
    const executable = process.platform === 'win32' ? 'gradle.bat' : 'gradle';

    for (const kind of ['bin', 'all'])
    {
        const dir = path.join(dists, `gradle-${version}-${kind}`);

        if (!fs.existsSync(dir))
        {
            continue;
        }

        for (const hash of fs.readdirSync(dir))
        {
            const candidate = path.join(dir, hash, `gradle-${version}`, 'bin', executable);

            if (fs.existsSync(candidate))
            {
                return candidate;
            }
        }
    }

    throw new Error(`Gradle ${version} not found in ${dists}. Set GRADLE_USER_HOME, or download it once with a build.`);
}


function javaHome(version)
{
    const home = process.env[`JAVA_${version}_HOME`] || process.env.JAVA_HOME;

    if (!home)
    {
        throw new Error(`Set JAVA_${version}_HOME (or JAVA_HOME) to a JDK ${version}.`);
    }

    return home;
}


function build(info)
{
    const worktree = fs.mkdtempSync(path.join(os.tmpdir(), 'publish-'));

    git('worktree', 'add', '--detach', worktree, info.branch);

    try
    {
        if (fs.existsSync(path.join(ROOT, 'libs')))
        {
            fs.cpSync(path.join(ROOT, 'libs'), path.join(worktree, 'libs'), { recursive: true });
        }

        // Loom needs a newer JDK to run than the one the mod compiles for; the toolchain still compiles for info.java.
        const runtime = info.loader === 'fabric' ? 25 : info.java;
        const gradle = findGradle(info.gradleVersion);
        const result = spawnSync(`"${gradle}" build --console=plain`, {
            cwd: worktree,
            stdio: 'inherit',
            shell: true,
            env: { ...process.env, JAVA_HOME: javaHome(runtime) },
        });

        if (result.status !== 0)
        {
            throw new Error(`Build of ${info.branch} failed.`);
        }

        const libs = path.join(worktree, 'build', 'libs');
        const jar = fs.readdirSync(libs).find(name =>
            name.endsWith(`-${info.modVersion}.jar`) && name.startsWith(info.modId));

        if (!jar)
        {
            throw new Error(`No ${info.modVersion} jar in ${libs}.`);
        }

        fs.mkdirSync(OUTPUT_DIR, { recursive: true });
        fs.copyFileSync(path.join(libs, jar), path.join(OUTPUT_DIR, outputName(info)));
    }
    finally
    {
        removeWorktree(worktree);
    }
}


/**
 * Gradle can hold files in the worktree for a moment after the build, so deleting is retried.
 */
function removeWorktree(worktree)
{
    try
    {
        fs.rmSync(worktree, { recursive: true, force: true, maxRetries: 20, retryDelay: 500 });
    }
    catch (error)
    {
        console.warn(`    warning: could not delete ${worktree}: ${error.message}`);
    }

    git('worktree', 'prune');
}


function outputName(info)
{
    return `${info.modId}-${info.loader}-${info.minecraft}-${info.modVersion}.jar`;
}


// ---------------------------------------------------------------------
// Section: Modrinth
// ---------------------------------------------------------------------


const MODRINTH_API = 'https://api.modrinth.com/v2';


async function modrinth(method, url, body)
{
    const response = await fetch(MODRINTH_API + url, {
        method,
        headers: {
            ...(process.env.MODRINTH_TOKEN ? { 'Authorization': process.env.MODRINTH_TOKEN } : {}),
            'User-Agent': USER_AGENT,
            ...(body && !(body instanceof FormData) ? { 'Content-Type': 'application/json' } : {}),
        },
        body: body && !(body instanceof FormData) ? JSON.stringify(body) : body,
    });

    if (!response.ok)
    {
        throw new Error(`Modrinth ${method} ${url}: ${response.status} ${await response.text()}`);
    }

    return response.status === 204 ? null : response.json();
}


const modrinthIds = new Map();


async function modrinthProjectId(slug)
{
    if (!modrinthIds.has(slug))
    {
        modrinthIds.set(slug, (await modrinth('GET', `/project/${slug}`)).id);
    }

    return modrinthIds.get(slug);
}


async function uploadModrinth(info, file)
{
    const projectId = await modrinthProjectId(CONFIG.modrinthProject);
    const existing = await modrinth('GET', `/project/${projectId}/version`);

    if (existing.some(version => version.version_number === info.versionNumber))
    {
        return 'already on Modrinth';
    }

    const dependencies = [];

    for (const slug of CONFIG.dependencies[info.loader].modrinth)
    {
        dependencies.push({ project_id: await modrinthProjectId(slug), dependency_type: 'required' });
    }

    const form = new FormData();
    form.append('data', JSON.stringify({
        project_id: projectId,
        name: info.displayName,
        version_number: info.versionNumber,
        changelog: info.changelog,
        dependencies,
        game_versions: info.gameVersions,
        version_type: OPTIONS.type,
        loaders: [info.loader],
        featured: false,
        file_parts: ['file'],
        primary_file: 'file',
    }));
    form.append('file', new Blob([fs.readFileSync(file)]), path.basename(file));

    const version = await modrinth('POST', '/version', form);
    return `Modrinth version ${version.id}`;
}


// ---------------------------------------------------------------------
// Section: CurseForge
// ---------------------------------------------------------------------


const CURSEFORGE_API = 'https://minecraft.curseforge.com/api';


async function curseforge(url, init = {})
{
    const response = await fetch(CURSEFORGE_API + url, {
        ...init,
        headers: { 'X-Api-Token': process.env.CURSEFORGE_TOKEN || '', 'User-Agent': USER_AGENT },
    });

    if (!response.ok)
    {
        throw new Error(`CurseForge ${url}: ${response.status} ${await response.text()}`);
    }

    return response.json();
}


let curseforgeVersions;


/**
 * CurseForge takes numeric ids for Minecraft versions, loaders, Java versions and environments.
 */
async function curseforgeVersionIds(info)
{
    if (!curseforgeVersions)
    {
        const types = await curseforge('/game/version-types');
        const versions = await curseforge('/game/versions');
        const typeSlug = new Map(types.map(type => [type.id, type.slug]));
        curseforgeVersions = versions.map(version => ({ ...version, typeSlug: typeSlug.get(version.gameVersionTypeID) }));
    }

    const find = (name, isType, required = true) =>
    {
        const match = curseforgeVersions.find(version => version.name === name && isType(version.typeSlug || ''));

        if (!match && required)
        {
            throw new Error(`CurseForge has no game version "${name}".`);
        }

        return match?.id;
    };

    return [
        ...info.gameVersions.map(name => find(name, slug => slug.startsWith('minecraft-'))),
        find(LOADER_NAMES[info.loader], slug => slug === 'modloader'),
        find(`Java ${info.java}`, slug => slug === 'java'),
        find('Client', slug => slug === 'environment', false),
        find('Server', slug => slug === 'environment', false),
    ].filter(id => id !== undefined);
}


async function uploadCurseForge(info, file)
{
    const metadata = {
        displayName: info.displayName,
        changelog: info.changelog,
        changelogType: 'markdown',
        releaseType: OPTIONS.type,
        gameVersions: await curseforgeVersionIds(info),
        relations: {
            projects: CONFIG.dependencies[info.loader].curseforge.map(slug => ({ slug, type: 'requiredDependency' })),
        },
    };

    const form = new FormData();
    form.append('metadata', JSON.stringify(metadata));
    form.append('file', new Blob([fs.readFileSync(file)]), path.basename(file));

    const result = await curseforge(`/projects/${CONFIG.curseforgeProject}/upload-file`, { method: 'POST', body: form });
    return `CurseForge file ${result.id}`;
}


// ---------------------------------------------------------------------
// Section: Main
// ---------------------------------------------------------------------


const args = process.argv.slice(2);

const OPTIONS = {
    publish: args.includes('--publish'),
    skipBuild: args.includes('--skip-build'),
    modrinth: !args.includes('--curseforge-only'),
    curseforge: !args.includes('--modrinth-only'),
    syncBody: args.includes('--sync-body'),
    type: (args.find(arg => arg.startsWith('--type=')) || '--type=release').slice('--type='.length),
};

const unknown = args.filter(arg => arg.startsWith('--') &&
    !['--publish', '--skip-build', '--curseforge-only', '--modrinth-only', '--sync-body'].includes(arg) &&
    !arg.startsWith('--type='));

const branches = args.filter(arg => !arg.startsWith('--'));


function loadState()
{
    return fs.existsSync(STATE_FILE) ? JSON.parse(fs.readFileSync(STATE_FILE, 'utf8')) : {};
}


function saveState(state)
{
    fs.writeFileSync(STATE_FILE, JSON.stringify(state, null, 2) + '\n');
}


async function main()
{
    if (unknown.length > 0 || !['release', 'beta', 'alpha'].includes(OPTIONS.type))
    {
        throw new Error(`Unknown option: ${unknown.join(' ') || OPTIONS.type}. See the top of publish.mjs.`);
    }

    const selected = branches.length > 0 ? branches : CONFIG.branches;
    const notRelease = selected.filter(branch => !CONFIG.branches.includes(branch));

    if (notRelease.length > 0)
    {
        throw new Error(`Not a release branch: ${notRelease.join(', ')}. Release branches are in CONFIG.branches.`);
    }

    if (OPTIONS.publish)
    {
        const missing = [];

        if (OPTIONS.modrinth && !process.env.MODRINTH_TOKEN) missing.push('MODRINTH_TOKEN');
        if (OPTIONS.modrinth && !CONFIG.modrinthProject) missing.push('MODRINTH_PROJECT');
        if (OPTIONS.curseforge && !process.env.CURSEFORGE_TOKEN) missing.push('CURSEFORGE_TOKEN');
        if (OPTIONS.curseforge && !CONFIG.curseforgeProject) missing.push('CURSEFORGE_PROJECT');

        if (missing.length > 0)
        {
            throw new Error(`Set ${missing.join(', ')} to publish.`);
        }
    }

    const infos = selected.map(describeBranch);
    const state = loadState();

    for (const info of infos)
    {
        const file = path.join(OUTPUT_DIR, outputName(info));

        console.log(`\n=== ${info.branch}: ${info.displayName}`);
        console.log(`    version ${info.versionNumber}, Minecraft ${info.gameVersions.join(', ')}, Java ${info.java}`);

        if (info.localAnimalPen)
        {
            console.log(`    note: built against the local Animal Pen jar ${info.localAnimalPen}`);
        }

        if (!OPTIONS.skipBuild)
        {
            build(info);
        }

        if (!fs.existsSync(file))
        {
            throw new Error(`Missing ${file}. Build it first (run without --skip-build).`);
        }

        console.log(`    jar ${path.relative(ROOT, file)}`);

        const key = `${info.branch}@${info.versionNumber}`;
        state[key] ??= {};

        for (const [site, enabled, upload] of [
            ['modrinth', OPTIONS.modrinth, uploadModrinth],
            ['curseforge', OPTIONS.curseforge, uploadCurseForge]])
        {
            if (!enabled)
            {
                continue;
            }

            if (state[key][site])
            {
                console.log(`    ${site}: already uploaded (${state[key][site]})`);
            }
            else if (!OPTIONS.publish)
            {
                console.log(`    ${site}: would upload (dry run)`);
            }
            else
            {
                state[key][site] = await upload(info, file);
                saveState(state);
                console.log(`    ${site}: ${state[key][site]}`);
            }
        }
    }

    if (OPTIONS.syncBody && OPTIONS.modrinth)
    {
        const readme = infos[infos.length - 1].readme;

        if (OPTIONS.publish)
        {
            await modrinth('PATCH', `/project/${await modrinthProjectId(CONFIG.modrinthProject)}`, { body: readme });
            console.log('\nModrinth description updated.');
        }
        else
        {
            console.log('\nWould update the Modrinth description (dry run).');
        }
    }

    if (!OPTIONS.publish)
    {
        console.log('\nDry run: nothing was uploaded. Add --publish to upload.');
    }
}


main().catch(error =>
{
    console.error(`\n${error.message}`);
    process.exit(1);
});
