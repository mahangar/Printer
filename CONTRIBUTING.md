# Contributing

Issues, reproducible printer compatibility reports and focused pull requests are welcome.

- Include Android version, printer model, DPI, paper dimensions, rotation and polarity when reporting printing bugs.
- Use synthetic sample PDFs. Do not upload labels with customer addresses, tracking numbers, private Bluetooth addresses or other personal data.
- Keep the existing PT-260 defaults unless there is a migration plan.
- Run `bash tests/run.sh` and `gradle assembleDebug`. Include real-device results when changing printer behavior and state when they are unavailable.
- Discuss larger changes in an issue before implementing them.

## Roadmap

- Test other TSPL printers and document verified compatibility.
- Add a print preview and explicit page-range selection.
- Improve UI localization and lifecycle handling.
- Add device-level integration tests.
