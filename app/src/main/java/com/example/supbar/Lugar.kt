package com.example.supbar

data class Lugar(
    val id: Int,
    val nombre: String,
    val municipio: String,
    val descripcion: String
)

val lugares = listOf(
    Lugar(
        1, "Bosque y Zoológico de la Ciudad", "Mexicali",
        "Los caminos del bosque pasan junto al lago y las áreas del zoológico. Puedes dedicar parte de la visita a ver los animales y después descansar a la sombra de los árboles."
    ),
    Lugar(
        2, "Centro Cultural Tijuana", "Tijuana",
        "El edificio redondo que se conoce como La Bola es el domo del cine. En el mismo centro puedes recorrer exposiciones y conocer la historia de la península en el Museo de las Californias."
    ),
    Lugar(
        3, "La Bufadora", "Ensenada",
        "En Punta Banda, las olas entran en una cueva entre las rocas y empujan un chorro de agua hacia arriba. Desde el mirador se puede ver cómo cambia su altura con cada ola."
    ),
    Lugar(
        4, "Valle de Guadalupe", "Ensenada",
        "Los caminos del valle pasan entre viñedos y vinícolas. En el recorrido puedes ver las hileras de vides, aprender cómo se elabora el vino y probar la cocina de la región."
    ),
    Lugar(
        5, "La Chinesca", "Mexicali",
        "Este barrio del centro conserva parte de la historia de la comunidad china de Mexicali. Los murales y los recorridos por sus sótanos cuentan cómo vivían y trabajaban las primeras familias."
    ),
    Lugar(
        6, "Malecón de Playas de Tijuana", "Tijuana",
        "Es un paseo frente al océano Pacífico. Puedes caminar junto a la playa, bajar a la arena y ver el atardecer desde el malecón."
    ),
    Lugar(
        7, "Parque Miguel Hidalgo", "Tecate",
        "El quiosco está en el centro de esta plaza arbolada. Alrededor hay bancas, cafés y panaderías donde puedes hacer una parada mientras recorres el centro de Tecate."
    ),
    Lugar(
        8, "La Rumorosa", "Tecate",
        "En el tramo de la sierra que rodea al poblado destacan los grandes bloques de granito. Desde sus miradores se ven las curvas de la carretera y la bajada hacia el desierto."
    ),
    Lugar(
        9, "Puerto Nuevo", "Playas de Rosarito",
        "Este poblado junto al mar es conocido por la langosta estilo Puerto Nuevo. La sirven con arroz, frijoles y tortillas de harina en los restaurantes de la zona."
    ),
    Lugar(
        10, "Muelle de Rosarito", "Playas de Rosarito",
        "El muelle se extiende sobre el Pacífico frente al Hotel Rosarito Beach. Desde la arena puedes ver las olas pasar entre sus pilares y caminar por la playa central."
    ),
    Lugar(
        11, "Malecón de San Felipe", "San Felipe",
        "El paseo bordea el mar de Cortés. Desde la orilla se ven las pangas y, cuando baja la marea, queda al descubierto una franja amplia de playa."
    ),
    Lugar(
        12, "Valle de los Gigantes", "San Felipe",
        "Al sur del puerto crecen los cardones que dan nombre al valle. Los senderos pasan entre estos cactus de gran altura y permiten observar de cerca la vegetación del desierto."
    )
)
