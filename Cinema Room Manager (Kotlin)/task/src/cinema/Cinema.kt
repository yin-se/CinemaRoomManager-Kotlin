package cinema

class SeatingArrangement(private val rows: Int, private val seats: Int) {
    private val arrangement = MutableList(rows) { MutableList(seats) { 'S' } }
    private val totalSeats = rows * seats

    fun print() {
        println("\nCinema:")
        println("  ${(1..seats).joinToString(" ")}")
        arrangement.forEachIndexed { index, row ->
            println("${index + 1} ${row.joinToString(" ")}")
        }
    }

    private fun getTicketPrice(row: Int): Int {
        return if (totalSeats <= 60 || row <= rows / 2) 10 else 8
    }

    private fun calculateTotalIncome(): Int {
        return if (totalSeats <= 60) {
            totalSeats * 10
        } else {
            val frontRows = rows / 2
            val backRows = rows - frontRows
            frontRows * seats * 10 + backRows * seats * 8
        }
    }

    fun bookSeat() {
        while (true) {
            println("Enter a row number:")
            val row = readln().toInt()
            println("Enter a seat number in that row:")
            val seat = readln().toInt()

            if (row !in 1..rows || seat !in 1..seats) {
                println("Wrong input!")
                continue
            }

            if (arrangement[row - 1][seat - 1] == 'B') {
                println("That ticket has already been purchased!")
                continue
            }

            val price = getTicketPrice(row)
            println("Ticket price: $$price")
            arrangement[row - 1][seat - 1] = 'B'
            return
        }
    }

    fun statistics() {
        val purchasedTickets = arrangement.sumOf { row -> row.count { it == 'B' } }
        val currentIncome = arrangement.mapIndexed { index, row ->
            row.count { it == 'B' } * getTicketPrice(index + 1)
        }.sum()

        val percentage = if (totalSeats > 0) purchasedTickets.toDouble() / totalSeats * 100 else 0.0

        println("""
            Number of purchased tickets: $purchasedTickets
            Percentage: ${"%.2f".format(percentage)}%
            Current income: $$currentIncome
            Total income: $${calculateTotalIncome()}
        """.trimIndent())
    }
}

fun main() {
    println("Enter the number of rows:")
    val rows = readln().toInt()
    println("Enter the number of seats in each row:")
    val seatsPerRow = readln().toInt()

    val cinema = SeatingArrangement(rows, seatsPerRow)

    while (true) {
        println("""
            
            1. Show the seats
            2. Buy a ticket
            3. Statistics
            0. Exit
        """.trimIndent())

        when (readln().toInt()) {
            1 -> cinema.print()
            2 -> cinema.bookSeat()
            3 -> cinema.statistics()
            0 -> return
        }
    }
}
