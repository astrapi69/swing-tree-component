## Change log
----------------------

Version 4.1-SNAPSHOT
-------------

CHANGED:

- update of gradle to new version 9.9.4
- update of gradle plugins: spotless to version 8.12.0, version-catalog-update to 1.1.3, own-display and
  test-results-complete to 1.1, lombok to 9.8.3, versions to 0.67.0
- update of dependency lombok to new version 1.18.48, which is needed at compile time only
- update of dependencies commons-lang3 to version 3.22.0, component-model to 2.1, data-api to 5.1, icon-img-extensions
  to 4.2, miglayout-swing to 11.5.3, swing-base-components to 5.3.1, swing-model-components to 1.4 and tree-api to 2.2.1
- update of dependencies gen-tree to new major version 12, which needs Java 25 as this library does, swing-renderer to
  3.4 and swing-table-components to 4.1
- update of test dependency test-object to version 9.1
- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

FIXED:

- the module descriptor requires Lombok only to compile. Up to 4.0 it required it at run time as well, although no
  POM names it, so an application on the module path had to bring it. component-model 2.1 and swing-model-components
  1.4, which this library depends on, still require it

Version 4.0
-------------

A major release: `JTreeExtensions.getSelectedTreeNode` no longer answers with the node under the mouse pointer,
roboter leaves the dependencies, and the tree panel gains an icon field. It builds with swing-renderer 3.3 and
swing-table-components 4.0 and needs JDK 25 or newer, as 3.2 did.

BREAKING CHANGES:

- `JTreeExtensions.getSelectedTreeNode(JTree)`, and with it `getSelectedUserObject(JTree)`, returns the tree's
  selection only, an empty `Optional` when nothing is selected, whether or not the tree is showing. Until 3.3 it
  returned the node under the mouse pointer when nothing was selected, threw `IllegalComponentStateException` when
  the tree was not showing, and read that node at the screen's coordinates where the tree's own were meant. A caller
  that wants the node under the pointer calls the new `JTreeExtensions.getTreeNodeUnderPointer(JTree)`, which reads
  it in the tree's own coordinates and selects nothing (#35, PR #36)
- roboter leaves the runtime dependencies and the module descriptor: no class of the library uses it since #35. A
  project that got roboter through swing-tree-component and uses it declares roboter itself (PR #37)

ADDED:

- `NodePanel`, the panel behind "New node" and "Edit node", offers an icon field when its model is the new
  `IconNodeModel`, which extends `NodeModel` with `iconPath` and the `iconPathChoices` to pick from. The first entry
  of the combo box is empty and stands for no icon, read back as null. A plain `NodeModel` gives the panel as before
  (#38, PR #39)

CHANGED:

- the runtime dependency swing-renderer is 3.3 instead of 3.1: a leaf in a tree now shows its `iconPath` or
  `selectedIconPath`, the one a caller picks in the icon field of `NodePanel`, and an icon path that names no
  resource shows the default icon instead of making the painting throw (astrapi69/swing-renderer#24, PR #40)
- the runtime dependency swing-table-components is 4.0 instead of 3.2 (#31). 4.0 needs Java 25, removes 15 classes
  that swing-tree-component does not use, and its table models take `Map.Entry` and records of their own instead of
  silly-bean's `KeyValuePair`, `Triple` and `Quattro`; swing-tree-component links only against `GenericJTable`,
  `GenericTableModel`, `DynamicTableModel` and `DynamicTableColumnsModel`, which 4.0 keeps. With it silly-bean leaves
  the runtime class path, jobj-core is 10.0 and jobj-reflect 3. **Note:** a project that got silly-bean through
  swing-tree-component and uses its types declares silly-bean itself; one that uses swing-table-components through
  swing-tree-component reads the BREAKING CHANGES of swing-table-components 4.0

Version 3.3
-------------

CHANGED:

- the source of 3.2 is on GitHub (#9): the three commits it was built from had never been pushed. They are
  merged into develop as they were built; a rebuild of the release commit gives the jars on Central byte for
  byte, except the manifest's build time and build system
- a pre-commit hook refuses a commit whose files Spotless would format (#1)
- CI submits the Gradle dependency graph to GitHub (#3)
- .gitignore no longer hides /gradle (#5)
- the issue templates' front matter has its line breaks back (#7)
- publishing as in the rest of the family (#13): the Central Portal through the nmcp settings plugin, a
  release waiting for the maintainer (USER_MANAGED), the signing subkey through GPG_KEY_ID, signing that
  follows the key, a refused upload when only half of the key is set, and uploads only from CI, a release
  only from its RELEASE-* tag; CI and the dependency submission set up JDK 25, as publish.yml already did
- roboter 3, from 2: it brings randomizer 10.7 instead of 10.1, whose default generator was seeded with the
  current time (GHSA-395w-fmf5-xfj3, #17)
- the README names the family's funding channels, GitHub Sponsors, Liberapay, Ko-fi and PayPal, and no
  cryptocurrency address any more (#11); its dead badges and links are replaced (#15)

Version 3.2
-------------

Released to Maven Central on 2026-08-24, built with Gradle 9.7.0 for JDK 25 (class file major 69,
swing-tree-component-3.2.module).

**swing-tree-component 3.2 requires JDK 25 or newer, at build and at runtime.**

CHANGED:

- JDK 25, Gradle 9.7.0, a Gradle version catalog, and publishing through the Central Portal
- at runtime: roboter 2, gen-tree 11.1, menu-action 5.1, model-data 3.2.1, swing-base-components 5.1,
  swing-model-components 1.1, swing-renderer 3.1, swing-table-components 3.1, silly-collection 28.1,
  icon-img-extensions 4.1, miglayout-swing 11.4.3, commons-lang3 3.20.0 (swing-tree-component-3.2.module)

Version 3.1
-------------

CHANGED:

- update gradle to new version 8.5-rc-3
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.4
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.50.0
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' to new version 5.2.1
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.22.0
- update of dependency menu-action version to new version 3.4
- update of dependency gen-tree to new major version 9
- update of dependency swing-renderer in new minor version 3.1
- update of test dependency silly-io to new major version 3
- update of test dependency file-worker to new minor version 17.1
- update of test dependency test-object to new minor version 8.2
- update of test dependency junit-jupiter to new milestone version 5.10.1
- restructure of packages
- move factory classes to factory package
- moved extension classes to extension package

KNOWN ISSUES:

- works only with model-data up to 3.1, named afterwards: NodePanel calls LambdaModel#of with the interfaces
  SerializableSupplier and SerializableConsumer of io.github.astrapi69.model.api, which model-data 3.2 removed
  in a minor release. With model-data 3.2 or later on the class path, NodePanel fails at run time with
  NoClassDefFoundError or NoSuchMethodError; with model-data 3.2 or later use swing-tree-component 3.2 or
  later (measured 2026-11-18)

Version 3
-------------

ADDED:

- new class module-info.java that provides this library as a module
- new dependency swing-model-components in major version 1
- new test dependency awt-extensions in minor version 1.1

CHANGED:

- update of JDK to newer version 17
- update gradle to new version 8.3
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.3
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.48.0
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.21.0
- remove all classes and methods that are related to dependency 'org.swinglabs.swingx:swingx-all'
- remove of dependency swing-components
- update of dependency roboter in new major version 2
- update of dependency swing-base-components in new minor version 4.1
- update of dependency swing-table-components in new minor version 3.1
- update of dependency swing-renderer in new major version 3
- update of dependency model-data in new minor version 3.1
- update of dependency icon-img-extensions in new minor version 3.2
- update of dependency silly-collection to new major version 27
- update of test dependency file-worker to new major version 17

KNOWN ISSUES:

- works only with model-data up to 3.1, named afterwards: NodePanel calls LambdaModel#of with the interfaces
  SerializableSupplier and SerializableConsumer of io.github.astrapi69.model.api, which model-data 3.2 removed
  in a minor release. With model-data 3.2 or later on the class path, NodePanel fails at run time with
  NoClassDefFoundError or NoSuchMethodError; with model-data 3.2 or later use swing-tree-component 3.2 or
  later (measured 2026-11-18)

Version 2.6
-------------

ADDED:

- new dependency 'io.github.astrapi69:roboter' in major version 1

CHANGED:

- update of gradle to the new version 8.3
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.2.2
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.47.0
- update of dependency swing-components to new major version 8.1
- update of dependency gen-tree to new minor version 8.4
- update of dependency tree-api in new minor version 1.5
- update of dependency icon-img-extensions in new minor version 2.2
- update of dependency commons-lang in new minor version 3.13.0
- update of dependency swing-base-components in new minor version 2.7
- update of test dependency junit-jupiter to new milestone version 5.10.0

Version 2.5
-------------

ADDED:

- new factory method for create a new DefaultMutableTreeNode object
- new factory method for create a new DefaultMutableTreeNode object that can traverse and add in a recursive manner

CHANGED:

- update of gradle to new version 8.2-rc-1
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.46.0

Version 2.4
-------------

CHANGED:

- update of dependency swing-renderer version to new minor version 1.2

CHANGED:

- update of gradle to new version 8.1.1
- update of lombok version to 1.18.28
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 8.0.1
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' to new version 5.2.0
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.19.0
- update of dependency menu-action version to new minor version 2.7
- update of dependency swing-base-components to new minor version 2.4
- update of dependency silly-collection to new major version 21
- update of dependency gen-tree to new minor version 8.2
- update of dependency data-api to new minor version 4.1
- update of test dependency junit-jupiter to new milestone version 5.10.0-M1

Version 2.3
-------------

CHANGED:

- update of dependency menu-action version to new minor version 2.6
- update of dependency swing-components to new minor version 7.3
- update of dependency swing-base-components to new minor version 2.3
- update of dependency silly-collection to new minor version 20.3

Version 2.2
-------------

ADDED:

- new dependency tree-api in new minor version 1.2

CHANGED:

- update of gradle to new version 7.6
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 6.6.1
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.12.1
- update of gradle-plugin dependency 'com.github.ben-manes.versions.gradle.plugin' to new version 0.44.0
- update of dependency swing-base-components to new minor version 2.2
- update of dependency swing-table-components to new major version 2
- update of dependency data-api to new major version 4
- update of dependency gen-tree to new minor version 7.4
- update of dependency model-data version to new minor version 2.1
- update of dependency menu-actions version to new minor version 2.4
- update of dependency silly-collection to new minor version 20.2
- update of test dependency file-worker to new minor version 11.6

Version 2.1
-------------

CHANGED:

- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.11.0
- update of dependency swing-base-components to new minor version 2.1
- update of dependency gen-tree to new major version 7
- update of dependency model-data version to new major version 2
- update of dependency menu-actions version to new major version 2
- update of dependency swing-components to new minor version 7.2
- update of dependency icon-img-extensions to new major version 2
- update of test dependency file-worker to new minor version 11.3
- update of test dependency junit-jupiter to new minor version 5.9.1

Version 2
-------------

CHANGED:

- update of JDK to newer version 11
- update of gradle to new version 7.5.1
- update of gradle-plugin dependency 'io.freefair.gradle:lombok-plugin' to new version 6.5.1
- update of gradle-plugin dependency 'org.ajoberstar.grgit:grgit-gradle' to new version 5.0.0
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.10.0
- update of dependency visitor version to new major version 6
- update of dependency swing-components to new major version 7
- update of dependency miglayout-swing to new major version 11.0
- update of dependency silly-collection to new major version 20
- update of test dependency file-worker to new minor version 11.1
- update of test dependency silly-io to new minor version 2.1
- update of test dependency test-object to new minor version 7.1
- update of test dependency throwable to new minor version 2.3
- update of test dependency junit-jupiter to new minor version 5.9.0

Version 1.3
-------------

ADDED:

- new dependency io.github.astrapi69:swing-renderer in new minor version 1.1
- new dependency io.github.astrapi69:component-model in new major version 1

CHANGED:

- removed all related classes that was moved to its own repository
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new version 6.5.2

Version 1.2
-------------

ADDED:

- new factory class DefaultMutableTreeNodeFactory for create new DefaultMutableTreeNode objects
- new extension class DefaultMutableTreeNodeExtensions that can make copies of
  DefaultMutableTreeNode objects
- new panels with BaseTreeNode as model
- new dependency io.github.astrapi69:data-api in version 3.2.1 for the api from id generation
- new test dependency io.github.astrapi69:id-generate in version 1 for id generation
- generic id generator to the initialization methods of BaseTreeNode in factory class
  BaseTreeNodeFactory

CHANGED:

- update of gradle version to 7.4.2
- update of lombok version to new 1.18.24
- update of gradle-plugin dependency com.diffplug.spotless:spotless-plugin-gradle to new minor
  version 6.5.1
- update of gradle-plugin dependency io.freefair.gradle:lombok-plugin to new patch version 6.4.3
- update of dependency gen-tree to new minor version 6.1
- update of dependency icon-img-extensions to new minor version 1.2
- update of test dependency file-worker to new minor version 8.2
- update of test dependency silly-io to new minor version 1.9
- update of test dependency silly-collections to new minor version 18.2
- update of test dependency test-objects to new major version 6
- moved package 'io.github.astrapi69.swing.tree.content.panel' to '
  io.github.astrapi69.swing.tree.panel.content'

Version 1.1
-------------

ADDED:

- new class GenericTreeElement created
- new class GenericTreeNodeCellRenderer created
- new class TreeNodeGenericTreeElementWithContentPanel created
- new method for get the selected user object from a given JTree object
- new method for get the selected DefaultMutableTreeNode from a given Point object
- new method for copy the selected DefaultMutableTreeNode object
- new method factory method for create DefaultMutableTreeNode object
- new test dependency for icons org.freedesktop.tango:tango-icon-theme in patch version 0.8.90
- new test dependency for icons io.github.astrapi69:silk-icon-theme in major version 1

CHANGED:

- update of gradle version to 7.3.3
- update of gradle-plugin dependency com.github.ben-manes.versions.gradle.plugin to new version
  0.42.0
- update of dependency swing-base-components to new version 1.2
- update of dependency swing-table-components to new version 1.1
- update of dependency swing-components to new version 6
- moved PreferencesPanel from swing-components to this repository

Version 1
-------------

ADDED:

- new CHANGELOG.md file created
- all relevant classes from swing-components repository

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into
changelogs
