package org.example.lessons.lesson18.homework.devices

import org.example.lessons.homeworks.AbstractTemperatureOpenableEquipment

class Refrigerator : AbstractTemperatureOpenableEquipment() {
    override val maxTemperature: Int = 8
}
