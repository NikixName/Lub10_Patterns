# Лабораторная работа № 5. Шаблоны проектирования на готовом коде

**Вариант 4**

- Шаблоны для диаграммы классов: **Factory, Observer**
- Класс для правки: **StationDescriber**
- Новый элемент: **тип `BORDER` — «пограничная станция, таможенный контроль»**

---

## 1. Подготовка проекта

- Репозиторий склонирован из шаблона `stations-patterns` (форк/шаблон `NikixName/Lub10_Patterns`).
- Работа ведётся в ветке `lab5-lopatin`.
- До изменений команда `mvn test` показала: **11 тестов, 0 ошибок, 0 падений**.
- После изменений команда `mvn test` показывает: **12 тестов, 0 ошибок, 0 падений** (существующие тесты не изменялись).

---

## 2. Найденные шаблоны проектирования

### 2.1. Singleton (одиночка)

**Классы:** `Config`.

**Фрагмент кода:**

```java
private static Config instance;

private Config() {
}

public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}
```

**Признак:** закрытый (`private`) конструктор, статическое поле для хранения единственного экземпляра и статический метод `getInstance()`, который создаёт объект только при первом обращении и возвращает один и тот же экземпляр.

**Зачем нужен:** хранит общие настройки программы (название отделения дороги) в одном экземпляре, чтобы все части программы видели согласованные значения и нельзя было создать второй независимый объект настроек. Это подтверждается тестом `ConfigTest.configIsSingle()` (`assertSame`).

---

### 2.2. Factory (фабрика)

**Классы:** `StationFactory`, `Station`, `StationType`.

**Фрагмент кода:**

```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER:
            return new Station(name, type, 4);
        case FREIGHT:
            return new Station(name, type, 8);
        case SORTING:
            return new Station(name, type, 20);
```

**Признак:** статический метод `create(...)`, который по параметру-типу выбирает, какой объект построить, и возвращает готовый продукт. Детали создания (число путей для каждого типа, выброс исключения для неизвестного типа) скрыты внутри фабрики.

**Зачем нужен:** централизует создание станций и избавляет вызывающий код от знания конкретных параметров каждого типа. Например, в `Main` достаточно написать `StationFactory.create(StationType.SORTING, "Гомель-Сортировочный")`, не задумываясь о том, что у сортировочной станции 20 путей. При добавлении нового типа станции меняется фабрика, а не все места создания объектов.

---

### 2.3. Observer (наблюдатель)

**Классы:** `StationRegistry` (издатель), `StationListener` (подписчик), лямбда-подписчик в `Main` и тестах.

**Фрагмент кода:**

```java
public void subscribe(StationListener listener) {
    listeners.add(listener);
}

public void add(Station station) {
    stations.add(station);
    for (StationListener listener : listeners) {
        listener.stationAdded(station);
    }
}
```

**Признак:** список подписчиков (`listeners`), метод `subscribe()` для регистрации подписчика и цикл оповещения в `add()`, который вызывает `stationAdded(station)` у каждого подписчика. Подписчик реализует интерфейс `StationListener` с одним методом.

**Зачем нужен:** реестр станций не зависит от того, кто именно хочет получать уведомления. При добавлении новой станции автоматически оповещаются все подписчики (например, журнал в `Main` или сбор названий в тесте `PatternsTest.observerIsNotified()`). Новых подписчиков можно добавлять без изменения кода `StationRegistry`.

---

### 2.4. Strategy (стратегия)

**Классы:** `TariffStrategy` (интерфейс стратегии), `StandardTariff` и `DiscountTariff` (конкретные стратегии), `TariffCalculator` (контекст).

**Фрагмент кода:**

```java
public interface TariffStrategy {
    double cost(int wagons);
}

public void setStrategy(TariffStrategy strategy) {
    this.strategy = strategy;
}

public double calculate(int wagons) {
    return strategy.cost(wagons);
}
```

**Признак:** интерфейс с одним методом (`TariffStrategy.cost`), несколько его реализаций (`StandardTariff`, `DiscountTariff`) и контекст `TariffCalculator`, который хранит ссылку на стратегию и может подменять её через `setStrategy()` без изменения своего кода.

**Зачем нужен:** способ расчёта стоимости обработки вагонов вынесен в отдельные классы и может заменяться во время работы программы. Тест `PatternsTest.strategyChangesCost()` показывает, что один и тот же калькулятор с обычным тарифом даёт 150.0, а после подмены на льготный — 120.0. Чтобы добавить новый тариф, достаточно создать новый класс, реализующий `TariffStrategy`, не трогая `TariffCalculator`.

---

## 3. Диаграмма классов (Factory и Observer)

Диаграмма сохранена в файле [`docs/class-diagram.md`](docs/class-diagram.md) и выполнена в нотации Mermaid с подписями ролей:

- **Factory:** `StationFactory` — «Создатель (Factory)», `Station` — «Продукт (Product)», `StationType` — параметр выбора типа.
- **Observer:** `StationRegistry` — «Издатель (Subject / Publisher)», `StationListener` — «Подписчик (Observer)», конкретный подписчик — «ConcreteObserver».

---

## 4. Улучшение кода: замена цепочки `if` в `StationDescriber`

До правки метод `describe()` выбирал описание через длинную цепочку `if / else if` по значению `station.getType()`. При добавлении нового типа пришлось бы дописывать ещё одну ветку.

После правки описания хранятся в `EnumMap<StationType, String>` (реализация `Map<StationType, ...>`), которая заполняется в конструкторе `StationDescriber`. Метод `describe()` просто берёт описание по типу станции:

```java
String description = descriptions.get(station.getType());
if (description == null) {
    throw new IllegalArgumentException("Неизвестный тип");
}
return station.getName() + ": " + description;
```

Существующие тесты `StationDescriberTest` не изменялись и по-прежнему проходят: тексты описаний для `PASSENGER`, `FREIGHT`, `SORTING` совпадают с прежними.

---

## 5. Расширение программы: тип `BORDER`

Добавлен новый тип станции `BORDER`:

- в `StationType` добавлено значение `BORDER`;
- в `StationFactory.create()` добавлена ветка `case BORDER`, создающая станцию с 6 путями (существующие типы и их параметры не изменялись);
- в `StationDescriber` добавлено описание: `"пограничная станция, таможенный контроль"`.

Новый элемент не потребовал менять существующие форматы отчётов (`ReportPrinter`) и поведение существующих типов станций.

Для нового элемента написан один тест — `BorderStationTest.borderStationIsCreatedAndDescribed()`. Он проверяет, что фабрика создаёт станцию типа `BORDER` с 6 путями, а `StationDescriber` возвращает строку `"Брузги: пограничная станция, таможенный контроль"`.

---

## 6. Вывод

Замена цепочки `if` на таблицу описаний `Map<StationType, String>` сделала `StationDescriber` короче и понятнее: метод `describe()` теперь не зависит от количества типов станций и не разрастается при добавлении нового типа. Чтобы добавить тип, достаточно добавить одну запись в `Map` (а также значение в перечисление и правило в фабрику), тогда как в цепочке `if` пришлось бы искать нужное место и дописывать новую ветку, рискуя задеть уже работающие условия. Шаблон уменьшает связанность: логика описания отделена от логики выбора, а каждый тип легко проверить отдельным тестом. При этом существующие тесты остались без изменений и подтвердили, что поведение для старых типов сохранилось. В целом шаблоны проектирования упрощают сопровождение и расширение кода.
