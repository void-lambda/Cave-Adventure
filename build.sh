#!/bin/bash

rm -rf build
rm -f CaveAdventure.jar
mkdir build

javac -encoding UTF-8 -d build src/*.java

cp -r res build/

echo "Main-Class: Main" > MANIFEST.MF

# Упаковываем JAR
jar cfm CaveAdventure.jar MANIFEST.MF -C build .

cp -r res .

rm -rf build
rm -f MANIFEST.MF

echo "CaveAdventure.jar assembled!"
echo "Run with: java -jar CaveAdventure.jar"