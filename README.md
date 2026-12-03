## Інструкція запуску застосунку

**Вимоги:**
- Встановлений та запущений **Docker Desktop**
- **JDK 25** (для локальної збірки проєкту через Gradle Wrapper)

### 1. Клонування репозиторію

```sh
git clone https://github.com/qu4431/healthcheckapi.git
cd healthcheckapi
```

### 2. Збірка проєкту

Виконайте збірку застосунку та перевірку коду лінтером:

```sh
./gradlew build
```

### 3. Запуск через Docker Compose

Зберіть Docker-образ та підніміть контейнер у фоновому режимі:

```sh
docker compose up --build -d
```

### 4. Перевірка роботи API

Після запуску застосунок доступний за адресою `http://localhost:8080`. Перевірити ендпоінти можна через браузер, Postman або `curl`:

- **Liveness Probe** — перевірка життєздатності процесу:
  ```sh
  curl -i http://localhost:8080/healthz/live
  ```
  Очікувана відповідь (`200 OK`):
  ```json
  {"status": "alive","timestamp": "2026-12-03T15:30:00+00:00"}
  ```

- **Readiness Probe** — перевірка готовності сервісу приймати трафік:
  ```sh
  curl -i http://localhost:8080/healthz/ready
  ```
  Очікувана відповідь (`200 OK`):
  ```json
  {"status": "ready","database": "not_connected_yet","timestamp": "2026-12-03T15:30:00+00:00"}
  ```

### 5. Зупинка контейнера

Щоб зупинити та видалити контейнер, виконайте:

```sh
docker compose down
```
