package com.example.lib

fun main(){

    val students = mapOf(
        "Mhyk" to 95,
        "Steven" to 85,
        "Nikko" to 86,
        "Olympic" to 74,
        "Rock" to 73
    )

    println("Highest Grade: ${students.maxByOrNull { it.value }}")
    println("Lowest Grade: ${students.minByOrNull { it.value}}")

    val average = students.values.average()
    println("Average Grade: %.2f".format(average))

    val passed = students.count { it.value >= 75 }
    val failed = students.count { it.value < 75 }

    println("Passed: $passed")
    println("Failed: $failed")

    println("\nStudents Sorted by Grade")

    students.entries
        .sortedByDescending { it.value }
        .forEach {
            println("${it.key} - ${it.value} (${getRemark(it.value)})")
        }

    val searchName = "Mhyk"

    if (students.containsKey(searchName)) {
        println("\nSearch Result")
        println("$searchName = ${students[searchName]}")
    } else {
        println("$searchName not found")
    }
}

fun getRemark(grade: Int): String {
    return when (grade) {
        in 90..100 -> "Excellent"
        in 85..89 -> "Very Good"
        in 80..84 -> "Good"
        in 75..79 -> "Passed"
        else -> "Failed"
    }
}


