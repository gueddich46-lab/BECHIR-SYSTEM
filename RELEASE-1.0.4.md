# BECHIR SYSTEM ULTRA 1.0.4 — update candidate
Base: official ultra-v1.0.3 (7ad2dbbb76267bf4028e12051d27ada2ff5018d0).
Same package, label, signing key, navigation branding and design. Launcher icon matches the active store artwork.
- Validate settings and saved designs before restoring any media; reject unsupported backup formats and invalid values.
- Refresh date/Hijri date and battery while resumed; respect current clock time zone.
- Match normalized Arabic/French and package search in all drawer modes; correct orbit page boundaries.
- Build is not a release; no catalog change. Device tests: update over 1.0.3 without uninstalling, check default launcher, existing settings, correct icon, normal/world search, small orbit pages, backup export/restore, clock/battery and tablet.
- Backup restore still uses existing per-file atomic writes, not an all-files transaction. Full restoration remains subject to device testing.
