class Weapon {
    var name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"

    fun showInfo() {
        println("Название: $name")
        println("Урон: $damage")
        println("Прочность: $durability")
        println("Тип: $type")
        println()
    }

    fun use() {
        if (durability <= 0) {
            println("Оружие сломано!")
            return
        }

        durability -= 10
        println("$name использовано. Осталось прочности: $durability")

        if (durability <= 0) {
            println("Оружие сломано!")
            durability = 0
        }
    }

    fun upgrade(bonus: Int) {
        damage += bonus
        println("$name улучшено! Новый урон: $damage")
    }
}

fun testWeapon() {
    val sword = Weapon()
    sword.name = "Меч воина"
    sword.damage = 25
    sword.type = "Острые"

    sword.showInfo()

    for (i in 1..5) {
        sword.use()
    }

    sword.upgrade(10)
    sword.showInfo()
}