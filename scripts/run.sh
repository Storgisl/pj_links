SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
ROOT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
BIN_DIR="$ROOT_DIR/bin"
CONF_FILE="$ROOT_DIR/conf/application.properties"

# Проверяем наличие собранных классов
if [ ! -d "$BIN_DIR" ]; then
  echo "Не найден каталог bin/ — сначала выполните scripts/build.sh"
  exit 1
fi

# Проверяем наличие конфигурации
if [ ! -f "$CONF_FILE" ]; then
  echo "Не найден файл конфигурации: $CONF_FILE"
  echo "Создайте его с параметрами по умолчанию, например:"
  echo "ttl.hours=24"
  echo "max.redirects=5"
  echo "notification.enabled=true"
  echo
fi

echo "Запуск Link Shortener..."
java -cp "$BIN_DIR" -Dapp.config="$CONF_FILE" com.example.linkshortener.Main
