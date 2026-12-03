# Changelog

All notable changes to the Obvyr Gradle plugin are recorded here.

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the plugin uses [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.1.2] - 2026-12-03

### Fixed

- `OBVYR_TAGS`, `OBVYR_ATTACHMENT_PATHS`, `OBVYR_ENV_INCLUDE` and `OBVYR_REDACT_PATTERNS` are now read. Previously they were always ignored, because Gradle gives list settings an empty list rather than no value. An empty list in the build script now counts as not set, so the environment variable applies. A non-empty value in the build script still takes precedence.

## [1.1.1] - 2026-12-03

### Fixed

- `OBVYR_USER`, `OBVYR_API_URL`, `OBVYR_TIMEOUT` and `OBVYR_VERIFY_SSL` are now read. Previously the plugin's built-in defaults always took precedence, so every run was recorded under the operating-system username and these variables had no effect. Values set in the build script still take precedence over the environment.

## [1.1.0] - 2026-10-12

### Security

- The whole process environment is no longer uploaded. Previously `command.json` included every environment variable, including the agent key and any CI secrets, and output was uploaded unredacted. Only an allow-list of CI identifiers is now sent, `OBVYR_*` variables are never sent, and secrets are redacted from environment values, command arguments and output. See [What Is Sent](README.md#what-is-sent).

### Added

- `envMode` (`OBVYR_ENV_MODE`): `allowlist` (the default) or `none`.
- `envInclude` (`OBVYR_ENV_INCLUDE`): names of extra environment variables to send.
- `redactPatterns` (`OBVYR_REDACT_PATTERNS`): extra regular expressions to redact.
- `dryRun` (`OBVYR_DRY_RUN`): prints exactly what would be sent and makes no network call.

### Changed

- If you relied on specific environment variables appearing in Obvyr, add them to `envInclude`.

## [1.0.0] - 2026-03-19

### Added

- First public release. Submits test results, console output and JUnit XML reports from each Gradle `Test` task to Obvyr.

[Unreleased]: https://github.com/obvyrcom/obvyr-gradle/compare/v1.1.2...HEAD
[1.1.2]: https://github.com/obvyrcom/obvyr-gradle/compare/v1.1.1...v1.1.2
[1.1.1]: https://github.com/obvyrcom/obvyr-gradle/compare/v1.1.0...v1.1.1
[1.1.0]: https://github.com/obvyrcom/obvyr-gradle/compare/v1.0.0...v1.1.0
[1.0.0]: https://github.com/obvyrcom/obvyr-gradle/releases/tag/v1.0.0
