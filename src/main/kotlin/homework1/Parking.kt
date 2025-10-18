package homework1

class Parking {
    val space : MutableList<Car> = mutableListOf()

    fun parkCar(car : Car) {
        if(space.size <= 20) {
            space.add(car)
            println("${car.color} car parked in spot ${space.indexOf(car)}")
        } else {
            println("Sorry, the parking lot is full.")
        }
    }

    fun leaveParking(spot : Int) {
        space.removeAt(spot)
        println("Spot $spot is free")
    }
}