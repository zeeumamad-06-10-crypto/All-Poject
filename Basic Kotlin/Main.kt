fun main() {
    // Function to ensure user input is a valid integer
    fun readValidInt(): Int {
        while (true) {
            val input = readLine()
            val num = input?.toIntOrNull()
            if (num != null) {
                return num
            } else {
                println("Invalid input, please enter a valid integer.")
            }
        }
    }

    // Get valid integers from user
    val a = readValidInt()
    val b = readValidInt()

    // Print the sum
    println("X = ${a + b}")
}
