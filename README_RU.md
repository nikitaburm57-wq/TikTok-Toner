# TikTok Toner — стартовый Android-проект

Это отдельное приложение-компаньон, а не изменённый APK TikTok. Проект не внедряется в TikTok и не обходит его защиту.

## Сборка без Android Studio

1. Создай репозиторий на GitHub с названием `TikTok-Toner`.
2. Распакуй архив и загрузи всё его содержимое в корень репозитория.
3. Открой вкладку **Actions** в репозитории.
4. Если GitHub попросит разрешить Actions, нажми **I understand my workflows, go ahead and enable them**.
5. Выбери workflow **Build TikTok Toner APK** и нажми **Run workflow**.
6. Дождись зелёной галочки завершения сборки.
7. Открой завершённый запуск workflow и скачай артефакт **TikTok-Toner-debug**.
8. Распакуй скачанный ZIP. APK находится внутри как `app-debug.apk`.

## Требования
- Android 7.0 или новее (API 24+).
- Для облачной сборки Android Studio на компьютере не нужна.

## Пакет
`com.tiktok.toner`
