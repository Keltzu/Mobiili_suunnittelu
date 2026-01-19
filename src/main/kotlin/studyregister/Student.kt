package studyregister

class Student(
    name: String,
    age: Int
) : Human(name, age) {

    private val courses = ArrayList<CourseRecord>()

    fun addCourse(course: CourseRecord) {
        courses.add(course)
    }

    fun weightedAverage(): Double {
        val totalCredits = courses.sumOf { it.credits }
        if (totalCredits == 0) return 0.0

        val weightedSum = courses.sumOf { it.grade * it.credits }
        return weightedSum / totalCredits
    }

    fun weightedAverage(courseName: String): Double? {
        val filtered = courses.filter { it.name == courseName }
        if (filtered.isEmpty()) return null

        val totalCredits = filtered.sumOf { it.credits }
        val weightedSum = filtered.sumOf { it.grade * it.credits }
        return weightedSum / totalCredits
    }

    fun weightedAverage(year: Int): Double {
        val filtered = courses.filter { it.yearCompleted == year }
        val totalCredits = filtered.sumOf { it.credits }
        if (totalCredits == 0) return 0.0

        val weightedSum = filtered.sumOf { it.grade * it.credits }
        return weightedSum / totalCredits
    }

    fun minMaxGrades(): Pair<Double, Double> {
        val min = courses.minOf { it.grade }
        val max = courses.maxOf { it.grade }
        return Pair(min, max)
    }

    fun coursesByName(courseName: String): List<CourseRecord> {
        return courses.filter { it.name == courseName }
    }
}
