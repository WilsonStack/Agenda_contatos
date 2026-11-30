@echo off
rem V14.0.0 - Gera o executavel da Agenda de Contatos em dist\AgendaContatos.jar
rem Requisito: JDK instalado (comandos javac e jar no PATH).
rem Execute na raiz do projeto:  .\build.bat

setlocal
cd /d "%~dp0"

echo [1/4] Limpando pastas anteriores...
if exist build rmdir /s /q build
if exist dist rmdir /s /q dist
mkdir build\classes
mkdir dist\lib

echo [2/4] Compilando o codigo...
rem O javac encontra as demais classes pelo -sourcepath, a partir da Principal.
javac -encoding UTF-8 -cp "lib\*" -sourcepath src -d build\classes src\br\edu\principal\Principal.java
if errorlevel 1 (
    echo ERRO: a compilacao falhou.
    exit /b 1
)

echo [3/4] Copiando o driver do MySQL...
copy /y lib\*.jar dist\lib\ >nul
if errorlevel 1 (
    echo ERRO: nao foi possivel copiar o driver da pasta lib.
    exit /b 1
)

echo [4/4] Gerando o .jar...
jar --create --file dist\AgendaContatos.jar --manifest manifest.txt -C build\classes .
if errorlevel 1 (
    echo ERRO: nao foi possivel gerar o .jar.
    exit /b 1
)

echo.
echo Pronto! Arquivo gerado: dist\AgendaContatos.jar
echo Para executar (com o MySQL ligado):  java -jar dist\AgendaContatos.jar
endlocal
