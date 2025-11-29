package diaz.carlos.zombies.dereisendrache.data


import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosEscudo = listOf(
    Pasos(
        titular = "Primera Pieza",
        description = "La primera pieza del escudo se encuentra en la zona del dragón de doble capa (zona de los tanques). Puede aparecer en tres localizaciones:\n" +
                "1️⃣ Encima de unas cajas al entrar en la zona.\n" +
                "2️⃣ A la izquierda, al inicio de las escaleras, en la esquina.\n" +
                "3️⃣ Subiendo hacia la trampa Tesla, en las escaleras a la izquierda.",
        imagenRes = listOf(
            R.drawable.escudo11,
            R.drawable.escudo12,
            R.drawable.escudo13
        )
    ),
    Pasos(
        titular = "Segunda Pieza",
        description = "La segunda pieza está en la zona del patio y también tiene tres posibles ubicaciones:\n" +
                "1️⃣ En la torre del reloj, parte baja, al lado del cadáver.\n" +
                "2️⃣ Bajando las escaleras, a la derecha.\n" +
                "3️⃣ Cerca de la entrada al castillo.",
        imagenRes = listOf(
            R.drawable.escudo23,
            R.drawable.escudo22,
            R.drawable.escudo21
        )
    ),
    Pasos(
        titular = "Tercera Pieza",
        description = "La última pieza está en el cuarto de la pirámide. Activa la gravedad para poder alcanzarla. También puede aparecer en tres sitios:\n" +
                "1️⃣ Encima de la puerta que lleva al cuarto del teletransporte.\n" +
                "2️⃣ Encima de la zona donde puede aparecer el Pack-a-Punch.\n" +
                "3️⃣ Arriba, en la parte central exterior de la pirámide, donde están los Keepers.",
        imagenRes = listOf(
            R.drawable.escudo33,
            R.drawable.escudo32,
            R.drawable.escudo31
        )
    )
)