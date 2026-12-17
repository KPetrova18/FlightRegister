# Регистър на полети

Java Swing приложение за показване, добавяне и изтриване на полети.
Данните се съхраняват в MS SQL Server, а Java се свързва чрез JDBC.

## Структура

- `src/FlightRegister.java` — графичен интерфейс (Swing).
- `src/Database.java` — връзка с MS SQL Server чрез JDBC.
- `src/FlightRepository.java` — добавяне и изтриване на полети.
- `database.sql` — създаване на базата и таблицата с полети.

## Демонстрация

[Видео с демонстрация ](https://youtu.be/pnuzfU17Aco)


## Стартиране на Mac

1. Стартирайте SQL Server и изпълнете `database.sql`.
2. В `src/Database.java` е зададен локален адрес `127.0.0.1:1435`.
3. Отворете терминал в папката `FlightRegister` и изпълнете:

```zsh
read -s 'FLIGHT_SQL_PASSWORD?Парола за SQL Server: '
```

Въведете паролата за `sa` и натиснете Enter. После изпълнете:

```bash
export FLIGHT_SQL_PASSWORD
mkdir -p bin
javac -encoding UTF-8 -d bin src/*.java && java -cp 'bin:lib/mssql-jdbc.jar' FlightRegister
```

Данните за автора са в **Меню → За проекта**.