# QA Automation Final Project (Java + Selenium + Appium)

Финальный проект курса. Автоматизированное тестирование веб-сайта **GitHub** и мобильного приложения **Wikipedia**.

## 🛠 Стек технологий
* **Язык:** Java 22
* **Сборщик:** Maven
* **Test Runner:** TestNG 7.8
* **Web:** Selenium WebDriver 4.27
* **Mobile:** Appium Java Client 9.3.0
* **Архитектура:** Page Object Model (POM)

---

## 📂 Структура проекта
* `src/test/java/com/example/pages` — Page Objects (описание страниц: `GitHubMainPage`, `WikiMainPage`).
* `src/test/java/com/example/tests` — Тестовые сценарии (`GitHubWebTests`, `WikiMobileTests`).
* `src/test/java/com/example/utils` — Базовые классы и настройки драйверов.
* `src/resources/wiki.apk` — Тестируемое приложение.

---

## 🌍 Часть 1. Веб-тесты (GitHub.com)
Проверяют базовую функциональность неавторизованной зоны GitHub.
Тесты настроены для работы в **Headless режиме** (поддержка Linux/WSL/CI) с установленным разрешением окна и User-Agent.

**Сценарии (4 теста):**
1.  **Поиск (Search):** Ввод запроса "Selenium" и проверка корректности URL результатов (`q=Selenium`).
2.  **Навигация (Navigation):** Переход в раздел "Pricing" через верхнее меню.
3.  **Логотип (Logo):** Проверка возврата на главную страницу при клике на логотип (Octocat).
4.  **UI (Sign In):** Проверка отображения кнопки "Sign in" (вход в систему).

**Запуск веб-тестов:**
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

## 📱 Часть 2. Мобильные тесты (Wikipedia Android)

### Тесты запускаются на эмуляторе Android (без необходимости доступа в интернет).

**Требования:**

* Установлен Appium Server (npm i -g appium).

* Установлен драйвер UiAutomator2 (appium driver install uiautomator2).

* Настроена переменная ANDROID_HOME.

* Запущен Эмулятор (Pixel 7, API 33 recommended).

### Сценарии (3 теста):

1. Позитивный поиск: Пропуск Onboarding, поиск "Java", проверка наличия результатов.

2. Негативный поиск: Ввод несуществующего запроса, проверка отсутствия результатов (пустой список).

3. Интерфейс: Ввод текста и очистка поля поиска кнопкой "Х".

### Запуск Mobile-тестов:

Запустите Appium Server в терминале:

```Bash
appium
```

Запустите класс 
```Bash
src/test/java/com/example/tests/mobile/WikiMobileTests.java через IntelliJ IDEA.
```

🏆 Результаты
Проект полностью соответствует критериям оценки:

✅ Реализовано 4 веб-сценария 

![image.png](image.png)


✅ Реализовано 3 мобильных сценария.


✅ Тесты стабильны (используются явные ожидания WebDriverWait).

✅ Код структурирован по Page Object Model.

✅ Настроена гибкая конфигурация (appWaitActivity) для стабильного запуска на эмуляторах.
