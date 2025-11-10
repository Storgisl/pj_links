#!/bin/bash
# === Компиляция проекта Link Shortener и запуск тестов ===

set -e

# Определяем корень проекта (один уровень выше скрипта)
PROJECT_ROOT="$(dirname "$(realpath "$0")")/.."

SRC_DIR="$PROJECT_ROOT/src"
OUT_DIR="$PROJECT_ROOT/out"

echo "Очистка старой сборки..."
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

echo "Поиск Java-файлов..."
find "$SRC_DIR" -name "*.java" > "$PROJECT_ROOT/sources.txt"

echo "Компиляция..."
javac -d "$OUT_DIR" @"$PROJECT_ROOT/sources.txt"

echo "=== Компиляция завершена ==="
echo "Запуск тестов..."

# Список тестов
TESTS=(
    "com.example.linkshortener.tests.UserServiceTest"
    "com.example.linkshortener.tests.LinkServiceTest"
    "com.example.linkshortener.tests.IntegrationTest"
)

for test in "${TESTS[@]}"; do
    echo "Запуск $test..."
    java -cp "$OUT_DIR" "$test"
done

echo "=== Все тесты пройдены ==="

