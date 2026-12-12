@chcp 65001 >nul
@echo off
if exist out rmdir /s /q out
if exist app.jar del app.jar
mkdir out
javac -d out ^
  src\Main.java ^
  src\collections\Task01Collections.java ^
  src\primes\PrimesGenerator.java src\primes\PrimesGeneratorTest.java src\primes\Task02Primes.java ^
  src\humans\Human.java src\humans\HumanComparatorByLastName.java src\humans\Task03Humans.java ^
  src\words\Task04WordFrequency.java ^
  src\mapswap\Task05MapSwap.java
if %errorlevel% neq 0 (echo ОШИБКА & exit /b 1)
jar cfm app.jar manifest.mf -C out .
echo ГОТОВО. java -jar app.jar