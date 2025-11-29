class Group {
    var groupName: String = "Без названия"
    val students = mutableListOf<Student>()

    init {
        println("Создана группа")
    }

    fun addStudent(student: Student) {
        students.add(student)
        println("Студент ${student.name} добавлен в группу $groupName")
    }

    fun listStudents() {
        println("\nСтуденты группы $groupName:")
        for (student in students) {
            student.introduce()
        }
    }

    fun celebrateBirthdays() {
        println("\nВ группе $groupName празднуют дни рождения!")
        for (student in students) {
            student.haveBirthday()
        }
    }
}

fun testGroup() {
    val student1 = Student()
    student1.name = "Рома"
    student1.age = 18

    val student2 = Student()
    student2.name = "Эля"
    student2.age = 18

    val group = Group()
    group.groupName = "ИСП-233"

    group.addStudent(student1)
    group.addStudent(student2)
    group.listStudents()
    group.celebrateBirthdays()
    group.listStudents()
}