# Test Cases Guide

## What Is A Test Case?

A test case is a small piece of code written to check whether your program works correctly.

It works like this:

- Input: give some data
- Expected Output: what should come
- Actual Output: what your code gives

If both match, the test passes. If not, the test fails.

## Why Write Test Cases?

- to verify your code works correctly
- to catch bugs early
- to make future changes safely

## Where To Write Test Cases In IntelliJ?

This project uses:

- `src` for application code
- `test` for JUnit test cases

If the `test` folder is missing in another project:

1. Right-click the project name.
2. Click `New -> Directory`.
3. Name it `test`.
4. Right-click it and choose `Mark Directory as -> Test Sources Root`.

## How To Create A Test Case File

1. Right-click inside your class such as `TrainConsistManagementApp.java`.
2. Select `Generate -> Test`.
3. If IntelliJ shows a missing JUnit dependency, click `Fix`, then `OK`.
4. Write your test methods inside the generated test class under `test`.

## Test Code Basics

- `@Test` marks a test method
- `assertEquals(expected, actual)` checks exact values
- `assertTrue(condition)` checks that a condition is true

## How To Run Tests

### IntelliJ

- Run a single test from the green icon next to the method
- Or right-click `TrainConsistManagementAppTest` and choose Run

### Command Line

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -cp "lib\junit-4.13.1.jar;lib\hamcrest-core-1.3.jar" -d out src\*.java test\*.java
java -cp "out;lib\junit-4.13.1.jar;lib\hamcrest-core-1.3.jar" org.junit.runner.JUnitCore TrainConsistManagementAppTest
```

## How To Read Results

- Green means test passed
- Red means test failed
- IntelliJ and JUnit both show total tests, passed count, failed count, and error details

## Important Tips

- test both valid and invalid inputs
- keep test cases simple and clear
- one test should focus on one scenario

## Added Tests In This Repo

`test/TrainConsistManagementAppTest.java` currently verifies:

- safe cargo assignment
- unsafe cargo assignment
- console output from `validateAndAssign`
- overall `main` flow for UC15
