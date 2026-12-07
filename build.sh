#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p build
javac --release 17 -encoding UTF-8 -d build src/campusassist/*.java
jar --create --file CampusAssist.jar --main-class campusassist.Main -C build .
