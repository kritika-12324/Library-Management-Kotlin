fun main() {
    val books = mutableListOf<String>()

    while (true) {
        println("\n--- Library Menu ---")
        println("1. Add Book")
        println("2. Show Books")
        println("3. Issue Book")
        println("4. Exit")
        print("Enter choice: ")

        val choice = readLine()?.toIntOrNull()

        when (choice) {
            1 -> {
                print("Enter book name: ")
                val book = readLine()
                if (book != null) {
                    books.add(book)
                    println("Book added!")
                }
            }

            2 -> {
                println("Books List:")
                for (b in books) {
                    println(b)
                }
            }

            3 -> {
                print("Enter book to issue: ")
                val book = readLine()
                if (books.remove(book)) {
                    println("Book issued!")
                } else {
                    println("Book not found!")
                }
            }

            4 -> {
                println("Exiting...")
                break
            }

            else -> println("Invalid choice!")
        }
    }
}
