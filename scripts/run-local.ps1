param(
    [switch]$Build
)

$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path $PSScriptRoot -Parent
$settingsFile = Join-Path $projectRoot '.local\settings.json'
$propertiesFile = Join-Path $projectRoot '.local\application-local.properties'

if (!(Test-Path -LiteralPath $settingsFile) -or !(Test-Path -LiteralPath $propertiesFile)) {
    throw 'Local configuration is missing. Follow the README instructions for manual startup.'
}

$settings = Get-Content -LiteralPath $settingsFile -Raw | ConvertFrom-Json
$env:JAVA_HOME = $settings.javaHome
$javaExecutable = Join-Path $env:JAVA_HOME 'bin\java.exe'

# This helper starts only the isolated MySQL instance prepared for this project.
$listener = Get-NetTCPConnection -LocalPort $settings.mysqlPort -State Listen -ErrorAction SilentlyContinue
if (!$listener) {
    $mysqlArguments = @(('"--defaults-file=' + $settings.mysqlDefaultsFile + '"'), '--console')
    Start-Process -FilePath $settings.mysqlExecutable -ArgumentList $mysqlArguments -WindowStyle Hidden | Out-Null
    $mysqlReady = $false
    for ($attempt = 0; $attempt -lt 20; $attempt++) {
        if (Get-NetTCPConnection -LocalPort $settings.mysqlPort -State Listen -ErrorAction SilentlyContinue) {
            $mysqlReady = $true
            break
        }
        Start-Sleep -Milliseconds 500
    }
    if (!$mysqlReady) {
        throw 'The local MySQL instance did not become ready.'
    }
}

Push-Location $projectRoot
try {
    $jarPath = Join-Path $projectRoot 'target\eb7747u20221e121-0.0.1-SNAPSHOT.jar'
    if ($Build -or !(Test-Path -LiteralPath $jarPath)) {
        & (Join-Path $projectRoot 'mvnw.cmd') -B clean package
        if ($LASTEXITCODE -ne 0) {
            throw 'The Maven build failed.'
        }
    }
    $configurationUri = ([Uri]$propertiesFile).AbsoluteUri
    & $javaExecutable -jar $jarPath "--spring.config.additional-location=$configurationUri"
    if ($LASTEXITCODE -ne 0) {
        throw 'Application startup or execution failed. Review the preceding output.'
    }
} finally {
    Pop-Location
}
