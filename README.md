# LabelPrinter

Android app for printing PDF shipping and product labels directly to a paired Bluetooth Classic thermal printer using TSPL. Built for small shops that print PDFs from their phones rather than a desktop computer.

[راهنمای فارسی](docs/README.fa.md) · [Contributing](CONTRIBUTING.md) · [Changelog](CHANGELOG.md)

## Features

- Open a PDF from the system file picker or Android's Share menu.
- Print multi-page PDFs using one page per label, with bounded memory per page.
- Select a paired Bluetooth Classic (SPP) device and remember it locally.
- Configure DPI, width, height, gap, rotation and raster polarity.
- Send one SIZE/GAP header per batch to avoid repeated gap calibration.
- No cloud service or network permission needed. PDF rendering and Bluetooth transfer happen on the device.

## Compatibility

Android 7.0 (API 24) and later. Originally developed against the PT-260; other TSPL/SPP printers need device-specific testing. Bluetooth LE-only, ESC/POS and ZPL printers are not supported. The default 203 DPI, 99 × 50 mm, 2 mm gap, rotation and polarity reflect the original setup, not every printer.

## Install / build

Download the latest test pre-release from [Releases](https://github.com/mahangar/Printer/releases) (when published), or a debug APK from a successful [GitHub Actions build](https://github.com/mahangar/Printer/actions) or build locally with JDK 17, Android SDK 34 and Gradle 8.5:

```sh
gradle assembleDebug
```

The APK is at `app/build/outputs/apk/debug/app-debug.apk`. Debug APKs are for testing, not production signing/distribution. Only install APKs from a source you trust.

1. Pair the printer in Android Bluetooth settings.
2. Open LabelPrinter and choose the paired printer; grant Nearby devices access if requested.
3. Choose a PDF or share it to LabelPrinter.
4. Check label dimensions and use a one-page test before batch printing.
5. If the printed image is inverted, adjust the PT-260 polarity checkbox in Advanced settings.

The "sent" message means transmission completed; the app does not receive a paper/print-completion acknowledgement from the printer.

## Test

```sh
bash tests/run.sh
```

The pure Java encoder tests verify dimensions, bit order, row padding, configurable polarity, validation, and TSPL framing. GitHub Actions also builds the Android APK. Real printer compatibility and Android UI behavior require separate on-device testing.

## License

MIT. See [LICENSE](LICENSE). Third-party dependencies retain their own licenses.
