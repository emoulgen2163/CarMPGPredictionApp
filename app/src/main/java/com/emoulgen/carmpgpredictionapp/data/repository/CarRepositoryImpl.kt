package com.emoulgen.carmpgpredictionapp.data.repository

import com.emoulgen.carmpgpredictionapp.data.source.ALL_CARS
import com.emoulgen.carmpgpredictionapp.domain.model.CarDetail
import com.emoulgen.carmpgpredictionapp.domain.model.CarRecommendation
import com.emoulgen.carmpgpredictionapp.domain.repository.CarRepository

object CarRepositoryImpl : CarRepository {

    override fun getCarByName(name: String): CarDetail? =
        ALL_CARS.firstOrNull { it.name == name }

    override fun getRecommendation(
        mpg: Float,
        origin1: Float,
        origin2: Float,
        origin3: Float
    ): CarRecommendation {
        val origin = when {
            origin2 == 1f -> "european"
            origin3 == 1f -> "japanese"
            else -> "american"
        }

        return when (origin) {
            "american" -> when {
                mpg > 30 -> CarRecommendation(
                    category = "Subcompact / Economy",
                    description = "Ultra-efficient small American cars, often with diesel or small 4-cylinder engines built for maximum fuel economy.",
                    cars = cars("Chevrolet Chevette (diesel)", "Ford Fiesta", "Dodge Colt")
                )
                mpg > 25 -> CarRecommendation(
                    category = "Compact Economy",
                    description = "Lightweight American compacts built in direct response to the oil crises of the 1970s.",
                    cars = cars("Ford Pinto", "Chevrolet Chevette", "Dodge Omni")
                )
                mpg > 20 -> CarRecommendation(
                    category = "Pony Car / Compact",
                    description = "Mid-range American compacts balancing modest performance with improved economy over full-size cars.",
                    cars = cars("Ford Mustang (base)", "AMC Gremlin", "Chevrolet Nova")
                )
                mpg > 15 -> CarRecommendation(
                    category = "Full-Size Sedan",
                    description = "Large American family sedans with V8 engines, dominant in the early 1970s before fuel prices rose.",
                    cars = cars("Ford LTD", "Chevrolet Impala", "Buick LeSabre")
                )
                else -> CarRecommendation(
                    category = "Muscle Car / Large Truck",
                    description = "High-displacement, high-performance American vehicles built before fuel economy became a priority.",
                    cars = cars("Chevrolet Corvette", "Ford Mustang Boss 302", "Dodge Charger R/T")
                )
            }
            "european" -> when {
                mpg > 30 -> CarRecommendation(
                    category = "Supermini / Diesel Economy",
                    description = "Highly efficient small European cars, including pioneering diesel models that set new economy benchmarks.",
                    cars = cars("Volkswagen Rabbit Diesel", "Fiat 128", "Renault LeCar (R5)")
                )
                mpg > 25 -> CarRecommendation(
                    category = "Economy Hatchback",
                    description = "Practical European hatchbacks that defined the modern compact car format and offered strong fuel economy.",
                    cars = cars("Volkswagen Golf (Rabbit)", "Fiat Strada", "Peugeot 104")
                )
                mpg > 20 -> CarRecommendation(
                    category = "Compact / Mid-Size",
                    description = "Versatile European compacts balancing driver engagement, comfort and reasonable fuel consumption.",
                    cars = cars("BMW 3 Series (E21)", "Volkswagen Passat", "Peugeot 504")
                )
                mpg > 15 -> CarRecommendation(
                    category = "Executive Sedan",
                    description = "Larger European saloons prioritising refinement and prestige over outright fuel efficiency.",
                    cars = cars("BMW 5 Series (E12)", "Mercedes-Benz 280E", "Audi 100")
                )
                else -> CarRecommendation(
                    category = "Performance / Luxury",
                    description = "High-end European vehicles with large-displacement engines, prioritising power and prestige.",
                    cars = cars("Mercedes-Benz 450SEL", "BMW 633CSi", "Volvo 264")
                )
            }
            else -> when { // japanese
                mpg > 30 -> CarRecommendation(
                    category = "Kei / Subcompact",
                    description = "Ultra-efficient Japanese economy cars that set the global benchmark for fuel economy in the late 1970s.",
                    cars = cars("Honda Civic 1500 CVCC", "Toyota Tercel", "Datsun 210 (Honey Bee)")
                )
                mpg > 25 -> CarRecommendation(
                    category = "Economy Compact",
                    description = "Lightweight Japanese compacts that dominated the economy segment and challenged domestic American cars.",
                    cars = cars("Toyota Starlet", "Subaru DL", "Mazda GLC")
                )
                mpg > 20 -> CarRecommendation(
                    category = "Compact / Sport Compact",
                    description = "Popular Japanese compacts balancing everyday practicality with efficiency and growing refinement.",
                    cars = cars("Honda Civic", "Toyota Corolla", "Datsun 1200")
                )
                mpg > 15 -> CarRecommendation(
                    category = "Mid-Size Sedan",
                    description = "Larger Japanese family sedans offering more space and comfort while remaining more economical than American equivalents.",
                    cars = cars("Toyota Corona", "Datsun 710 (Violet)", "Honda Accord")
                )
                else -> CarRecommendation(
                    category = "Sports / Performance",
                    description = "Japanese performance cars with larger or unconventional engines that prioritised driving excitement over economy.",
                    cars = cars("Mazda RX-7", "Datsun 280Z", "Toyota Celica GT")
                )
            }
        }
    }

    private fun cars(vararg names: String): List<CarDetail> =
        names.mapNotNull { getCarByName(it) }
}
