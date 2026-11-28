
$ErrorActionPreference = "Stop"

$passed = 0
$failed = 0

function Test-Result {
    param(
        [string]$Name,
        [bool]$Condition
    )

    if ($Condition) {
        Write-Host "[PASS] $Name" -ForegroundColor Green
        $script:passed++
    } else {
        Write-Host "[FAIL] $Name" -ForegroundColor Red
        $script:failed++
    }
}

function Run-App {
    param([string[]]$Inputs)

    $output = $Inputs | java Main | Out-String

    if ($LASTEXITCODE -ne 0) {
        throw "Java application exited with an error."
    }

    return $output
}

Write-Host "`nASSIGNMENT TRACKER - AUTOMATED TESTS" -ForegroundColor Cyan
Write-Host "===================================="

javac Main.java Assignment.java

if ($LASTEXITCODE -ne 0) {
    throw "Compilation failed."
}

Test-Result "Java compilation" $true

# Prevent accidental modification of existing assignment data.
if (Test-Path assignments.txt) {
    throw "Existing assignment data detected. Run this in a fresh test clone."
}

$past = (Get-Date).AddDays(-3).ToString("yyyy-MM-dd")
$soon = (Get-Date).AddDays(2).ToString("yyyy-MM-dd")
$later = (Get-Date).AddDays(3).ToString("yyyy-MM-dd")
$future = (Get-Date).AddDays(20).ToString("yyyy-MM-dd")

$output = Run-App -Inputs @(
    "1", "Final Project", "CS193", $future,
    "1", "Quiz 5", "CS193", $past,
    "1", "Homework 10", "MA162", $soon,
    "1", "Java Project", "CS180", $later,
    "8"
)

Test-Result "Add assignments" (
    ([regex]::Matches(
        $output,
        "Assignment added successfully!"
    )).Count -eq 4
)

Test-Result "Storage file created" (
    Test-Path assignments.txt
)

$output = Run-App -Inputs @("2", "8")

Test-Result "Load saved assignments" (
    $output.Contains("Quiz 5") -and
    $output.Contains("Homework 10") -and
    $output.Contains("Java Project") -and
    $output.Contains("Final Project")
)

Test-Result "Sort assignments by deadline" (
    $output -match "1\. Quiz 5" -and
    $output -match "2\. Homework 10" -and
    $output -match "3\. Java Project" -and
    $output -match "4\. Final Project"
)

$output = Run-App -Inputs @("3", "3", "8")

Test-Result "Mark assignment completed" (
    $output.Contains("Assignment marked as completed!")
)

$output = Run-App -Inputs @("2", "8")

Test-Result "Completion status persists" (
    $output -match "Java Project[^\r\n]*Status: Completed"
)

$output = Run-App -Inputs @("4", "8")

Test-Result "Upcoming assignment filtering" (
    $output.Contains("Homework 10") -and
    !$output.Contains("Quiz 5") -and
    !$output.Contains("Java Project") -and
    !$output.Contains("Final Project")
)

$output = Run-App -Inputs @("5", "8")

Test-Result "Overdue assignment filtering" (
    $output.Contains("Quiz 5") -and
    !$output.Contains("Homework 10") -and
    !$output.Contains("Java Project") -and
    !$output.Contains("Final Project")
)

$output = Run-App -Inputs @("6", "cs193", "8")

Test-Result "Case-insensitive course filtering" (
    $output.Contains("Quiz 5") -and
    $output.Contains("Final Project") -and
    !$output.Contains("Homework 10") -and
    !$output.Contains("Java Project")
)

$output = Run-App -Inputs @("6", "XYZ", "8")

Test-Result "Nonexistent course handling" (
    $output.Contains("No assignments found for this course.")
)

$output = Run-App -Inputs @("7", "1", "8")

Test-Result "Pending assignment filtering" (
    $output.Contains("Quiz 5") -and
    $output.Contains("Homework 10") -and
    $output.Contains("Final Project") -and
    !$output.Contains("Java Project")
)

$output = Run-App -Inputs @("7", "2", "8")

Test-Result "Completed assignment filtering" (
    $output.Contains("Java Project") -and
    !$output.Contains("Quiz 5") -and
    !$output.Contains("Homework 10") -and
    !$output.Contains("Final Project")
)

$output = Run-App -Inputs @("99", "8")

Test-Result "Invalid menu input" (
    $output.Contains("Invalid choice")
)

$output = Run-App -Inputs @(
    "1", "Invalid Assignment", "CS193",
    "2026-02-30", "8"
)

Test-Result "Invalid date handling" (
    $output.Contains("Invalid date")
)

$output = Run-App -Inputs @(
    "1", "", "CS193", "8"
)

Test-Result "Empty assignment name handling" (
    $output.Contains("cannot be empty")
)

$output = Run-App -Inputs @("3", "99", "8")

Test-Result "Invalid assignment number handling" (
    $output.Contains("Invalid assignment number")
)

$output = Run-App -Inputs @("7", "9", "8")

Test-Result "Invalid status filter handling" (
    $output.Contains("Invalid choice")
)

$output = Run-App -Inputs @("3", "3", "8")

Test-Result "Already completed assignment handling" (
    $output.Contains("Assignment is already completed.")
)

Write-Host "`n===================================="
Write-Host "FINAL TEST RESULTS" -ForegroundColor Cyan
Write-Host "Passed: $passed" -ForegroundColor Green
Write-Host "Failed: $failed" -ForegroundColor Red
Write-Host "Total: $($passed + $failed)"

if ($failed -eq 0) {
    Write-Host "`nALL TESTS PASSED!" -ForegroundColor Green
} else {
    Write-Host "`nSome tests need attention." -ForegroundColor Yellow
}
