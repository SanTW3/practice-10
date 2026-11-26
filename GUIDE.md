# Гайд по таблице оценивания ПР10

Вариант 21. Запуск sh run_selfcheck.sh, интерактивно sh run_selfcheck.sh --interactive.

## 1. Создание запроса

Показать DeliveryRequest; unit/23.
Сказать: Отрицательные параметры и NaN вызывают IllegalArgumentException.

## 2. Контракт интерфейса

Показать DeliveryPolicy.
Сказать: supports проверяет возможность, calculateCost вычисляет стоимость. Все четыре стратегии реализуют один контракт.

## 3. Поддержка STANDARD

Показать StandardCourierPolicy; unit/3–5.
Сказать: Вес 15 поддерживается, 25 не поддерживается, тип должен быть STANDARD.

## 4. Стоимость STANDARD

Показать StandardCourierPolicy; unit/6–7.
Сказать: 12 км дают 600, 5 км дают минимум 500.

## 5. Поддержка EXPRESS

Показать ExpressPolicy; unit/8–9.
Сказать: Максимальный вес 10 включён. 15 не поддерживается.

## 6. Стоимость EXPRESS

Показать ExpressPolicy; unit/10–11.
Сказать: 5 км и заказ 4000 дают 1040. 20 км и заказ 10000 дают 2100.

## 7. Самовывоз

Показать PickupPolicy; unit/1–2.
Сказать: Всегда supports=true, стоимость 0.

## 8. Фабрика

Показать DeliveryPolicyFactory; unit/12–14.
Сказать: Switch выбирает класс. Формулы находятся в политиках.

## 9. Полиморфный сервис

Показать DeliveryService.calculate; unit/15–18.
Сказать: Один алгоритм: получить политику, проверить supports, вызвать calculateCost.

## 10. Отказ доставки

Показать DeliveryService; unit/16.
Сказать: supports=false приводит к IllegalArgumentException.

## 11. Расширяемость

Показать DronePolicy и фабрика.
Сказать: DRONE добавлен без изменения алгоритма calculate.

## 12. enum

Показать DeliveryType.
Сказать: Типизированные константы исключают произвольные строки внутри расчёта.

## 13. record

Показать DeliveryRequest.
Сказать: Компоненты final, доступны type(), distanceKm(), weightKg(), orderAmount().

## 14. Изменение требования

Показать StandardCourierPolicy.supports.
Сказать: Для лимита 15 заменить 20 на 15, проверить 15 и 15.01. После демонстрации вернуть вариант 21.

## 15. Data-driven

Показать SelfCheck.data.
Сказать: Файл type;distanceKm;weightKg;orderAmount;expected. OK сравнивается с допуском 0.001, SKIP сравнивает причину.

## 16. Интерактивный режим

Показать SelfCheck.interactive.
Сказать: sh run_selfcheck.sh --interactive, ввести STANDARD;12;4.5;12000. Вывод cost=600.00.

## 17. Самопроверка

Показать SelfCheck.main.
Сказать: 25 unit и 9 CSV проверок, всего 34 PASS.

## 18. Анализ кода

Показать DECISIONS.md.
Сказать: Цепочка if-else по типам заменена интерфейсом, стратегиями и фабрикой.

## 19. Вариант

Показать unit/19–22.
Сказать: DRONE;20;5;0 даёт 4000. DRONE;20.01;5;0 отклоняется.

## 20. Четвёртая стратегия

Показать DronePolicy и addDroneCost.
Сказать: Часть Б принудительно создаёт DRONE-запрос из параметров исходного запроса.
