package studyregister

class Major(
    val name: String
) {
    private val students = ArrayList<Student>()

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun stats(): Triple<Double, Double, Double> {
        val averages = students.map { it.weightedAverage() }

        val min = averages.min()
        val max = averages.max()
        val avg = averages.average()

        return Triple(min, max, avg)
    }

    fun stats(courseName: String): Triple<Double, Double, Double> {
        val averages = students.mapNotNull { student ->
            val courses = student.coursesByName(courseName)
            if (courses.isEmpty()) null
            else {
                val credits = courses.sumOf { it.credits }
                val sum = courses.sumOf { it.grade * it.credits }
                sum / credits
            }
        }

        val min = averages.min()
        val max = averages.max()
        val avg = averages.average()

        return Triple(min, max, avg)
    }
}
