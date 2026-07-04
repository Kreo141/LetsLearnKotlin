fun main() {
    var name = "Kotlin"

    println("Hello, " + name + "!")
    name = name.uppercase()

    var letsSee = if(false) {"asd"} else {3}



    when (letsSee){
        "asdas" -> {println("asdas")}
        "asd" -> {println("asd")}
        name -> {println(name)}
        2 -> {println("Wow 2")}
        else -> {println("Not found")}
    }

    var index = 0
    for(x in arrayOf("", "", "")){
        println(x)
        index++
    }
    index = 0;

    print(letsSee)

    var okay: String
}

class Test(
    var name: String,
    var age: Int
){
    public override fun toString(): String{
        return "Test(name='$name', age=$age)"
    }
}

open class MyParentClass {
    val x = 5
}

class MyChildClass : MyParentClass() {}

// Differences of kotlin java

// STRINGS
// <>uppercase() = Can't use toUpperCase() because deprecated
// <>.compareTo() = when comparing string
// You can use ' or " inside a string without putting backslash
// $ - String Templates or Interpolation
// "if" is an expression
// "when" replacement of switch in java, and also an expression

/* Arrays
    - use arrayOf("", "", ...) to create an array
    - arrayOfNulls<String>(n) to create an array with n null/s
    - Array(n) { "" } to create an array wit n empty strings
    - IntArray(n) - same with Array(n) but with 0
    - so as DoubleArray(n), CharArray(n), BooleanArray(n)
 */

// For loop is only (x in <array>), no traditional for(int x = 0; x <...)

/* Ranges
    - for (chars in 'a'..'x'){println(chars)}           - prints the whole alphabet
    - for (nums in 5..15){println(nums)}
    - whatever ts is, it finds 2 in the array nums
    val nums = arrayOf(2, 4, 6, 8)
    if (2 in nums) {
      println("It exists!")
    } else {
      println("It does not exist.")
    }
 */

/* Functions
    - No return value                                   - fun myFunction(){}
    - Return value                                      - fun returnOne(): Int {return 1}
    - Short Syntax for return value function            - fun returnOne() = 1

    - parameters(param1: String, param2: Int)
 */

// Class - diff is you can just do this shortcut for constructor     - class Car(var brand: String, var model: String, var year: Int)
// Inheritance - you use open keyword so a class can be overridden   - open class Car{}