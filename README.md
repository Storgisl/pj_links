Простой сервис сокращения ссылок с лимитом переходов, TTL и UUID пользователей.

Функции

- Создание коротких ссылок

- Уникальные ссылки для каждого пользователя

- Лимит переходов и TTL

- Сохранение ссылок между перезапусками

- Редактирование лимита и TTL для владельца

- CLI интерфейс

Структура
```
pj_links/
├─ src/
│  ├─ com/example/linkshortener/
│  │  ├─ Main.java
│  │  ├─ config/AppConfig.java
│  │  ├─ model/Link.java
│  │  ├─ model/User.java
│  │  ├─ service/FileStorage.java
│  │  ├─ service/UserService.java
│  │  ├─ service/LinkService.java
│  │  └─ tests/*.java
├─ out/
├─ scripts/build.sh
├─ scripts/run.sh
├─ conf/application.properties
├─ storage.dat
├─ README.md
└─ .gitignore
```
Установка

    1. Убедитесь, что установлен Java JDK 11+

    2. Перейдите в папку scripts

```
cd pj_links/scripts
```
Соберите проект и запустите тесты:
```
bash build.sh
```
Запуск приложения:
```
bash run.sh
```
CLI

1 - Создать ссылку

2 - Перейти по ссылке

3 - Показать ссылки

4 - Удалить протухшие

5 - Изменить лимит/TTL

0 - Выход

Настройки
```
default.maxClicks=10
default.ttlSeconds=86400
```

