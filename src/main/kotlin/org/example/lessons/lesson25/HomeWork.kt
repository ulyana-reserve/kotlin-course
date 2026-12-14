package org.example.lessons.lesson25

class HomeWork {
    // Задание 1. Создайте timeTracker: она принимает функцию, измеряет время её выполнения и возвращает результат в миллисекундах.
    fun ex1(fnc: () -> Any): Long {
        val start = System.currentTimeMillis()
        fnc()
        return System.currentTimeMillis() - start
    }

    // Задание 2. Создайте Employee и задайте email и department с помощью apply.
    fun main() {
        val em = Employee("Tania", 23, "QA Engineer").apply {
            email = "ta@gm.com"
            department = "dep1"
        }
    }

    // Задание 3. Создайте printPerson с with для форматированного вывода данных Person. Создайте Person, задайте email и вызовите printPerson через also.
    fun printPerson(person: Person) {
        with(person) {
            println("""
            Name: $name
            Age: $age
            Email: $email
        """.trimIndent())
        }
    }

    // Задание 6. Создайте nullable-расширение toEmployee: используйте let, чтобы преобразовать Person в Employee или вернуть null.
    fun Person?.toEmployee(position: String, depart: String): Employee? {
        return this?.let {
            Employee(it.name, it.age, position).apply {
                email = it.email
                department = depart
            }
        }
    }
}


fun main() {

    // Задание 4. Создайте Employee на основе Person с помощью with и задайте дополнительные поля.
    val person = Person("Andrew", 32).apply {
        email = "andrew@gm.com"
    }

    val employee = with(person) {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "dep2"
        }
    }

    // Задание 5. Перепишите создание Employee из Person, используя run.

    val person2 = Person("Andrew", 32).apply {
        email = "andrew@gm.com"
    }

    val employee2 = person.run {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "dep2"
        }
    }
}


