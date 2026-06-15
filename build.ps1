$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$libDir = Join-Path $root 'lib'
$buildDir = Join-Path $root 'build'
$classesDir = Join-Path $buildDir 'classes'
$srcDir = Join-Path $root 'src'
$jarPath = Join-Path $libDir 'sqlite-jdbc-3.46.1.0.jar'
$slf4jApiJar = Join-Path $libDir 'slf4j-api-2.0.13.jar'
$slf4jSimpleJar = Join-Path $libDir 'slf4j-simple-2.0.13.jar'
$downloadUrl = 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.1.0/sqlite-jdbc-3.46.1.0.jar'
$slf4jApiUrl = 'https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.13/slf4j-api-2.0.13.jar'
$slf4jSimpleUrl = 'https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/2.0.13/slf4j-simple-2.0.13.jar'

New-Item -ItemType Directory -Force -Path $libDir | Out-Null
New-Item -ItemType Directory -Force -Path $classesDir | Out-Null

@(
    @{ Path = $jarPath; Url = $downloadUrl },
    @{ Path = $slf4jApiJar; Url = $slf4jApiUrl },
    @{ Path = $slf4jSimpleJar; Url = $slf4jSimpleUrl }
) | ForEach-Object {
    if (-not (Test-Path $_.Path)) {
        Invoke-WebRequest -Uri $_.Url -OutFile $_.Path
    }
}

$sources = Get-ChildItem -Path $srcDir -Filter *.java -Recurse | ForEach-Object { $_.FullName }

if (-not $sources) {
    throw 'No Java source files were found.'
}

javac -encoding UTF-8 -cp "$jarPath;$slf4jApiJar;$slf4jSimpleJar" -d $classesDir $sources
