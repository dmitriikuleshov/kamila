package com.example.pixeleaters.people.data

import com.example.pixeleaters.people.model.Person
import kotlinx.coroutines.delay

class PeopleDirectory {

    private companion object {
        const val NETWORK_DELAY_MS = 2000L
    }

    private val rows: List<Person> = buildList {
        add(Person(uid = 101, displayName = "Кузнецов Артём", labels = listOf("коллега", "продукт")))
        add(Person(uid = 102, displayName = "Смирнова Алиса", labels = listOf("друг", "универ")))
        add(Person(uid = 103, displayName = "Громов Никита", labels = listOf("коллега", "android")))
        add(Person(uid = 104, displayName = "Ильина Мария", labels = listOf("семья", "сестра")))
        add(Person(uid = 105, displayName = "Романов Павел", labels = listOf("друг", "шахматы")))
        add(Person(uid = 106, displayName = "Захарова Полина", labels = listOf("коллега", "дизайн")))
        add(Person(uid = 107, displayName = "Фадеев Сергей", labels = listOf("сосед", "дом")))
        add(Person(uid = 108, displayName = "Лебедева Ксения", labels = listOf("коллега", "qa")))
        add(Person(uid = 109, displayName = "Орлова Виктория", labels = listOf("друг", "путешествия")))
        add(Person(uid = 110, displayName = "Морозов Даниил", labels = listOf("коллега", "backend")))
        add(Person(uid = 111, displayName = "Соколов Игорь", labels = listOf("спорт", "зал")))
        add(Person(uid = 112, displayName = "Егорова Алина", labels = listOf("друг", "школа")))
        add(Person(uid = 113, displayName = "Крылов Максим", labels = listOf("коллега", "аналитика")))
        add(Person(uid = 114, displayName = "Васильева Юлия", labels = listOf("семья", "мама")))
        add(Person(uid = 115, displayName = "Никитин Олег", labels = listOf("коллега", "менеджер")))
        add(Person(uid = 116, displayName = "Петрова Диана", labels = listOf("друг", "фото")))
        add(Person(uid = 117, displayName = "Тихонов Андрей", labels = listOf("коллега", "devops")))
        add(Person(uid = 118, displayName = "Беляева Вера", labels = listOf("друг", "йога")))
        add(Person(uid = 119, displayName = "Комаров Денис", labels = listOf("коллега", "hr")))
        add(Person(uid = 120, displayName = "Калинина Надежда", labels = listOf("коллега", "бухгалтерия")))
    }

    suspend fun fetchAll(): Result<List<Person>> {
        delay(NETWORK_DELAY_MS)
        return Result.success(rows)
    }
}


