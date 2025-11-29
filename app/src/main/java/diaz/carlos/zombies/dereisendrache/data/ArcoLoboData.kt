package diaz.carlos.zombies.dereisendrache.data

import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosLobo = listOf(
    Pasos(
        titular = "PASO 1",
        description = "Una vez que ya tengamos el arco, tenemos que buscar cuatro pinturas y activarlas en el orden correcto.\n" +
                "El orden de las pinturas siempre es el mismo, sin embargo, su localización es la que varía.\n" +
                "Hay cuatro pinturas,\n" +
                "1️⃣ La de un hombre con 2 animales extraños.\n" +
                "2️⃣ La de un hombre montando un caballo con una bandera.\n" +
                "3️⃣ Una tormenta eléctrica.\n" +
                "4\uFE0F⃣ Un hombre con otro hombre.\n " +
                "PISTA; Los Cuadros Se encuentrán En:\n" +
                "Primero en el cuarto de Speed Cola subiendo las escaleras a la derecha.\n" +
                "Otro va a estar en el cuarto del candelabro después de pasar por Mule Kick.\n" +
                "Otro va a estar en la torre del reloj antes de las escaleras de caracol.\n" +
                "Otro va a estar en los cuartos de Samantha y Maxis hasta el final antes de entrar a la zona donde está la energía.\n" +
                "Tras completar el orden, escucharás notas de piano y el aullido de un lobo.\n" +
                "Luego, ve a la zona de rituales y rompe la pared para conseguir los trozos de la flecha.",
        imagenRes = listOf(
            R.drawable.lobo2animales,
            R.drawable.lobocaballo,
            R.drawable.lobotormenta,
            R.drawable.lobootrohombre,
            R.drawable.loboflecharota
        )
    ),
    Pasos(
        titular = "PASO 2",
        description = "Ve a la zona del cohete y dispara una flecha en la base de la bandera visible desde el teletransporte. Caerá un cráneo de lobo.",
        imagenRes = listOf(
            R.drawable.lobobandera,
            R.drawable.lobocraneo
        )
    ),
    Pasos(
        titular = "PASO 3",
        description = "Coloca la pieza en el altar correspondiente en la zona de sacrificios de la pirámide.\n" +
                "Tenemos que interactuar para poner el cráneo de lobo al otro esqueleto que hay en ese lugar\n" +
                "Aparecerá el alma de un lobo que te guiará al siguiente paso.",
        imagenRes = listOf(
            R.drawable.loboesqueleto,
            R.drawable.loboesqueleto2
        )
    ),
    Pasos(
        titular = "PASO 4",
        description = "Sigue al lobo a tres ubicaciones y mata zombis cerca de ellas para que el lobo excave y recojas las piezas.",
        imagenRes = listOf(
            R.drawable.lobobusqueda1,
            R.drawable.matarzombieslobo,
            R.drawable.loboescarba,
            R.drawable.piezaslobo
        )
    ),
    Pasos(
        titular = "PASO 5",
        description = "Tras recoger las tres piezas, espera el modo de gravedad reducida, corre por la pared y dispara al símbolo de los dos lobos.\n" +
                "Se creará un saliente donde colocarás las piezas y se formará un esqueleto que te entrega la flecha Completa.",
        imagenRes = listOf(
            R.drawable.lobolugar,
            R.drawable.lobolugar2,
            R.drawable.lobolugar3,
            R.drawable.fechadelobo
        )
    ),
    Pasos(
        titular = "PASO 6",
        description = "Vamos a la zona de la pirámide y colocamos la flecha en el altar correspondiente para matar zombies. Una vez hecho esto, seremos recompensados con el arco de Lobo",
        imagenRes = listOf(
            R.drawable.lfinal1,
            R.drawable.lfinal2,
            R.drawable.arcolobo,
        )
    ),
)