# Changelog

## 1.1.0

- Render and transmit PDF labels one page at a time instead of retaining the entire rendered batch.
- Fix partial-byte raster row padding and make printer polarity configurable.
- Validate printer dimensions and DPI before allocating bitmaps.
- Prevent duplicate print starts in the same activity, handle missing Bluetooth permission and distinguish successful data transfer from confirmed physical printing.
- Provide a bundled printer icon.
- Add hardware-independent encoder regression tests and continuous integration checks.

Physical printer validation of these changes is still required.

## 1.0

- Initial Android label printing app with paired Bluetooth TSPL printers.
- PDF sharing, multiple pages, configurable label dimensions, gap, DPI and rotation.
