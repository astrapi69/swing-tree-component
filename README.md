# Overview

<div style="text-align: center">

[![Java CI with Gradle](https://github.com/astrapi69/swing-tree-component/actions/workflows/gradle.yml/badge.svg)](https://github.com/astrapi69/swing-tree-component/actions/workflows/gradle.yml)
[![Open Issues](https://img.shields.io/github/issues/astrapi69/swing-tree-component.svg?style=flat)](https://github.com/astrapi69/swing-tree-component/issues)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/swing-tree-component)](https://central.sonatype.com/artifact/io.github.astrapi69/swing-tree-component)
[![Javadocs](http://www.javadoc.io/badge/io.github.astrapi69/swing-tree-component.svg)](http://www.javadoc.io/doc/io.github.astrapi69/swing-tree-component)
[![MIT license](http://img.shields.io/badge/license-MIT-brightgreen.svg?style=flat)](http://opensource.org/licenses/MIT)
[![Donate](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)
[![Hits Of Code](https://hitsofcode.com/github/astrapi69/swing-tree-component?branch=main)](https://hitsofcode.com/github/astrapi69/swing-tree-component/view?branch=main)

</div>

This project holds a tree component for swing applications.

> Please support this project by simply putting a
> Github <!-- Place this tag where you want the button to render. -->
<a class="github-button" href="https://github.com/astrapi69/swing-tree-component" data-icon="octicon-star" aria-label="Star astrapi69/swing-tree-component on GitHub">
> Star ⭐</a>
>
> Share this library with friends on Twitter and everywhere else you can
>
> If you love this
> project [![donation](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)

## Note

No animals were harmed in the making of this library.

## License

The source code comes under the liberal MIT License, making swing-tree-component great for all types
of applications.

## gradle dependency

You can first define the version in the ext section and add than the following gradle dependency to
your
project `build.gradle` if you want to import the core functionality of swing-tree-component:

define version in file gradle.properties

```
swingTreeComponentVersion=${latestVersion}
```

or in build.gradle ext area

```
    swingTreeComponentVersion = "${latestVersion}"
```

then add the dependency to the dependencies area

```
    implementation("io.github.astrapi69:swing-tree-component:$swingTreeComponentVersion")
```

## Maven dependency

The library is on Maven Central. Check out [Maven Central](https://central.sonatype.com/artifact/io.github.astrapi69/swing-tree-component) for the latest release.

Add the following maven dependency to your project `pom.xml` if you want to import the core
functionality of
swing-tree-component:

Then you can add the dependency to your dependencies:

    <properties>
            ...
        <!-- swing-tree-component version -->
        <swing-tree-component.version>${latestVersion}</swing-tree-component.version>
            ...
    </properties>
            ...
        <dependencies>
            ...
            <!-- swing-tree-component DEPENDENCY -->
            <dependency>
                <groupId>io.github.astrapi69</groupId>
                <artifactId>swing-tree-component</artifactId>
                <version>${swing-tree-component.version}</version>
            </dependency>
            ...
        </dependencies>

## Compatibility

swing-tree-component 3 and 3.1 work only with model-data up to 3.1, because model-data 3.2 removed the
types their NodePanel calls; with model-data 3.2 or later use swing-tree-component 3.2 or later.

## Support this project

If swing-tree-component is useful to you, a star on [GitHub](https://github.com/astrapi69/swing-tree-component) helps others find it.
Sharing it or reporting a bug helps just as much.

If you would like to contribute financially, the channels are on the repository's Sponsor button, which
reads [.github/FUNDING.yml](.github/FUNDING.yml): GitHub Sponsors, Liberapay, Ko-fi and PayPal.

## Semantic Versioning

The versions of swing-tree-component are maintained with the Semantic Versioning guidelines.

Release version numbers will be incremented in the following format:

`<major>.<minor>.<patch>`

For detailed information on versioning you can visit
the [wiki page](https://github.com/lightblueseas/mvn-parent-projects/wiki/Semantic-Versioning).

## Releasing

What a release consists of, in the order it is run:

1. **One pull request** with the CHANGELOG entry and `projectVersion` without `-SNAPSHOT`
   (`docs: changelog for vX.Y, and the version that carries it`), the build green on it.
2. **The release gate** on the head of that pull request: the family's `library-gate.yml` in
   [astrapi69/astrapi69](https://github.com/astrapi69/astrapi69), started by `workflow_dispatch`, with
   mystic-crypt-ui as the consumer (`consumer_version_key=swing-tree-component-version`,
   `consumer_prepare=release-jar`), building and testing against the candidate.
3. **Tag the merge commit** `RELEASE-X.Y` (`git tag -a RELEASE-X.Y`, which is what `make tag-release` does,
   with the message `New release in version X.Y`) and push the tag. `publish.yml` uploads to the Central
   Portal, where the maintainer releases the deployment. A pushed tag is never moved or deleted; a failed
   run is fixed on the branch and re-run.
4. **`main` follows the release**: a fast-forward onto the tag where `main` is an ancestor,
   `git push origin "RELEASE-X.Y^{}:main"`, else a merge of the tag; never a force push, and
   `git diff RELEASE-X.Y main` stays empty.
5. **Verify on Central**: the pom, the jar and their `.asc`, and `gpg --verify` reporting the signing
   subkey.
6. **GitHub release** from the CHANGELOG entry, created as a draft with `--verify-tag` and published after
   the verification.
7. **Open the next cycle**: `projectVersion` to the next `-SNAPSHOT`, with an empty CHANGELOG heading.
8. **Bump drafts in the consumers**: in every repository of the family that declares swing-tree-component,
   a draft pull request that raises it to the release, so that a break shows the day the release appears.

## Want to Help and improve it? ###

The source code for swing-tree-component are on GitHub. Please feel free to fork and send pull
requests!

Create your own fork
of [astrapi69/swing-tree-component/fork](https://github.com/astrapi69/swing-tree-component/fork)

To share your
changes, [submit a pull request](https://github.com/astrapi69/swing-tree-component/pull/new/develop)
.

Don't forget to add new units tests on your changes.

## Contacting the Developers

Do not hesitate to contact the swing-tree-component developers with your questions, concerns,
comments, bug reports, or
feature requests.

- Feature requests, questions and bug reports can be reported at
  the [issues page](https://github.com/astrapi69/swing-tree-component/issues).

## Git hooks

The repository's git hooks live in `.githooks`: `commit-msg` where present, and `pre-commit`, which refuses a
commit whose files Spotless would format. Activate them once per clone or worktree:

```bash
git config core.hooksPath .githooks
```
