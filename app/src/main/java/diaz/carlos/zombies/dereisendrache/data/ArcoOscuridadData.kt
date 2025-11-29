package diaz.carlos.zombies.dereisendrache.data

import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosOscuridad = listOf(
    Pasos(
        titular = "PASO 1",
        description = "La ubicación de las partes de la flecha rota estará encima de Double Tap," +
                "necesitaremos romper la pared con el arco normal.",
        imagenRes = listOf(
            R.drawable.lugar1,
            R.drawable.lugar2,
            R.drawable.rota
        )
    ),
    Pasos(
        titular = "PASO 2",
        description = "En la zona que hay entre el patio interior y la coz, veremos en el suelo una baldosa con los bordes de color rosa. " +
                "Para continuar, tienes que matar a un zombi justo encima de ella con un ataque cuerpo a cuerpo," +
                "la baldosa se romperá y tendrás que interactuar con el agujero que has dejado para que salga una vasija.",
        imagenRes = listOf(
            R.drawable.oscuridadpaso2,
            R.drawable.oscuridadpaso22
        )
    ),
    Pasos(
        titular = "PASO 3",
        description = "Tienes que recoger seis calaveras que él alma te mencionara, las cuales se muestran a continuacion.",
        imagenRes = listOf(
            R.drawable.calavera1,
            R.drawable.calavera2,
            R.drawable.calavera3,
            R.drawable.calavera4,
            R.drawable.calavera5,
            R.drawable.calavera6,
        )

    ),
    Pasos(
        titular = "PASO 4",
        description = "Tienes que llevar 6 zombis scrolers hacia la zona donde está la vasija " +
                "y las calaveras que has conseguido los sacrificaran, hasta entonces habrá pasado el paso. ",
        imagenRes = listOf(
            R.drawable.oscuridadpaso41,
            R.drawable.oscuridadpaso42
        )
    ),
    Pasos(
        titular = "PASO 5",
        description = "Debes matar zombis y esperar te entreguen una especie de símbolos rosas, " +
                "\nRECOMENDACION para este paso es matar con armas normales, pues esto general que se aparezcan más figuras en menos tiempo.",
        imagenRes = listOf(
            R.drawable.zombies,
            R.drawable.simbolos
        )
    ),
    Pasos(
        titular = "PASO 6",
        description = "Debes disparar con el arco a la vasija y escuchar lo que te dice," +
                " tras eso, debes ir a la zona central que hay entre la habitación de la luz y " +
                "la zona de las habitaciones y en las estatuas de caballeros debes buscar el símbolo que te ha dicho " +
                "y ver que símbolo te da esa estatua.",
        imagenRes = listOf(
            R.drawable.caballero
        )
    ),
    Pasos(
        titular = "PASO 7",
        description = " Sabiendo los símbolos por orden, debes dispararles para completar el paso." +
                "\nOJO: si fallas debes salir de la sala, pues el espíritu se enoja y te matará.",
        imagenRes = listOf(
            R.drawable.oscuridadpaso7
        )
    ),
    Pasos(
        titular = "PASO 8",
        description = "Tienes que presionar el botón de acción y la vasija te entregará la flecha ya realizada.",
        imagenRes = listOf(
            R.drawable.flecha
        )
    ),
    Pasos(
        titular = "PASO 9",
        description = "Vamos a la zona de la pirámide y colocamos la flecha en el altar correspondiente para matar zombies. Una vez hecho esto, seremos recompensados con el arco de Oscuridad",
        imagenRes = listOf(
            R.drawable.oscuridadfinal,
            R.drawable.arcooscuro
        )
    )
)