$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$classesDir = Join-Path $root 'build/classes'
$jarPath = Join-Path $root 'lib/sqlite-jdbc-3.46.1.0.jar'
$slf4jApiJar = Join-Path $root 'lib/slf4j-api-2.0.13.jar'
$slf4jSimpleJar = Join-Path $root 'lib/slf4j-simple-2.0.13.jar'

if (-not (Test-Path $classesDir)) {
    throw 'Build the project first by running build.ps1.'
}

java --enable-native-access=ALL-UNNAMED -cp "$classesDir;$jarPath;$slf4jApiJar;$slf4jSimpleJar" com.example.simplecrud.App
