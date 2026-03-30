package com.emoulgen.carmpgpredictionapp.data.source

import com.emoulgen.carmpgpredictionapp.domain.model.CarDetail

val ALL_CARS: List<CarDetail> = listOf(

    // ─── AMERICAN · ≤ 15 MPG · Muscle Car / Large Truck ───────────────────────
    CarDetail(
        name = "Chevrolet Corvette",
        brand = "Chevrolet",
        modelYearRange = "1968–1977",
        origin = "American",
        cylinders = 8,
        displacement = "350–454 cu in",
        typicalMpg = "~12–14 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/47/Chevrolet_Corvette_C3_Stingray_IMG_3199.jpg/330px-Chevrolet_Corvette_C3_Stingray_IMG_3199.jpg",
        description = "The C3 Corvette was Chevrolet's flagship sports car through the muscle-car era. " +
                "Powered by a range of big-block and small-block V8s, it prioritised performance over economy, " +
                "making it one of the least fuel-efficient cars in the dataset."
    ),
    CarDetail(
        name = "Ford Mustang Boss 302",
        brand = "Ford",
        modelYearRange = "1969–1970",
        origin = "American",
        cylinders = 8,
        displacement = "302 cu in (5.0 L)",
        typicalMpg = "~13–15 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5d/1970_Ford_Mustang_Boss_302_%2815863840731%29.jpg/330px-1970_Ford_Mustang_Boss_302_%2815863840731%29.jpg",
        description = "Built for the SCCA Trans-Am racing series, the Boss 302 featured a high-revving " +
                "302 cu in V8 with solid lifters and a four-barrel carburetor. " +
                "It was produced for only two model years before emissions regulations reshaped the muscle-car market."
    ),
    CarDetail(
        name = "Dodge Charger R/T",
        brand = "Dodge",
        modelYearRange = "1968–1974",
        origin = "American",
        cylinders = 8,
        displacement = "440 cu in (7.2 L)",
        typicalMpg = "~11–13 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9d/1969_Dodge_Charger_R-T%2C_front_right_%282022_Ellwood_City_Fall_Fest_%26_Car_Cruise%29.jpg/330px-1969_Dodge_Charger_R-T%2C_front_right_%282022_Ellwood_City_Fall_Fest_%26_Car_Cruise%29.jpg",
        description = "The Charger R/T (Road/Track) was Dodge's performance flagship, available with the massive " +
                "440 Magnum or the legendary 426 Hemi V8. Its fastback styling and raw power made it an icon of " +
                "American muscle, later immortalised in films and television."
    ),

    // ─── AMERICAN · > 15 MPG · Full-Size Sedan ─────────────────────────────────
    CarDetail(
        name = "Ford LTD",
        brand = "Ford",
        modelYearRange = "1969–1978",
        origin = "American",
        cylinders = 8,
        displacement = "351–400 cu in",
        typicalMpg = "~15–18 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/14/77FordLTD_%28cropped%29.jpg/330px-77FordLTD_%28cropped%29.jpg",
        description = "The Ford LTD was a full-size family car aimed at the luxury market, competing directly " +
                "with the Chevrolet Impala. Riding on a long wheelbase with a large-displacement V8, it offered " +
                "a smooth ride but modest fuel economy typical of 1970s American full-sizers."
    ),
    CarDetail(
        name = "Chevrolet Impala",
        brand = "Chevrolet",
        modelYearRange = "1971–1976",
        origin = "American",
        cylinders = 8,
        displacement = "350–454 cu in",
        typicalMpg = "~14–17 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/37/Chevrolet_Impala_%2814373209694%29_%28cropped%29.jpg/330px-Chevrolet_Impala_%2814373209694%29_%28cropped%29.jpg",
        description = "America's best-selling car for much of the 1960s and 70s, the Impala was a large, " +
                "comfortable family vehicle available in sedan, coupe, and convertible forms. " +
                "Its popularity declined through the decade as fuel prices rose and smaller cars gained favour."
    ),
    CarDetail(
        name = "Buick LeSabre",
        brand = "Buick",
        modelYearRange = "1971–1976",
        origin = "American",
        cylinders = 8,
        displacement = "350–455 cu in",
        typicalMpg = "~14–17 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1d/1975_Buick_LeSabre_Custom_Landau_Hardtop.jpg/330px-1975_Buick_LeSabre_Custom_Landau_Hardtop.jpg",
        description = "The LeSabre sat at the entry level of Buick's full-size lineup, positioned above Chevrolet " +
                "but below the Electra. It emphasised comfort and refinement over performance, featuring standard " +
                "V8 power and a plush interior."
    ),

    // ─── AMERICAN · > 20 MPG · Pony Car / Compact ──────────────────────────────
    CarDetail(
        name = "Ford Mustang (base)",
        brand = "Ford",
        modelYearRange = "1974–1978",
        origin = "American",
        cylinders = 4,
        displacement = "140 cu in (2.3 L)",
        typicalMpg = "~21–24 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/73/Ford_Mustang_II_-_Flickr_-_Alexandre_Pr%C3%A9vot_%285%29.jpg/330px-Ford_Mustang_II_-_Flickr_-_Alexandre_Pr%C3%A9vot_%285%29.jpg",
        description = "The Mustang II was Ford's response to the 1973 oil crisis — a dramatically downsized pony " +
                "car based on the Pinto platform. Base models used a 2.3 L four-cylinder for much-improved economy " +
                "compared to the original Mustang, though it sacrificed much of its predecessor's performance."
    ),
    CarDetail(
        name = "AMC Gremlin",
        brand = "AMC",
        modelYearRange = "1970–1978",
        origin = "American",
        cylinders = 6,
        displacement = "232 cu in (3.8 L)",
        typicalMpg = "~20–23 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/65/Gremlin_side_%285903000893%29.jpg/330px-Gremlin_side_%285903000893%29.jpg",
        description = "American Motors launched the Gremlin on April Fools' Day 1970 as a direct counter to the " +
                "Volkswagen Beetle and Japanese imports. Its unusual hatchback proportions and inline-six engine " +
                "made it one of the more economical American compacts of its era."
    ),
    CarDetail(
        name = "Chevrolet Nova",
        brand = "Chevrolet",
        modelYearRange = "1971–1979",
        origin = "American",
        cylinders = 6,
        displacement = "250 cu in (4.1 L)",
        typicalMpg = "~20–24 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a6/1963_Chevrolet_Chevy_II_300_4-door_sedan%2C_front_left%2C_06-14-2025.jpg/330px-1963_Chevrolet_Chevy_II_300_4-door_sedan%2C_front_left%2C_06-14-2025.jpg",
        description = "The Nova was Chevrolet's compact offering throughout the 1970s, available with both " +
                "six-cylinder and V8 engines. Six-cylinder models offered reasonable fuel economy and were popular " +
                "as affordable, practical transport for American families."
    ),

    // ─── AMERICAN · > 25 MPG · Compact Economy ─────────────────────────────────
    CarDetail(
        name = "Ford Pinto",
        brand = "Ford",
        modelYearRange = "1971–1980",
        origin = "American",
        cylinders = 4,
        displacement = "98–140 cu in (1.6–2.3 L)",
        typicalMpg = "~25–28 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f0/Ford_Pinto.jpg/330px-Ford_Pinto.jpg",
        description = "Ford's entry-level subcompact was designed to compete with European and Japanese imports " +
                "at an affordable price. Despite a controversial safety history, it sold well throughout the decade " +
                "and offered genuinely competitive fuel economy for an American-built car."
    ),
    CarDetail(
        name = "Chevrolet Chevette",
        brand = "Chevrolet",
        modelYearRange = "1976–1982",
        origin = "American",
        cylinders = 4,
        displacement = "97 cu in (1.6 L)",
        typicalMpg = "~26–30 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/04/ChevroletChevette.jpg/330px-ChevroletChevette.jpg",
        description = "The Chevette was GM's answer to the growing demand for fuel-efficient small cars following " +
                "the oil crises. Based on the global T-car platform, it was one of the most economical American " +
                "domestics of the late 1970s and outsold most of its domestic rivals."
    ),
    CarDetail(
        name = "Dodge Omni",
        brand = "Dodge",
        modelYearRange = "1978–1982",
        origin = "American",
        cylinders = 4,
        displacement = "105 cu in (1.7 L)",
        typicalMpg = "~25–29 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/67/L_Body_Examples.jpg/330px-L_Body_Examples.jpg",
        description = "Chrysler's first front-wheel-drive car, the Omni was a direct competitor to the VW Rabbit " +
                "and used a Volkswagen-sourced engine in early models. Its space-efficient packaging and good " +
                "economy made it one of Chrysler's most important products of the era."
    ),

    // ─── AMERICAN · > 30 MPG · Subcompact / Economy ────────────────────────────
    CarDetail(
        name = "Chevrolet Chevette (diesel)",
        brand = "Chevrolet",
        modelYearRange = "1981–1982",
        origin = "American",
        cylinders = 4,
        displacement = "110 cu in (1.8 L diesel)",
        typicalMpg = "~35–40 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/04/ChevroletChevette.jpg/330px-ChevroletChevette.jpg",
        description = "The diesel-powered Chevette achieved exceptional economy by the standards of any American " +
                "car of its era. Introduced in response to fuel shortages, the 1.8 L Isuzu diesel made the Chevette " +
                "one of the most efficient vehicles available on the US market in the early 1980s."
    ),
    CarDetail(
        name = "Ford Fiesta",
        brand = "Ford",
        modelYearRange = "1978–1980",
        origin = "American",
        cylinders = 4,
        displacement = "98 cu in (1.6 L)",
        typicalMpg = "~30–35 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d6/1980_Ford_Fiesta_957_HC_L_-_20445599040_%28cropped%29.jpg/330px-1980_Ford_Fiesta_957_HC_L_-_20445599040_%28cropped%29.jpg",
        description = "Although designed and built in Europe, the Fiesta was sold in the US market for a brief " +
                "period and appears in the Auto MPG dataset as an American-origin entry. Its small 1.6 L engine " +
                "and lightweight body delivered fuel economy well ahead of most American-badged alternatives."
    ),
    CarDetail(
        name = "Dodge Colt",
        brand = "Dodge",
        modelYearRange = "1971–1982",
        origin = "American",
        cylinders = 4,
        displacement = "98–122 cu in (1.6–2.0 L)",
        typicalMpg = "~28–33 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9d/Dodge-Colt-hatchback.jpg/330px-Dodge-Colt-hatchback.jpg",
        description = "The Colt was a badge-engineered Mitsubishi Galant/Lancer sold through Dodge dealers, " +
                "representing Chrysler's early partnership with Mitsubishi. Its Japanese engineering gave it " +
                "fuel economy figures well above what Chrysler could achieve with its own designs."
    ),

    // ─── EUROPEAN · ≤ 15 MPG · Performance / Luxury ────────────────────────────
    CarDetail(
        name = "Mercedes-Benz 450SEL",
        brand = "Mercedes-Benz",
        modelYearRange = "1972–1980",
        origin = "European",
        cylinders = 8,
        displacement = "275 cu in (4.5 L)",
        typicalMpg = "~13–15 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/84/Mercedes-Benz_W116_front_20080424.jpg/330px-Mercedes-Benz_W116_front_20080424.jpg",
        description = "The W116 450SEL was the pinnacle of Mercedes-Benz engineering in the 1970s, featuring a " +
                "smooth 4.5 L V8 and air suspension. It won the Car of the Year award in 1974 and set standards " +
                "for ride quality and refinement that few competitors could match."
    ),
    CarDetail(
        name = "BMW 633CSi",
        brand = "BMW",
        modelYearRange = "1976–1982",
        origin = "European",
        cylinders = 6,
        displacement = "196 cu in (3.2 L)",
        typicalMpg = "~14–17 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/BMW_633_CSi_Front-Side.JPG/330px-BMW_633_CSi_Front-Side.JPG",
        description = "The E24 6 Series was BMW's grand tourer, combining elegant Karmann-designed bodywork with " +
                "a silky inline-six engine. Positioned above the 5 Series, it attracted buyers who wanted " +
                "performance and luxury without the ostentatious presence of a V8-powered rival."
    ),
    CarDetail(
        name = "Volvo 264",
        brand = "Volvo",
        modelYearRange = "1974–1980",
        origin = "European",
        cylinders = 6,
        displacement = "163 cu in (2.7 L)",
        typicalMpg = "~14–17 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/df/1988-1991_Volvo_240_GL_station_wagon_%282011-06-15%29_01.jpg/330px-1988-1991_Volvo_240_GL_station_wagon_%282011-06-15%29_01.jpg",
        description = "The 264 was Volvo's flagship executive saloon, powered by the PRV V6 engine developed " +
                "jointly with Peugeot and Renault. It established Volvo's reputation for combining safety " +
                "with a level of comfort and refinement previously uncommon in Swedish cars."
    ),

    // ─── EUROPEAN · > 15 MPG · Executive Sedan ──────────────────────────────────
    CarDetail(
        name = "BMW 5 Series (E12)",
        brand = "BMW",
        modelYearRange = "1972–1981",
        origin = "European",
        cylinders = 6,
        displacement = "152–183 cu in (2.5–3.0 L)",
        typicalMpg = "~17–21 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/ae/BMW_525_%283538948081%29.jpg/330px-BMW_525_%283538948081%29.jpg",
        description = "The first-generation 5 Series established BMW's formula of driver-focused executive saloons. " +
                "Its independent rear suspension and balanced weight distribution gave it handling that rivalled " +
                "sports cars of the era, while the inline-six delivered a blend of performance and economy."
    ),
    CarDetail(
        name = "Mercedes-Benz 280E",
        brand = "Mercedes-Benz",
        modelYearRange = "1976–1984",
        origin = "European",
        cylinders = 6,
        displacement = "167 cu in (2.7 L)",
        typicalMpg = "~18–22 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d0/1984_Mercedes-Benz_280E_Sedan.jpg/330px-1984_Mercedes-Benz_280E_Sedan.jpg",
        description = "The W123 280E was the top petrol engine in Mercedes-Benz's hugely successful mid-size range. " +
                "Its twin-cam inline-six was smooth, powerful and more fuel-efficient than comparable V8 alternatives, " +
                "making it the preferred choice for buyers who wanted performance without excessive running costs."
    ),
    CarDetail(
        name = "Audi 100",
        brand = "Audi",
        modelYearRange = "1976–1982",
        origin = "European",
        cylinders = 5,
        displacement = "122 cu in (2.0 L)",
        typicalMpg = "~18–22 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d5/1992_Audi_100_%284A%29_2.8_quattro_sedan_%282015-08-07%29_01.jpg/330px-1992_Audi_100_%284A%29_2.8_quattro_sedan_%282015-08-07%29_01.jpg",
        description = "The C2-generation Audi 100 introduced a distinctive five-cylinder engine to the executive " +
                "segment, offering a unique character between a four and a six. It was one of the more aerodynamically " +
                "advanced cars of its era and helped establish Audi's reputation for innovative engineering."
    ),

    // ─── EUROPEAN · > 20 MPG · Compact / Mid-Size ───────────────────────────────
    CarDetail(
        name = "BMW 3 Series (E21)",
        brand = "BMW",
        modelYearRange = "1975–1983",
        origin = "European",
        cylinders = 4,
        displacement = "109–122 cu in (1.8–2.0 L)",
        typicalMpg = "~22–27 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/E21_BMW_316.jpg/330px-E21_BMW_316.jpg",
        description = "The E21 was the first BMW to carry the 3 Series name, replacing the 2002. It combined " +
                "a compact, sporting package with four-cylinder engines that offered a good balance of performance " +
                "and economy, laying the foundation for one of the most successful model lines in automotive history."
    ),
    CarDetail(
        name = "Volkswagen Passat",
        brand = "Volkswagen",
        modelYearRange = "1973–1981",
        origin = "European",
        cylinders = 4,
        displacement = "97 cu in (1.6 L)",
        typicalMpg = "~23–27 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/46/Vw_passat_b1_v_sst.jpg/330px-Vw_passat_b1_v_sst.jpg",
        description = "The first-generation Passat shared its platform with the Audi 80, giving it an upmarket feel " +
                "uncommon in its class. Available in saloon, hatchback and estate forms, it bridged the gap between " +
                "the Golf and the larger VW models with practical versatility."
    ),
    CarDetail(
        name = "Peugeot 504",
        brand = "Peugeot",
        modelYearRange = "1968–1979",
        origin = "European",
        cylinders = 4,
        displacement = "110–122 cu in (1.8–2.0 L)",
        typicalMpg = "~22–26 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0a/1978_Peugeot_504_Ti_Automatic_2.0_Front.jpg/330px-1978_Peugeot_504_Ti_Automatic_2.0_Front.jpg",
        description = "The Peugeot 504 won the European Car of the Year award in 1969 and went on to become " +
                "one of the most successful and longest-produced Peugeots ever. Its independent suspension and " +
                "comfortable ride made it well regarded, and it proved exceptionally durable in export markets."
    ),

    // ─── EUROPEAN · > 25 MPG · Economy Hatchback ────────────────────────────────
    CarDetail(
        name = "Volkswagen Golf (Rabbit)",
        brand = "Volkswagen",
        modelYearRange = "1974–1983",
        origin = "European",
        cylinders = 4,
        displacement = "85–97 cu in (1.4–1.6 L)",
        typicalMpg = "~27–32 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7f/Volkswagen_Golf_1-2_%28cropped%29.jpg/330px-Volkswagen_Golf_1-2_%28cropped%29.jpg",
        description = "The first-generation Golf (sold as the Rabbit in North America) was a watershed moment " +
                "in automotive design, establishing the front-wheel-drive hatchback as the dominant format for " +
                "European family cars. Penned by Giorgetto Giugiaro, it replaced the rear-engined Beetle and " +
                "became one of the best-selling cars in history."
    ),
    CarDetail(
        name = "Fiat Strada",
        brand = "Fiat",
        modelYearRange = "1978–1982",
        origin = "European",
        cylinders = 4,
        displacement = "85–97 cu in (1.4–1.6 L)",
        typicalMpg = "~26–30 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0b/Fiat_Ritmo_75CL_%288998214735%29.jpg/330px-Fiat_Ritmo_75CL_%288998214735%29.jpg",
        description = "Known as the Ritmo in most markets, the Strada was Fiat's modern front-wheel-drive " +
                "replacement for the 128. Assembled largely by robots at Fiat's Rivalta plant, it was marketed " +
                "as a high-tech product for its era and offered sharp handling with economical four-cylinder engines."
    ),
    CarDetail(
        name = "Peugeot 104",
        brand = "Peugeot",
        modelYearRange = "1972–1983",
        origin = "European",
        cylinders = 4,
        displacement = "67–79 cu in (1.1–1.3 L)",
        typicalMpg = "~28–33 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0f/Peugeot_104S_1979.jpg/330px-Peugeot_104S_1979.jpg",
        description = "The 104 was Peugeot's smallest car of the era, using a transversely-mounted four-cylinder " +
                "engine in a front-wheel-drive layout. Its compact dimensions and lightweight construction delivered " +
                "impressive economy, and its platform was shared with the Citroën LNA and Visa."
    ),

    // ─── EUROPEAN · > 30 MPG · Supermini / Diesel Economy ───────────────────────
    CarDetail(
        name = "Volkswagen Rabbit Diesel",
        brand = "Volkswagen",
        modelYearRange = "1977–1981",
        origin = "European",
        cylinders = 4,
        displacement = "97 cu in (1.6 L diesel)",
        typicalMpg = "~40–45 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7f/Volkswagen_Golf_1-2_%28cropped%29.jpg/330px-Volkswagen_Golf_1-2_%28cropped%29.jpg",
        description = "The diesel-powered Golf/Rabbit was a landmark vehicle: one of the first mainstream diesel " +
                "passenger cars sold in the United States, and by far the most fuel-efficient car in the Auto MPG " +
                "dataset. It achieved economy figures that seemed extraordinary alongside contemporary petrol cars."
    ),
    CarDetail(
        name = "Fiat 128",
        brand = "Fiat",
        modelYearRange = "1969–1979",
        origin = "European",
        cylinders = 4,
        displacement = "79 cu in (1.3 L)",
        typicalMpg = "~30–35 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/54/Fiat_128_Kent_UK.JPG/330px-Fiat_128_Kent_UK.JPG",
        description = "The Fiat 128 was a pioneering front-wheel-drive compact that influenced a generation of " +
                "European cars with its transverse engine layout. Its light weight and efficient 1.3 L engine " +
                "gave it fuel economy that made it competitive against purpose-built economy cars."
    ),
    CarDetail(
        name = "Renault LeCar (R5)",
        brand = "Renault",
        modelYearRange = "1972–1984",
        origin = "European",
        cylinders = 4,
        displacement = "79–85 cu in (1.3–1.4 L)",
        typicalMpg = "~30–36 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/1990_Renault_5_1.4_Auto_%289743019740%29.jpg/330px-1990_Renault_5_1.4_Auto_%289743019740%29.jpg",
        description = "The Renault 5, marketed as the LeCar in North America, was a hugely successful European " +
                "supermini that defined the segment. Its quirky styling, practical hatchback layout, and " +
                "economical engines made it one of the best-selling cars in France for over a decade."
    ),

    // ─── JAPANESE · ≤ 15 MPG · Sports / Performance ─────────────────────────────
    CarDetail(
        name = "Mazda RX-7",
        brand = "Mazda",
        modelYearRange = "1978–1985",
        origin = "Japanese",
        cylinders = 2,
        displacement = "80 cu in (1.3 L rotary)",
        typicalMpg = "~17–22 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8c/1994_Mazda_RX-7_R2_in_Vintage_Red%2C_front_left_%28Lime_Rock%29.jpg/330px-1994_Mazda_RX-7_R2_in_Vintage_Red%2C_front_left_%28Lime_Rock%29.jpg",
        description = "The first-generation RX-7 used Mazda's signature Wankel rotary engine, which provided " +
                "a uniquely smooth power delivery and high rev ceiling in a lightweight sports car package. " +
                "While not the most fuel-efficient car, it was exceptional in terms of performance-per-dollar."
    ),
    CarDetail(
        name = "Datsun 280Z",
        brand = "Datsun (Nissan)",
        modelYearRange = "1975–1978",
        origin = "Japanese",
        cylinders = 6,
        displacement = "168 cu in (2.8 L)",
        typicalMpg = "~16–19 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/64/1970-1973_Nissan_Fairlady_Z.jpg/330px-1970-1973_Nissan_Fairlady_Z.jpg",
        description = "The 280Z was the fuel-injected evolution of the popular 240Z/260Z sports car series. " +
                "Its 2.8 L inline-six produced strong performance for the era, though fuel injection added " +
                "weight and complexity. It remained one of the most popular sports cars in the US market."
    ),
    CarDetail(
        name = "Toyota Celica GT",
        brand = "Toyota",
        modelYearRange = "1971–1981",
        origin = "Japanese",
        cylinders = 4,
        displacement = "134 cu in (2.2 L)",
        typicalMpg = "~18–22 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/1994_Toyota_Celica_GT-4_2.0.jpg/330px-1994_Toyota_Celica_GT-4_2.0.jpg",
        description = "The Celica was Toyota's personal luxury sports coupe, designed to appeal to younger buyers " +
                "who wanted style and driving enjoyment. The GT trim brought a twin-cam engine and sportier " +
                "suspension, making it genuinely quick while remaining more practical than a pure sports car."
    ),

    // ─── JAPANESE · > 15 MPG · Mid-Size Sedan ───────────────────────────────────
    CarDetail(
        name = "Toyota Corona",
        brand = "Toyota",
        modelYearRange = "1970–1979",
        origin = "Japanese",
        cylinders = 4,
        displacement = "97–134 cu in (1.6–2.2 L)",
        typicalMpg = "~21–25 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e1/2000_Toyota_Corona.jpg/330px-2000_Toyota_Corona.jpg",
        description = "The Corona was Toyota's mid-size family car and a key vehicle in establishing the brand's " +
                "reputation in North America for reliability and value. Its conventional engineering and proven " +
                "four-cylinder engines offered a compelling alternative to domestic American compacts."
    ),
    CarDetail(
        name = "Datsun 710 (Violet)",
        brand = "Datsun (Nissan)",
        modelYearRange = "1973–1977",
        origin = "Japanese",
        cylinders = 4,
        displacement = "97 cu in (1.6 L)",
        typicalMpg = "~22–26 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a8/%2790-%2791_Nissan_Stanza.jpg/330px-%2790-%2791_Nissan_Stanza.jpg",
        description = "The Datsun 710 Violet was Nissan's compact family sedan, slotting between the smaller 510 " +
                "and the larger 810. It offered a practical, reliable four-cylinder package with enough room for " +
                "a family, and helped Datsun build its reputation for durable, economical transport."
    ),
    CarDetail(
        name = "Honda Accord",
        brand = "Honda",
        modelYearRange = "1976–1981",
        origin = "Japanese",
        cylinders = 4,
        displacement = "97 cu in (1.6 L)",
        typicalMpg = "~22–27 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/26/2023_Honda_Accord_LX%2C_front_left%2C_07-13-2023.jpg/330px-2023_Honda_Accord_LX%2C_front_left%2C_07-13-2023.jpg",
        description = "The first-generation Accord was introduced as a slightly larger, more refined alternative " +
                "to the Civic, targeting buyers who wanted more comfort without sacrificing economy. Its combination " +
                "of quality, reliability and efficiency quickly made it one of the most respected imports in the US."
    ),

    // ─── JAPANESE · > 20 MPG · Compact / Sport Compact ─────────────────────────
    CarDetail(
        name = "Honda Civic",
        brand = "Honda",
        modelYearRange = "1973–1979",
        origin = "Japanese",
        cylinders = 4,
        displacement = "72–91 cu in (1.2–1.5 L)",
        typicalMpg = "~28–33 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1a/Honda_Civic_e-HEV_Sport_%28XI%29_%E2%80%93_f_30062024.jpg/330px-Honda_Civic_e-HEV_Sport_%28XI%29_%E2%80%93_f_30062024.jpg",
        description = "Honda's first mass-market car for North America, the Civic arrived at exactly the right " +
                "moment following the 1973 oil crisis. Its CVCC engine technology met US emissions standards " +
                "without a catalytic converter, and its outstanding economy made it an instant bestseller."
    ),
    CarDetail(
        name = "Toyota Corolla",
        brand = "Toyota",
        modelYearRange = "1971–1979",
        origin = "Japanese",
        cylinders = 4,
        displacement = "79–97 cu in (1.3–1.6 L)",
        typicalMpg = "~24–29 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/fd/1976_Toyota_Corolla.jpg/330px-1976_Toyota_Corolla.jpg",
        description = "On its way to becoming the world's best-selling car nameplate, the 1970s Corolla offered " +
                "buyers a reliable, economical compact with consistently improving refinement. Available in " +
                "numerous body styles, it combined Toyota's legendary build quality with accessible pricing."
    ),
    CarDetail(
        name = "Datsun 1200",
        brand = "Datsun (Nissan)",
        modelYearRange = "1970–1973",
        origin = "Japanese",
        cylinders = 4,
        displacement = "73 cu in (1.2 L)",
        typicalMpg = "~27–32 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c5/NISSAN_Sunny_B13.jpg/330px-NISSAN_Sunny_B13.jpg",
        description = "The Datsun 1200 was a landmark car for Nissan, introducing front-wheel drive and an " +
                "overhead-cam engine to a mainstream Japanese compact. Lightweight and nimble, it offered " +
                "impressive performance for its small engine size and became a cult favourite among enthusiasts."
    ),

    // ─── JAPANESE · > 25 MPG · Economy Compact ──────────────────────────────────
    CarDetail(
        name = "Toyota Starlet",
        brand = "Toyota",
        modelYearRange = "1978–1984",
        origin = "Japanese",
        cylinders = 4,
        displacement = "61 cu in (1.0 L)",
        typicalMpg = "~33–38 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Toyota_Starlet_P90_front_20090209.jpg/330px-Toyota_Starlet_P90_front_20090209.jpg",
        description = "The KP60 Starlet was Toyota's entry-level subcompact, powered by a tiny but reliable " +
                "1.0 L engine. What it lacked in performance it more than made up for in economy and dependability, " +
                "and its light weight gave it surprisingly agile handling for a budget economy car."
    ),
    CarDetail(
        name = "Subaru DL",
        brand = "Subaru",
        modelYearRange = "1972–1979",
        origin = "Japanese",
        cylinders = 4,
        displacement = "97 cu in (1.6 L)",
        typicalMpg = "~26–31 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a0/1984-1986_Subaru_Leone_Deluxe_sedan_%282010-12-28%29.jpg/330px-1984-1986_Subaru_Leone_Deluxe_sedan_%282010-12-28%29.jpg",
        description = "Subaru's DL-series Leone brought the brand to North American attention with its distinctive " +
                "horizontally-opposed (boxer) four-cylinder engine and optional four-wheel drive — a rare feature " +
                "in an affordable compact of the era. It established the all-wheel-drive identity that defines " +
                "Subaru to this day."
    ),
    CarDetail(
        name = "Mazda GLC",
        brand = "Mazda",
        modelYearRange = "1977–1985",
        origin = "Japanese",
        cylinders = 4,
        displacement = "85 cu in (1.4 L)",
        typicalMpg = "~28–33 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/49/2003_Mazda_323_%28BJ_II%29_Proteg%C3%A9_Shades_sedan_%282015-08-07%29_01.jpg/330px-2003_Mazda_323_%28BJ_II%29_Proteg%C3%A9_Shades_sedan_%282015-08-07%29_01.jpg",
        description = "The GLC (Great Little Car) was Mazda's entry-level front-wheel-drive hatchback for the " +
                "North American market, known as the 323 elsewhere. Lightweight and efficient, it competed " +
                "directly with the Honda Civic and Toyota Starlet in the growing economy car segment."
    ),

    // ─── JAPANESE · > 30 MPG · Kei / Subcompact ─────────────────────────────────
    CarDetail(
        name = "Honda Civic 1500 CVCC",
        brand = "Honda",
        modelYearRange = "1975–1979",
        origin = "Japanese",
        cylinders = 4,
        displacement = "91 cu in (1.5 L)",
        typicalMpg = "~33–38 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1a/Honda_Civic_e-HEV_Sport_%28XI%29_%E2%80%93_f_30062024.jpg/330px-Honda_Civic_e-HEV_Sport_%28XI%29_%E2%80%93_f_30062024.jpg",
        description = "The CVCC-equipped 1500 was the highest-specification Civic of the era, featuring Honda's " +
                "patented Compound Vortex Controlled Combustion engine technology. The CVCC allowed the Civic to " +
                "meet stringent US emissions standards without a catalytic converter, while simultaneously " +
                "achieving fuel economy figures that led its class."
    ),
    CarDetail(
        name = "Toyota Tercel",
        brand = "Toyota",
        modelYearRange = "1978–1982",
        origin = "Japanese",
        cylinders = 4,
        displacement = "88 cu in (1.5 L)",
        typicalMpg = "~32–37 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/81/Toyota_Tercel_sedan_--_09-07-2009.jpg/330px-Toyota_Tercel_sedan_--_09-07-2009.jpg",
        description = "The Tercel was Toyota's first front-wheel-drive car sold in the United States, marking " +
                "a significant shift in Toyota's engineering direction. Its small 1.5 L engine and lightweight " +
                "body produced fuel economy figures that ranked among the best in the class."
    ),
    CarDetail(
        name = "Datsun 210 (Honey Bee)",
        brand = "Datsun (Nissan)",
        modelYearRange = "1977–1982",
        origin = "Japanese",
        cylinders = 4,
        displacement = "85 cu in (1.4 L)",
        typicalMpg = "~31–36 MPG",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c5/NISSAN_Sunny_B13.jpg/330px-NISSAN_Sunny_B13.jpg",
        description = "The B210 Honey Bee was a special economy-focused trim level of the Datsun 210, marketed " +
                "during the second oil crisis as one of the most fuel-efficient cars available in America. " +
                "Its distinctive stripe graphics and 'Honey Bee' badging made it one of the more recognisable " +
                "economy specials of the late 1970s."
    )
)

fun getCarByName(name: String): CarDetail? = ALL_CARS.firstOrNull { it.name == name }
