package diaz.carlos.zombies.dereisendrache.data
import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosRagnarok = listOf(
    Pasos(
        titular = "Primera Pieza",
        description = "Dirígete y activa la trampa tesla por 1000 puntos. Esto debería dejar la pieza en algún lugar del mapa. Usa los helipuertos para volar por el cielo y agarrar la pieza. ",
        imagenRes = listOf(
            R.drawable.ragnarok1
        )
    ),
    Pasos(
        titular = "Segunda Pieza",
        description = "La siguiente pieza se encuentra en la Plataforma de Cohetes.\n" +
                "Quédate en el área hasta que comience la cuenta regresiva del lanzamiento del cohete.\n" +
                "Corre hacia la parte trasera de la plataforma de lanzamiento y acciona el interruptor con una luz verde encima.\n" +
                "Esto estará en la planta baja. Luego corre rápidamente detrás de las puertas blindadas hasta el teletransportador antes de que se cierren.\n" +
                "Busca la consola con tres luces cerca del teletransportador.\n" +
                "Una vez que las tres luces de la consola estén verdes fijas, tendrás la opción de presionar el botón.\n" +
                "Esto colocará una de las segunda pieza dentro del teletransportador. ",
        imagenRes = listOf(
            R.drawable.ragnarok2_1,
            R.drawable.ragnarok2_2,
            R.drawable.ragnarok2_3
        )
    ),
    Pasos(
        titular = "Tercera Pieza",
        description = "La pieza final se encuentra dentro del Panzersoldat.\n" +
                "Este es el enemigo mecanizado que aparece cerca de la ronda 12.\n" +
                "Una vez que lo mates, agarra la pieza que está justo al lado de donde lo mataste.",
        imagenRes = listOf(
            R.drawable.escudo33,
        )
    )
)