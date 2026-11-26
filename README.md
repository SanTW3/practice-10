# Практическая работа 10

Интерфейсы полиморфизм и замена условной логики в Java. Резвухин Георгий, ЭФБО-17-25, вариант 21.

## Запуск

Требуется JDK 21+. Из папки проекта выполните sh run_selfcheck.sh.
Интерактивный запуск: sh run_selfcheck.sh --interactive.
Windows: run_selfcheck.bat и run_selfcheck.bat --interactive.
SelfCheck при любом FAIL возвращает код 1.

Вводите TYPE;distanceKm;weightKg;orderAmount, например DRONE;20;5;1000. Выход exit или пустая строка.

## Вариант

Вариант 21. Часть А добавляет DRONE, DronePolicy и ветвь фабрики. Дрон доступен при весе не больше 5 кг и расстоянии не больше 20 км, стоимость равна расстоянию, умноженному на 200. Часть Б добавляет addDroneCost(DeliveryService, DeliveryRequest), который создаёт запрос с типом DRONE и вызывает переданный сервис.

## Состав

src — исходники, data/sample.csv — данные, diagrams — DOT и PNG.
REPORT.docx — отчёт с результатами, DECISIONS.md — решения и ответы.
GUIDE.md — подготовка к защите. test-results.txt — фактический вывод.
Коммиты имеют префикс PR10:.

Репозиторий https://github.com/SanTW3/practice-10
