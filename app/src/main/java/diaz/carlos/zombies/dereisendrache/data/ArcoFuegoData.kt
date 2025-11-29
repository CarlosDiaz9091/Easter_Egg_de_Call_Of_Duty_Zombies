package diaz.carlos.zombies.dereisendrache.data

import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosFuego = listOf(
    Pasos(
        titular = "PASO 1",
        description = "En la torre del reloj debemos subir por la escalera de caracol y al final habrá un símbolo al cual le tenemos que disparar con el arco normal." +
                "\nHaciendo esto romperemos la pared y conseguiremos la flecha rota.",
        imagenRes = listOf(
            R.drawable.fuegopaso1,
            R.drawable.fuegopaso12
        )
    ),
    Pasos(
        titular = "PASO 2",
        description = "Una vez hecho esto, tendremos que bajar a la zona del cohete y esperar a que comience la prueba." +
                "\nNos pondremos a cubierto y cuando volvamos a salir, en la parte derecha habrá una piedra iluminada ala que le tendremos que disparar un ataque cargado del arco.",
        imagenRes = listOf(
            R.drawable.fuegopaso21,
            R.drawable.fuegopaso22
        )
    ),
    Pasos(
        titular = "PASO 3",
        description = "Una vez disparado ala piedra, Usando los helipuertos, dispara a los tres círculos en el suelo:\n" +
                "· Primer círculo: al lado de la torre del reloj donde conseguiste las piezas de la flecha.\n" +
                "· Segundo círculo: en la trampa tesla, frente a la cabina.\n" +
                "· Tercer círculo: en el pequeño patio fuera de la sala inicial.",
        imagenRes = listOf(
            R.drawable.circulo2,
            R.drawable.circulo1,
            R.drawable.circulo3
        )
    ),
    Pasos(
        titular = "PASO 4",
        description = "Mata a unos cuantos zombies estando dentro de los círculos.",
        imagenRes = listOf(R.drawable.fuegopaso4)
    ),
    Pasos(
        titular = "PASO 5",
        description = "Tendremos que subir a la torre del reloj e interactuar en el mecanismo donde tomamos la flecha rota." +
                "\nEn el mecanismo aparecerá un símbolo y pueden ser 3: la cruz, las 2 flechas y las 3 flechas." +
                "\nEl símbolo que la torre haya dado corresponderá a una chimenea. Tendremos que colocarnos en el circulo encendido y mediante ataque del arco ir llevando la energía en forma de pequeños volcanes." +
                "\nTendremos 4 disparos para llevar la energía." +
                "\n" +
                "\nSímbolo de la cruz: Del circulo de la zona este del spawn a la chimenea de la zona de las habitaciones.\n" +
                "\n" +
                "Símbolo de las 3 flechas: Del circulo de la torre del reloj a la chimenea de cerca del patio interior.\n" +
                "\n" +
                "Símbolo de las 2 flechas: Circulo de la trampa tesla a la chimenea del salón principal.",
        imagenRes = listOf(
            R.drawable.fuegosimbolo,
            R.drawable.f4,
            R.drawable.f3,
            R.drawable.f2,
            R.drawable.fogatadisparo,
            R.drawable.fogatahecho
        )
    ),
    Pasos(
        titular = "PASO 6",
        description = " En la zona de la trampa tesla interactuamos con la bola de fuego para que nos de la flecha de fuego completa.",
        imagenRes = listOf(
            R.drawable.bolafuego1,
            R.drawable.bolafuego2,
            R.drawable.bolafuego3
        )
    ),
    Pasos(
        titular = "PASO 7",
        description = "Vamos a la zona de la pirámide y colocamos la flecha en el altar correspondiente para matar zombies. Una vez hecho esto, seremos recompensados con el arco de Fuego",
        imagenRes = listOf(R.drawable.arcofuego)
    )
)