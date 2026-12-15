# Public release checklist

Use this checklist to prepare the first stable macOS and Linux release and
its Steam distribution. The [Akropia Dev channel](development-builds.md)
delivers development builds. Public release checks remain open until the
team verifies the selected candidate.

For each candidate, record the owner, commit, version, artifact checksums and
links to the relevant reports in the release record. Keep account details and
credentials private. Block promotion on a failed check, a missing target
package or a version mismatch.

## Stable macOS and Linux release

### 1. Player guide and support

- [ ] Choose a working support and issue-reporting destination. Publish one
  dated, versioned English quickstart linked from product help and release
  notes. Describe Steam features only after verifying them in the client.
  Cover supported systems, installation, launch, updates, removal,
  known limitations and recovery. Keep development instructions separate.
- [ ] Walk through the first free-play session, including the main
  [controls](keyboard-shortcuts.md), [rules](game-rules.md), in-game help,
  saving, backup and [Continue](save-load-navigation.md). Test the guide
  from clean installations on both platforms. Check menu names, paths,
  screenshots, remedies and any promised offline links.
- [ ] Explain [local diagnostics](diagnostics.md). Logs are separate from
  saves. On macOS they are in `~/Library/Logs/Akropia`. Rotation keeps three
  files and uses a 5 MiB threshold. A single exception can exceed it. Messages
  can contain paths and player text, so ask players to review logs before
  sharing. Nothing is sent automatically.

### 2. macOS signing and installation

- [ ] Choose supported architectures, minimum macOS versions and the
  publisher's signing identity. Sign the app and nested runtime components
  with the required entitlements. Notarize and staple the distribution.
  Retain signing and Gatekeeper verification results.
- [ ] On each supported target, download the [package](distribution.md),
  install and open it normally through Finder. Check the bundled runtime,
  displayed version, graphics, audio, Save, Continue and exit. Exercise
  upgrade from a previous candidate and removal without losing saves.

### 3. Linux runtime compatibility

- [ ] Choose supported distributions, versions, architectures and display
  sessions. Record the bundled runtime and native requirements, including
  GTK, graphics, audio and the C library.
- [ ] On clean targets without a developer JDK, install the DEB or extract
  the archive as offered. Launch through each documented entry point.
  Exercise input, display, audio or mute, a [representative game journey](use-cases.md#souvisle-pruchody-beznou-hrou),
  Save, Continue, update and removal. For a missing dependency, capture the
  failure and fix the package or document a verified minimum.

### 4. Stable promotion and rollback

- [ ] Decide the version scheme, download channel, rollback retention and
  cross-version save policy. Define recovery for incompatible saves. The
  development policy on save migrations does not settle stable upgrades.
- [ ] Select an immutable candidate. Match the [regression evidence](development-builds.md),
  gameplay journeys, platform checks, guide, release notes, versions and
  checksums to that commit. Rehearse clean installation, upgrade and rollback
  to a known-good build while preserving saves and settings. Keep the Dev
  launcher on its own channel.
- [ ] After approval, publish the verified artifacts. Download them again,
  verify checksums and record the exact live build and documentation.

## Steam distribution

### 5. Product, permissions and rights

- [ ] Identify the publisher, authorized account owner and app permissions.
  Assign owners for agreements, fees, bank and tax tasks. Confirm approved
  pricing and regions, store languages, platforms, system requirements,
  content survey, ratings and disclosures against current partner guidance.
- [ ] Inventory shipped binaries, artwork, fonts, audio and notices with
  sources, rights, licenses and credits. Exclude developer files and the
  reference manual. Describe only features available in the candidate.

### 6. Store media

- [ ] Prepare capsules, library artwork and icons using the
  [visual brief](graphics.md#soucasne-zadani-vzhledu) and
  [SVG source requirements](graphics.md#zdrojovy-format-herni-grafiky). Keep editable sources,
  exports, rights and credits. Capture genuine screenshots of core activities
  and a legible gameplay trailer with sound and captions. Record the capture
  build and preserve the actual game UI.
- [ ] Check the current store templates, counts, formats, dimensions, safe
  areas, typography and language claims. Review every rendered asset and
  trailer scene against the approved product in the store preview.

### 7. Depots and launch

- [ ] Define explicit file lists and OS filters for each depot. Configure
  launch executables, permissions and working directories. Automate private
  branch uploads with SteamPipe and keep credentials outside the content.
- [ ] Record upload and build IDs, commit and checksums. Verify account
  access, installed files, version, save path and client launch using the
  bundled runtime. Keep the previous build selectable for rollback.

### 8. Installed-client checks

- [ ] For each supported platform, including the chosen Steam Linux Runtime,
  use a clean account and environment. Install, launch, play offline, save,
  continue, reconnect, update, verify files, reinstall and roll back.
- [ ] Record the build, OS, runtime and state before and after each transition.
  Check that external saves and settings survive and apply the agreed
  compatibility policy. Exercise recovery from rejected saves, missing
  permissions and missing libraries. Verify that diagnostics explain the failure.

### 9. Review, launch and support

- [ ] Assign final launch authority, support staffing and coverage period.
  Publish support links, a short FAQ and instructions for sharing diagnostics.
  Assign incident triage, patch and rollback responsibilities.
- [ ] Confirm current review requirements and waiting periods. Submit the
  store page and build through the authorized publisher account, resolve
  findings and rehearse final checks.
- [ ] After the publisher approves launch, verify public store visibility,
  package access, download and the exact installed version. Record the live
  build, early incidents and any recovery actions.
