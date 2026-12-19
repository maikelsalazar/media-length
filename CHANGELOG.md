# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Fixed

- Formatting no longer depends on the default locale: hours and minutes are
  always written with ASCII digits, so formatted values can be parsed back.

## [0.1.0] - 2026-08-21

### Added

- Support for parsing media lengths in `S+`, `M+:SS`, and `H+:MM:SS` formats.
- Support for formatting non-negative `Duration` values as media lengths.
- Specific exceptions for parsing and formatting failures.
- Compatibility with Java 17 and later.
- Continuous integration testing on Java 17, 21, and 25.

[Unreleased]: https://github.com/maikelsalazar/media-length/compare/v0.1.0...HEAD
[0.1.0]: https://github.com/maikelsalazar/media-length/releases/tag/v0.1.0
