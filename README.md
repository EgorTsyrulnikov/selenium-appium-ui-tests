# Тестирование сервисов и приложений

Егор Цырульников

Проект проверяет [форму Selenium](https://www.selenium.dev/selenium/web/web-form.html) и приложение Wikipedia для Android. В пакете `pages` находятся локаторы, действия и явные ожидания. В `tests` описаны сценарии TestNG и управление сеансами. Maven подключает Selenium 4.27.0, Appium Java Client 9.4.0 и TestNG 7.10.2. Версии модулей Selenium согласованы через BOM.

## Веб-тесты

Нужны JDK 17 или выше, Maven 3.9, Microsoft Edge и доступ в интернет. Команды выполняются из каталога с pom.xml. При первом запуске Selenium Manager подбирает драйвер. Если загрузка ограничена, укажите путь к совместимому EdgeDriver.

```powershell
mvn test
mvn test "-Dvisible=true" "-Dwebdriver.edge.driver=C:\Tools\msedgedriver.exe"
```

По умолчанию окно скрыто. Параметр `-Dform.url` задаёт адрес формы. Перед каждым тестом страница открывается заново.

| Сценарий | Критерий |
| --- | --- |
| Отправка формы | Отображается Received!, значение текста передано в адресе |
| Возврат к списку страниц | Совпадают путь и заголовок |
| Раскрывающийся список | Для значений 1 и 3 выбраны One и Three (DataProvider) |
| Флажки | Можно независимо изменить оба состояния |
| Переключатели | Выбор второго снимает выделение с первого |

## Wikipedia на Android

Используется отдельный тестовый эмулятор с английским интерфейсом и доступом к английской Wikipedia. При запуске каждого сценария Appium сбрасывает данные приложения. Для проверки в GitHub Actions откройте Actions → Wikipedia Android → Run workflow. Конфигурация создаёт эмулятор egor-tsyrulnikov с Android 11 (API 30, x86_64). Журнал сервера и отчёты доступны в mobile-results.

Для локального запуска установите Android SDK с Platform Tools, Build Tools и Emulator. В Android Studio создайте и запустите такой же эмулятор. Задайте JAVA_HOME и ANDROID_HOME, добавьте platform-tools в PATH. Установите Node.js 24 с npm. В первом терминале выполните

```powershell
npm install -g appium@3.9.1
appium driver install uiautomator2@8.7.3
appium --address 127.0.0.1
```

Во втором терминале проверьте состояние устройства (device), загрузите [официальный APK](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk) и запустите тесты.

```powershell
adb devices
curl.exe -fL https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk -o wiki.apk
adb install -r wiki.apk
mvn test -Dsuite=WikipediaTest
```

При нескольких устройствах добавьте `-s emulator-5554` после adb и `-Dudid=emulator-5554` к команде Maven, подставив нужный номер. Адрес сервера задаётся через `"-Dappium.url=http://127.0.0.1:4723"`.

Проверяются выход из вводного экрана к поиску, очистка запроса Mars и появление статьи Saturn в выдаче. Для последнего сценария требуется ответ сервиса поиска. При смене версии APK могут измениться идентификаторы элементов.

## Отчёты

После выполнения откройте `target/surefire-reports/index.html`. В XML-файлах TEST-*.xml указаны длительность и результат каждого метода. Для сохранения результатов обоих наборов скопируйте отчёт до следующего запуска.

### Проверка на Android

[Журнал GitHub Actions](https://github.com/EgorTsyrulnikov/selenium-appium-ui-tests/actions/runs/51124391512) подтверждает выполнение трёх тестов на эмуляторе API 30 с JDK 17 за 24,38 с. Ошибок, падений и пропусков нет.

### Проверка в браузере

В Windows 11 с Edge 159.0.4402.55, JDK 26.0.1 и Maven 3.9.9 выполнены шесть проверок за 129,5 с. Ошибок, падений и пропусков нет. Для воспроизводимости задано окно 1600 × 1400 пикселей. При меньшей высоте браузер перехватывал нажатия на элементы формы.
