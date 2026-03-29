#!/bin/sh
# Maven Wrapper script - downloads and runs Maven
set -e

MAVEN_HOME="$HOME/.m2/wrapper/dists/apache-maven-3.9.6"
MAVEN_URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip"

if [ ! -f "$MAVEN_HOME/bin/mvn" ]; then
    echo "Downloading Maven 3.9.6..."
    mkdir -p "$MAVEN_HOME"
    TMPFILE=$(mktemp /tmp/maven-XXXXXX.zip)
    curl -fsSL "$MAVEN_URL" -o "$TMPFILE"
    unzip -qo "$TMPFILE" -d "$HOME/.m2/wrapper/dists/"
    rm "$TMPFILE"
    # unzip creates apache-maven-3.9.6 dir; move contents if nested
    if [ -d "$HOME/.m2/wrapper/dists/apache-maven-3.9.6/bin" ]; then
        MAVEN_HOME="$HOME/.m2/wrapper/dists/apache-maven-3.9.6"
    fi
fi

exec "$MAVEN_HOME/bin/mvn" "$@"
