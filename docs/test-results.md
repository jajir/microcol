# Main test results

The repository badges show two groups from the latest full nightly or manually
requested regression of `main`: model/JUnit and full UI/support. The UI count is
the complete `akropia-test` selection, not the small pre-commit smoke selection.
Java compatibility checks still run separately on relevant pushes; their
[workflow status](https://github.com/jajir/microcol/actions/workflows/java-compatibility.yml?query=branch%3Amain)
is also visible in the repository README. Their repeated platform executions
are not added to the nightly model count.

Green requires complete passing reports for the displayed commit. Failed tests
and errors are red; skipped tests, missing reports, cancellation and a newer
`main` are amber. The badge's failed count includes assertion failures and test
errors; the report separates them. Missing results use “unknown”, never zero.
Counts in an incomplete run describe only the available reports. Completed XML
is written directly to the mounted result directory, so cancellation preserves
finished suites; a partially written XML file never hides other completed suites.

Every Pages build retrieves the latest attempted full run, including failures.
Skipped no-change nights retain the previous result. Full regression start and
completion also refresh Pages. A failed Pages deployment or image caching may
delay an update: use the linked Actions run for the authoritative current state.
No test-result commits are written to `main`.

The README links the full-regression workflow history without GitHub's generic
workflow badge: a successful planning-only invocation is not a new test pass.
The two test-count badges in the README report the actual model and UI results instead.
Since 2026-11-30, failed or incomplete nightly attempts require another full run;
only a complete successful regression can justify a later no-change skip.

Reports retain the compact counts and failed-case list for 90 days. Raw XML,
logs and UI screenshots are downloadable from the linked Actions run for 14 days;
downloading Actions artifacts requires signing in to GitHub. Expired or missing
summaries are explicitly unknown. See [nightly execution](development-builds.md#ci-filtering).

For a tests-only manual run, use [Full regression tests](development-builds.md#run-full-tests-manually)
and leave the publication option unchecked.

The live section below is generated during Pages publication from Actions
artifacts. A local documentation build contains this explanation only.

---
