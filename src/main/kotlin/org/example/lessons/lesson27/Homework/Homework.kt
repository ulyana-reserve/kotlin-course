package org.example.lessons.lesson27.Homework
/*
Задание 1
Создай Enum со статусами прохождения теста (passed, broken, failed).

Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов.

Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.
 */
enum class testStatus {
    PASSED,
    FAILED,
    SKIPPED,
    BLOCKED,
    BROKEN
}
enum class RealEstate(val value: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    ROOM("Комната")
}
enum class Planet(
    val distance: Double,
    val mass: Double
) {
    MERCURY(2.33, 1000.0),
    VENUS(6.82, 111.3),
    EARTH(9.70, 5.55),
    MARS(5.27, 44.5),
    JUPITER(9.67, 89.55),
    SATURN(10.79, 9.5),
    URANUS(50.34, 96.6),
    NEPTUNE(49.77, 100.01)
}
//Задание 2
//Создай функцию, которая выводит на печать человекочитаемые
// названия типов недвижимости в порядке возрастания длины названия enum.
fun ex2() {
    println(
        RealEstate.entries
            .sortedBy { it.name.length }
            .map { it.value }
    )
}

/*
Задание 3
Создай функцию, которая принимает лямбду без аргументов
 и возвращаемого значения и возвращает Enum со статусом
 прохождения теста в зависимости от того как выполнится принятая лямбда:

если без исключений - PASSED
если будет AssertionError - FAILED
прочие исключения  - BROKEN
 */

fun test(fnc: () -> Unit): testStatus {
    return try {
        fnc()
        testStatus.PASSED
    } catch (e: AssertionError) {
        testStatus.FAILED
    } catch (e: Throwable) {
        testStatus.BROKEN
    }
}
/*
Задание 4
Создай функцию, которая принимает лямбду и возвращает enum планеты.
Лямбда должна принимать планету и возвращать булево значение. Лямбда
здесь выступает в качестве фильтра, который должен отфильтровать
список всех планет по какому-либо признаку (расстояние или вес).
Вернуть нужно первый элемент из отфильтрованного списка или выкинуть
исключение если список пустой.
 */
fun ex4(fnc: (Planet) -> Boolean): Planet {
    return Planet.entries
        .firstOrNull(fnc)
        ?: throw RuntimeException("Нет такой планеты")
}