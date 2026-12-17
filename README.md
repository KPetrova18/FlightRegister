# Регистър на полети

Java Swing приложение за показване, добавяне и изтриване на полети.
Данните се съхраняват в MS SQL Server, а Java се свързва чрез JDBC.

## Стартиране на Mac

1. Стартирайте SQL Server и изпълнете `database.sql`.
2. В `src/Database.java` е зададен локален адрес `127.0.0.1:1435`.
   При друг адрес или порт променете JDBC адреса.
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