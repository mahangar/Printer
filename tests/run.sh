#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
javac --release 8 -d "$build" app/src/main/java/com/mostafa/labelprinter/TsplEncoder.java tests/TsplEncoderTest.java
java -cp "$build" com.mostafa.labelprinter.TsplEncoderTest
