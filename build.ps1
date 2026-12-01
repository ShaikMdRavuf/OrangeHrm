# Clean and rebuild the OrangeHrm demo project
$ErrorActionPreference = "Stop"

$demoDir = "demo"
$targetDir = Join-Path $demoDir "target"
$targetClasses = Join-Path $targetDir "classes"
$targetTestClasses = Join-Path $targetDir "test-classes"
$mainSrc = Join-Path $demoDir "src\main\java"
$testSrc = Join-Path $demoDir "src\test\java"
$mainRes = Join-Path $demoDir "src\main\resources"
$testRes = Join-Path $demoDir "src\test\resources"
$javac = "C:\Program Files\Java\jdk-27\bin\javac.exe"

Write-Host "Cleaning target directories..."
if (Test-Path $targetClasses) { Remove-Item -Path $targetClasses -Recurse -Force }
if (Test-Path $targetTestClasses) { Remove-Item -Path $targetTestClasses -Recurse -Force }
New-Item -ItemType Directory -Path $targetClasses -Force | Out-Null
New-Item -ItemType Directory -Path $targetTestClasses -Force | Out-Null

Write-Host "Copying resources..."
if (Test-Path $mainRes) { Copy-Item -Path "$mainRes\*" -Destination $targetClasses -Recurse -Force }
if (Test-Path $testRes) { Copy-Item -Path "$testRes\*" -Destination $targetTestClasses -Recurse -Force }

Write-Host "Resolving dependencies..."
$dependencyJars = (Get-ChildItem -Path "C:\Users\shaik\.m2\repository" -Recurse -Filter "*.jar" | Where-Object { $_.Name -notmatch "sources|javadoc" } | ForEach-Object { $_.FullName }) -join ";"

Write-Host "Compiling main sources..."
$mainFiles = Get-ChildItem -Path $mainSrc -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }
& $javac --release 17 -cp $dependencyJars -d $targetClasses $mainFiles
if ($LASTEXITCODE -ne 0) { throw "Main source compilation failed with code $LASTEXITCODE" }

Write-Host "Compiling test sources..."
$testFiles = Get-ChildItem -Path $testSrc -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }
$testCp = "$targetClasses;$dependencyJars"
& $javac --release 17 -cp $testCp -d $targetTestClasses $testFiles
if ($LASTEXITCODE -ne 0) { throw "Test source compilation failed with code $LASTEXITCODE" }

Write-Host "Project rebuilt successfully!" -ForegroundColor Green

