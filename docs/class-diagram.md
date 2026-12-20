# Диаграмма классов: Factory и Observer (вариант 4)

Диаграмма построена в нотации Mermaid. На GitHub она отображается автоматически; при необходимости её можно открыть в draw.io через **Arrange → Insert → Advanced → Mermaid** и вставить код из блока ниже.

```mermaid
classDiagram
    direction LR

    class StationFactory {
        <<Создатель (Factory)>>
        +create(StationType type, String name) Station$
    }

    class StationType {
        <<Тип продукта>>
        PASSENGER
        FREIGHT
        SORTING
        BORDER
    }

    class Station {
        <<Продукт (Product)>>
        -String name
        -StationType type
        -int tracks
        +getName() String
        +getType() StationType
        +getTracks() int
    }

    StationFactory ..> Station : создаёт
    StationFactory ..> StationType : выбирает по типу
    Station ..> StationType : имеет тип

    class StationRegistry {
        <<Издатель (Subject / Publisher)>>
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(StationListener listener) void
        +add(Station station) void
        +getStations() List~Station~
    }

    class StationListener {
        <<Подписчик (Observer), interface>>
        +stationAdded(Station station) void
    }

    class ConcreteListener {
        <<Конкретный подписчик (ConcreteObserver)>>
        +stationAdded(Station station) void
    }

    StationRegistry o-- "*" StationListener : хранит список подписчиков
    StationRegistry ..> StationListener : оповещает в цикле
    StationListener <|.. ConcreteListener : реализует
    StationRegistry o-- "*" Station : хранит
```

## Роли участников

| Шаблон | Роль | Класс/интерфейс | Назначение |
|---|---|---|---|
| Factory | Создатель (Factory) | `StationFactory` | Статический метод `create(StationType, String)` выбирает число путей и создаёт объект `Station`. |
| Factory | Продукт (Product) | `Station` | Готовая станция с названием, типом и числом путей. |
| Factory | Параметр выбора | `StationType` | Перечисление типов станций: `PASSENGER`, `FREIGHT`, `SORTING`, `BORDER`. |
| Observer | Издатель (Subject / Publisher) | `StationRegistry` | Хранит подписчиков, регистрирует их через `subscribe()` и рассылает уведомления при `add()`. |
| Observer | Подписчик (Observer) | `StationListener` | Интерфейс с методом `stationAdded(Station)`, который вызывается при добавлении станции. |
| Observer | Конкретный подписчик (ConcreteObserver) | Анонимный класс/лямбда в `Main`, тестовые слушатели | Реагирует на событие добавления станции (например, печатает название). |
