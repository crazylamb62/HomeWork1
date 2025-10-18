package homework1

class Menu {
    companion object {
        fun start() {
            val parking = Parking2()

            while (true) {
                println(
                    """
            Please enter command:
            create 3
            park car_number car_color
            leave 1
            exit
            
            Enter: >
        """.trimIndent()
                )
                val input = readln().split(" ")
                when (input.size) {
                    3 -> {
                        if (input[0] == "park") {
                            parking.parkCar(Car(input[1], input[2]))
                        } else {
                            println("Follow input example.Try again")
                        }
                    }

                    2 -> {
                        if (input[0] == "leave") {
                            parking.leaveParking(input[1].toInt())
                        } else if (input[0] == "create") {
                            parking.createSlot(input[1].toInt())
                        } else {
                            println("Follow input example.Try again")
                        }
                    }

                    1 -> if (input[0] == "exit") break
                    else -> println("Follow input example.Try again")
                }
            }
        }
    }
}