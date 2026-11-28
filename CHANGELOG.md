# Changelog

Все заметные изменения этого проекта описываются в этом файле.
Формат основан на [Keep a Changelog](https://keepachangelog.com/ru/1.1.0/),
версионирование соответствует [SemVer](https://semver.org/lang/ru/).

## [Unreleased]
## [1.1.0] - 2026-11-27

### Added
- Копирование строки версии в буфер обмена по нажатию.

### Fixed
- Строка версии теперь формируется через string resource (предупреждение Lint).

## [1.0.0] - 2026-11-26

### Added
- Варианты сборки staging и prod с разными applicationId и адресами API.
- Отдельные название и иконка для staging.
- Вывод версии и адреса API на главном экране.
- Подпись релизной сборки собственным ключом.
- Сборки AAB и APK.

### Changed
- Включены R8 (минификация, обфускация) и сжатие ресурсов.

### Security
- API-адреса и данные подписи вынесены в local.properties.

## [0.1.0] - 2026-11-10

### Added
- Первая рабочая версия приложения.

[Unreleased]: https://github.com/qbropro-dev/MyApp/compare/v1.0.0...HEAD
[[1.0.1]]: https://github.com/qbropro-dev/MyApp/compare/v0.1.0...v1.0.0
[2026-11-26]: https://github.com/qbropro-dev/MyApp/releases/tag/v0.1.0
[1.1.0]: https://github.com/qbropro-dev/MyApp/compare/v1.0.1...v1.1.0
[1.2.1]: https://github.com/qbropro-dev/MyApp/compare/v1.2.0...v1.2.1
