package com.example.lib

fun main(){
    sayHello()
    greetPerson(name = "Mark")
    val sum = addNumbers( number1 = 1, number2 = 2)
    println(sum)

    val sum2 = addNumbersSingleLine( number1 = 1, number2 = 2)
    println(sum2)

    val x = getLargerNumber(15,20)
    println(x)

    println(sumUpto( limit= 10))
    printSquare( size = 4)

    displayInformation( value = 50)
    displayInformation( value = "Hello")
    displayInformation( value = 25.8)
    displayInformation( value = true)

    println(converTemperature(value = 30.0, unit= "c"))
    println(converTemperature(value = 86.0, unit= "f"))
    println(countWords(sentence= "Chicken banana Chicken Apple orange Apple"))

    println(getSecond(numbers = listOf(10,20,30,40,50)))
    println(removeDuplicateCharacters(text= "programming"))
    println(isPalindrome(text = "race car"))
    println(countOccurences(listOf("A","A","B","C","D","D")))
    println(countOccurences(listOf(1,2,3,1,1,3,2,5)))
    var test = "testing "

    println(test.toTitleCase())

    var listInt = listOf<Int>(10,26,7,8,76,3543,89)
    println(listInt.averageValue())
}

fun sayHello(){
    println("Hello from function")
}

fun greetPerson(name :String){
    println("Hello $name")
}

fun addNumbers(number1 : Int, number2: Int) : Int {
    return number1 + number2
}

fun addNumbersSingleLine(number1: Int, number2: Int) : Int = number1 + number2

fun getLargerNumber(first : Int, second: Int): Int{
    return if (first > second) first else second
}

fun sumUpto(limit: Int) : Int {
    var total = 0
    for(i in 1..limit){
        total += i
    }
    return total
}

fun printSquare(size: Int){
    for (row in 1 .. size){
        for(column in 1 .. size){
            print("# ")
        }
        println()
    }
}

fun displayInformation(value: Any){
    when(value){
        is Int -> println("The value is an integer")
        is String -> println("The text value is: $value")
        is Double -> println("Rounded value: ${value.toInt()}")
        else -> println("Unknown Data type")
    }
}

fun converTemperature(value: Double, unit: String) : Double{
    return when(unit.uppercase()){
        "C" -> (value * 9/5) + 32
        "F" -> (value - 32) * 5/9
        else -> throw IllegalArgumentException("Invalid unit")
    }
}

fun countWords(sentence: String): Map<String, Int> {
    return sentence.lowercase().split(" ")
        .groupingBy { it }
        .eachCount()
}

fun getSecond(numbers : List<Int>) : Int? {
    return numbers.distinct().sortedDescending().getOrNull(index = 1)
}

fun removeDuplicateCharacters(text: String): String {
    return text.lowercase().toCharArray().distinct().joinToString("")
}

fun isPalindrome(text: String): Boolean {
    val cleaned = text.lowercase().replace(" ", "")
    return cleaned == cleaned.reversed()
}

fun <T> countOccurences(list: List<T>): Map<T,Int> {
    return list.groupingBy { it }.eachCount()
}

fun String.toTitleCase(): String {
    return this.split(" ").joinToString(" ") { word ->
        word.lowercase().replaceFirstChar { ch -> ch.uppercase() }
    }
}

fun List<Int>.averageValue() : Double {
    if(isEmpty()) return 0.0
    return sum().toDouble() / size
}
