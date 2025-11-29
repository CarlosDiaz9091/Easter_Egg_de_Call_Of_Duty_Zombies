package diaz.carlos.zombies.dereisendrache.data

import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosRayo = listOf(
    Pasos(
        titular = "PASO 1",
        description = "En la zona de la trampa tesla habrá una veleta a la que le tenemos que disparar con el arco normal\n" +
                "y esta soltará una flecha rota la cual tenemos que tomar.",
        imagenRes = listOf(
            R.drawable.rayoflecha1,
            R.drawable.rayoflecharota
        )
    ),
    Pasos(
        titular = "PASO 2",
        description = "Alrededor del mapa habrán unas hogueras que debemos encender con nuestro arco.\n" +
                "Son 3:\n" +
                "1️⃣ En la sona saliendo de la sala princial\n" +
                "2️⃣ Al lado de la torre del reloj\n" +
                "3️⃣ En la zona del cohete por la derecha\n",
        imagenRes = listOf(
            R.drawable.hoguera1,
            R.drawable.hoguera2,
            R.drawable.hoguera3,
            R.drawable.hogueraencendida
        )
    ),
    Pasos(
        titular = "PASO 3",
        description = "Ir a la zona de la pirámide una vez cambiada la gravedad, correremos por las paredes y encender las placas de viento pasando por encima.",
        imagenRes = listOf(R.drawable.viento1)
    ),
    Pasos(
        titular = "PASO 4",
        description = "Se habrán encendido vasijas alrededor del mapa. Mata zombis cerca de ellas para cargarlas.\n" +
                "Una se encuentra en el área del teletransporte en la zona del cohete\n" +
                "Otra se encuentra en el pasillo de uno de los helipuertos, donde se encuentran las partes de la flecha de oscuridad arriba de DOUBLETAP\n" +
                "Y la que falta está debajo de la escalera de caracol en la torre del reloj\n",
        imagenRes = listOf(
            R.drawable.basijaelectrica1,
            R.drawable.basija1,
            R.drawable.basija2,
        )
    ),
    Pasos(
        titular = "PASO 5",
        description = "Carga el disparo del arco cerca de la vasija para electrificarlo.\n" +
                "Dispara a las 3 hogueras del PASO 2 con el disparo electrificado.",
        imagenRes = listOf(
            R.drawable.hoguerael1,
            R.drawable.hoguerael2,
            R.drawable.hoguerael3,
            R.drawable.hoguerael4,
            R.drawable.hoguerael5,
            R.drawable.hoguerael6,
        )
    ),
    Pasos(
        titular = "PASO 6",
        description = "Vuelve donde tomaste la flecha rota al principio y dejala Interactuando con una especie de humo en el suelo.\n" +
                "Tras unos segundos, se te dará la flecha Electrica Completa.",
        imagenRes = listOf(
            R.drawable.rayoflechafinal2,
            R.drawable.flechaelectrica,
        )
    ),
    Pasos(
        titular = "PASO 7",
        description = "Vamos a la zona de la pirámide y colocamos la flecha en el altar correspondiente para matar zombies. Una vez hecho esto, seremos recompensados con el arco Eléctrico.",
        imagenRes = listOf(
            R.drawable.efinal1,
            R.drawable.efinal2,
            R.drawable.arcoelectrico
        )
    )
)