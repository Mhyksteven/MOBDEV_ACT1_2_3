package com.example.lib

fun main(){

    val transactions = listOf(
        "Laptop" to 45000,
        "Mouse" to 1200,
        "Laptop" to 45000,
        "Keyboard" to 1800,
        "Mouse" to 1200,
        "Monitor" to 8500
    )


    val grouped = transactions.groupBy { it.first }

    println("PRODUCT SUMMARY\n")

    grouped.forEach { (product, sales) ->

        val quantity = sales.size
        val totalSales = sales.sumOf { it.second }

        println(product)
        println("Quantity Sold: $quantity")
        println("Total Sales: $totalSales")
        println()
    }

    val grandTotal = transactions.sumOf { it.second }

    val bestSeller = transactions
        .groupBy { it.first }
        .mapValues { (_, salesList) -> salesList.sumOf { it.second } }
        .maxByOrNull { it.value }

    println("Best selling product: ${bestSeller?.key} with ${bestSeller?.value} units sold.")


    val topTransactions = transactions.maxByOrNull { it.second }
    println("Highest Revenue Product: ${topTransactions?.first}")
}

