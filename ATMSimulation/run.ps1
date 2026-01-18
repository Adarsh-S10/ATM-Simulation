#!/usr/bin/env pwsh
Set-Location -Path $PSScriptRoot

# Compile sources into package directories
javac -d . *.java

if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed. Fix errors and retry."
    exit $LASTEXITCODE
}

# Run the app
java -cp . app.ATMApp
