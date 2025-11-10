#!/bin/bash
set -e

PROJECT_ROOT="$(dirname "$(realpath "$0")")/.."
OUT_DIR="$PROJECT_ROOT/out"

if [ ! -d "$OUT_DIR" ]; then
  echo "out/ не найден — сначала выполните build.sh"
  exit 1
fi

echo "Запуск LinkServiceTest..."
java -cp "$OUT_DIR" com.example.linkshortener.LinkServiceTest

echo "Запуск UserServiceTest..."
java -cp "$OUT_DIR" com.example.linkshortener.UserServiceTest

echo "Запуск IntegrationTest..."
java -cp "$OUT_DIR" com.example.linkshortener.IntegrationTest

echo "Все тесты выполнены успешно."

