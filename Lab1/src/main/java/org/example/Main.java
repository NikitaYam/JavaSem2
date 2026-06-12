package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Старт приложения Lab1");

        Person person = new Person("Никита", 21);
        JsonConverter converter = new JsonConverter();

        String json = converter.toJson(person);
        logger.info("JSON: {}", json);

        Person restored = converter.fromJson(json, Person.class);
        logger.info("Восстановленный объект: {}", restored);

        logger.info("Завершение приложения Lab1");
    }
}
