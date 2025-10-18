package homework1

class Parking2 {
    var space: MutableList<Car>? = null

    fun createSlot(number: Int) {
        space = MutableList(number) { Car("", "") }
        println("Parking is created with $number slots")
    }

    fun parkCar(car: Car) {
        if (space != null) {
            for (i in 0 until space!!.size) {
                if (space!![i].color.isEmpty() && space!![i].number.isEmpty()) {
                    space!![i] = car
                    println("${car.color} car parked in spot $i")
                    return
                } else {
                    println("Sorry, the parking lot is full")
                }
            }
        } else {
            println("You need to create parking slots first")
        }
    }

    fun leaveParking(spot: Int) {
        if (space == null) {
            println("You need to create parking slots first")
            return
        }

        space?.removeAt(spot)
        println("Spot $spot is free")
    }
}