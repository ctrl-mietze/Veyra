# Third-party research, credits and source lineage

## Original codebase

Veyra Root is a separately maintained derivative of **Root My Galaxy Next**,
which in turn derives from **Root My Galaxy**. We acknowledge the original
authors and contributors; Veyra does not claim authorship of the entire
inherited codebase. Veyra is maintained as a separate GitHub repository.

- **[Root My Galaxy Next](https://github.com/rushiranpise/Root-My-Galaxy-Next)**:
  rushiranpise (Rushi Ranpise) and contributors.
  [Source baseline 81b82502](https://github.com/rushiranpise/Root-My-Galaxy-Next/tree/81b82502e3dd223bfa0a1a6c448e1c1339ff7d7b);
  [Apache-2.0 license](https://github.com/rushiranpise/Root-My-Galaxy-Next/blob/81b82502e3dd223bfa0a1a6c448e1c1339ff7d7b/LICENSE).
- **[Root My Galaxy](https://github.com/BuSung-dev/Root-My-Galaxy)**:
  BuSung-dev and contributors.
  [Apache-2.0 license](https://github.com/BuSung-dev/Root-My-Galaxy/blob/main/LICENSE).
- **Root My Galaxy Extended**: its contributors, as credited in the
  [upstream RMG-Next README](https://github.com/rushiranpise/Root-My-Galaxy-Next/blob/81b82502e3dd223bfa0a1a6c448e1c1339ff7d7b/README.md).
  The precise revision was not established in this review.

See [LICENSE](../LICENSE), [NOTICE](../NOTICE) and the
[upstream modification inventory](UPSTREAM_MODIFICATIONS.md).

## CVeyra and Shizuku-Next

CVeyra's existing attribution identifies parts of its privacy-module behavior,
package networking control research and ADB start-flow design as adapted from
[Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next).

Credit: rushiranpise and contributors to Shizuku-Next and original Shizuku.

Reference: [v14.0.13-next](https://github.com/rushiranpise/Shizuku-Next/tree/v14.0.13-next),
revision 876edaa54190d64ce9119c7a6b5c9d32ce5d8b91.
The [LICENSE at this exact revision](https://github.com/rushiranpise/Shizuku-Next/blob/876edaa54190d64ce9119c7a6b5c9d32ce5d8b91/LICENSE)
is Apache License 2.0. The earlier reference to GPLv3 in the CVeyra notice
was inaccurate for the repository-level license at this revision.
The corrected notice and exact license are included in [Android assets](../app/src/main/assets/third_party/).

## Other research references

The following sources are credited as research references, as listed in
Veyra's README, local research-source documentation or the upstream README:

- [p2p3p/GhostLock-for-OnePlus](https://github.com/p2p3p/GhostLock-for-OnePlus)
- [NanoTurtle1145/root-my-s24](https://github.com/NanoTurtle1145/root-my-s24)
- [yakidango-official/GhostLock-H80GT](https://github.com/yakidango-official/GhostLock-H80GT)
- [JoinChang/ghostlock-oneplus](https://github.com/JoinChang/ghostlock-oneplus)
- [sarabpal-dev/IonStack-S22U](https://github.com/sarabpal-dev/IonStack-S22U)
- [zenyxx-xd/RootMyVivo](https://github.com/zenyxx-xd/RootMyVivo)
- [zenyxx-xd/RootMyVivo-Payloads](https://github.com/zenyxx-xd/RootMyVivo-Payloads)
- [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)
- [ZProtons/android_kernel_vivo_kona](https://github.com/ZProtons/android_kernel_vivo_kona)
- [rushiranpise/Root-My-Galaxy-Payloads](https://github.com/rushiranpise/Root-My-Galaxy-Payloads)
- [BuSung-dev/Root-My-Galaxy-Payloads](https://github.com/BuSung-dev/Root-My-Galaxy-Payloads)

These acknowledgments do not imply that all of these projects' materials
are incorporated or licensed under Apache-2.0. Separate licenses and
permissions remain applicable to any reused materials.

## Distribution and scope

The Android assets contain the attribution and upstream license texts for
new APK builds. Previously signed releases are not retroactively altered.

This review covers the identified Root My Galaxy Next baseline, Root My
Galaxy lineage and the repository-level license at the referenced
Shizuku-Next revision. It is not a full clearance of each bundled binary,
kernel module, dependency, payload or other research source. Their
individual provenance and license requirements remain to be verified.
