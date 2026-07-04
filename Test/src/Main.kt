fun main() {
    var name = "Kotlin"

    println("Hello, " + name + "!")
    name = name.uppercase();

    for (i in 1..5) {
        println("i = $i")

    }
}

// Differences of kotlin java

// STRINGS
// <>uppercase() = Can't use toUpperCase() because deprecated
// <>.compareTo() = when comparing string
