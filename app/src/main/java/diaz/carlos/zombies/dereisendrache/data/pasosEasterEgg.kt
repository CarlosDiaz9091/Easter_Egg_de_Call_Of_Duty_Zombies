package diaz.carlos.zombies.dereisendrache.data

import diaz.carlos.zombies.R
import diaz.carlos.zombies.dereisendrache.Pasos

val pasosEasterEgg = listOf(

    Pasos(
        titular = "PASO 1",
        description = "Conseguir el Arco de los Antiguos.\n\n" +
                "Debes alimentar los 3 dragones de piedra.\n" +
                "Ubicaciones:\n" +
                "1️⃣ Pasando la trampa de la puerta del castillo.\n" +
                "2️⃣ En la iglesia bajo el reloj.\n" +
                "3️⃣ En la sala de la pirámide.\n\n" +
                "Al completar los tres, el arco aparecerá detrás de una tumba.",
        imagenRes = listOf(
            R.drawable.dragon1,
            R.drawable.dragon2,
            R.drawable.dragon3,
            R.drawable.arco1,
            R.drawable.arco2
        )
    ),

    Pasos(
        titular = "PASO 2",
        description = "Activar la sala anti-gravedad.\n\n" +
                "Párate en las 4 losas de presión alrededor de la pirámide durante 5 segundos o menos.",
        imagenRes = listOf(
            R.drawable.piramide,
            R.drawable.antigravedad1,
            R.drawable.antigravedad2
        )
    ),

    Pasos(
        titular = "PASO 3",
        description = "Mejorar un arco por cada jugador.\n\n" +
                "Antes de tomar el arco mejorado debes disparar a las chispas sobre el teletransportador con un arco sin mejorar.\n" +
                "Si cambian de azul a naranja y suena un audio, continúa.",
        imagenRes = listOf(
            R.drawable.chispas1,
            R.drawable.arcoelectrico,
            R.drawable.arcofuego,
            R.drawable.arcooscuro,
            R.drawable.arcolobo,
        )
    ),

    Pasos(
        titular = "PASO 4",
        description = "Disparar 4 chispas alrededor del mapa con un arco mejorado.\n\n" +
                "Posibles ubicaciones:\n" +
                "1️⃣ Radio en Speed Cola.\n" +
                "2️⃣ Reloj arriba del segundo dragon de piedra\n" +
                "3️⃣ Reloj de pared cerca de Kuda.\n" +
                "4\uFE0F⃣ Teléfono cerca de la electricidad.\n" +
                "5\uFE0F⃣ Globo terráqueo en la habitación de Samantha.\n" +
                "6\uFE0F⃣ Cajas sobre Double Tap.\n" +
                "7\uFE0F⃣ Llanta del carro saliendo de Double Tap.\n" +
                "8\uFE0F⃣ Teléfono en el spawn junto a Quick Revive.\n" +
                "9\uFE0F⃣ En la parte superior en la torre del reloj.\n" +
                "⚠\uFE0F ADVERTENCIA: Si tardan 1-2 minutos en contrar una chispa el paso se cancelará\n" +
                "y escucharán un sonido de fallo, volver a buscar en la siguiente ronda.",
        imagenRes = listOf(
            R.drawable.chispa1,
            R.drawable.chispa2,
            R.drawable.chispa3,
            R.drawable.chispa4,
            R.drawable.chispa5,
            R.drawable.chispa6,
            R.drawable.chispa7,
            R.drawable.chispa8,
            R.drawable.chispa9,
        )
    ),

    Pasos(
        titular = "PASO 5",
        description = "Viajar al pasado.\n\n" +
                "El teletransportador se volverá morado. Todos los jugadores deben entrar.\n" +
                "En el pasado debes:\n" +
                "1️⃣ Tomar el tubo azul en una esquina a la izquierda.\n" +
                "2️⃣ Tomar los fusibles sobre unas cajas a la derecha.\n" +
                "3️⃣ Memorizar el código que el doctor pone en la caja fuerte.\n\n" +
                "Al volver aparecerá un Panzer en la plataforma de lanzamiento.",
        imagenRes = listOf(
            R.drawable.pasado1,
            R.drawable.pasado2,
            R.drawable.pasado3,
            R.drawable.pasado4,
        )
    ),
    Pasos(
        titular = "PASO 6",
        description = "Abrir la caja fuerte.\n\n" +
                "En este paso tienen que ir a la trampa tesla y tienen que interactuar con el motor del centro,\n" +
                "tienen que colocar los fusibles en la parte izquierda del motor y en la parte derecha tienen que cambiar la flecha hacia Protect\n" +
                "Despues tienen que ir a la terminal que esta a la a un lado de la torre del reloj y deben colocar el codigo que coloco el doctor en el pasado\n" +
                "⚠\uFE0F ADVERTENCIA: si fallan en el codigo tienen que repetir el paso del Volver al pasado,\n\n" +
                "Si lo hicieron bien tienen que ir a la caja fuerte que esta en la sala del teleporter y tomar los fusibles que estan dentro.",
        imagenRes = listOf(
            R.drawable.cajafuerte1,
            R.drawable.cajafuerte2,
            R.drawable.cajafuerte3,
            R.drawable.cajafuerte4,
        )
    ),
    Pasos(
        titular = "PASO 7",
        description = "SIMON DICE.\n\n" +
                "Una vez tomado los fusibles de la caja fuerte tienen que colocarlos en la trampa tesla 1 en cada torre,\n" +
                "Referencia veran que a los laterales tienen como 3 rayos de electricidad, deben colocar en los huecos de cada torre para que sean 6 en cada torre,\n" +
                "una vez colocado los fusibles en las 2 torres deben cambiar el motor a modo Destroy.\n" +
                "Y ahora deben jugar a SIMON DICE, esto consta en repetir el simbolo mostrado en la terminal,\n" +
                "Deben jugarlo en 2 terminales,\n" +
                "1️⃣ A un lado de la torre del reloj\n" +
                "2️⃣ En la zona de lanzamiento del cohete\n",
        imagenRes = listOf(
            R.drawable.demsey1,
            R.drawable.demsey2,
            R.drawable.demsey3,
            R.drawable.demsey4,
            R.drawable.demsey5,
            R.drawable.demsey6,
        )
    ),
    Pasos(
        titular = "PASO 8",
        description = "Traer a Dempsey.\n\n" +
                "Una vez que hallan hecho bien el simon dice veran que las bolas de la trampa tesla estan iluminadas con humo.\n\n" +
                "⚠\uFE0F ADVERTENCIA: si no es asi debes repetir el simon dice en las 2 terminales.\n" +
                "Si lo hiciste correcto tienes que darle al boton verde en la parte trasera del motor de la trampa telsa esto hará que caiga Dempsey y el dispositivo vril.\n",
        imagenRes = listOf(
            R.drawable.demsey7,
            R.drawable.demsey8,
            R.drawable.demsey9,
            R.drawable.demsey10,
            R.drawable.demsey11,
            R.drawable.demsey12,
        )
    ),
    Pasos(
        titular = "RECOMENDACIÓN",
        description = " Viajen de nuevo al pasado repitiendo el paso antes mencionado, y al momento en que estan en el pasado\n" +
                "Dirijanse hacia la parte derecha y veran un panel encima de una mesa que dice Sample 1 y Sample 2,\n" +
                "Ahí deben interactuar, una vez que interactuen dirijanse a la puerta y veran que hay una caja abierta,\n" +
                "Interactuen con la caja hasta que desaparezca una piedra.\n\n" +
                "Posiblemente la necesitarán para el siguiente paso\n",
        imagenRes = listOf(
            R.drawable.piedra1,
            R.drawable.piedra2,
        )
    ),
    Pasos(
        titular = "PASO 9",
        description = "Revivir al Guardian.\n\n" +
                "Después de tomar el dispositivo vrill tendremos que llevarla a donde tomamos el primer arco y colocarla en el hueco de la tumba\n" +
                "Una vez hecho veran que el espiritu de un guardian saldra y se movera y se detendra.\n" +
                "Una vez detenido veran que hay un circulo en frente de el, si se ponen dentro del circulo veran que se ilumina una parte de su pantalla\n" +
                "Deben matar zombies dentro del circulo hasta que el Guardian se mueva de posición\n\n" +
                "⚠\uFE0F ADVERTENCIA: Esto lo debemos hacer con un arco dependiendo el color de la pantalla.\n\n" +
                "⚠\uFE0F ADVERTENCIA: Hay una parte a un lado de Double tap ahí debemos de colocar la piedra que tomamos del pasado.\n\n" +
                "Una vez terminado de alimentar al Guardian veran que toma forma fisica y se dirijira a la zona de la piramide.\n",
        imagenRes = listOf(
            R.drawable.guardian1,
            R.drawable.guardian2,
            R.drawable.guardian3,
            R.drawable.guardian4,
        )
    ),
    Pasos(
        titular = "PASO 10",
        description = "LUCHA DEL JEFE: Guardian Corrompido.\n\n" +
                "Una vez el Guardian este en la piramide debemos colocar el tubo azul faltante en una de las esquinas de la piramide.\n" +
                "Una vez colocado el tubo debemos armar las Ragnarock y cada jugador debe pararse encima de una placa al rededor de la piramide justo como si fueran a activarla la gravedad de nuevo.\n" +
                "Colocamos las Ragnarock justo encima de la placa todos los jugadores a la vez.\n" +
                "Si lo hicimos bien se teletransportaran a otro lado y veremos al Guardian atacarnos.\n\n" +
                "⚠\uFE0F ADVERTENCIA: Para derrotar al Guardian deben esperar a que se coloque en el centro del mapa.\n" +
                "Veremos que debajo de Él hay un humo azul, 1 jugador debe colocar las ragnarock justo debajo del Guardian.\n" +
                "Si las colocamos bien veremos que el guardian se debilita, en ese momento debemos dispararle a su pecho iluminado. (NO OLVIDES TOMAR LAS RAGNAROCK DEL PISO)\n\n" +
                "Esto se debe repetir 3 o mas veces para derrotarlo.\n",
        imagenRes = listOf(
            R.drawable.jefe1,
            R.drawable.jefe2,
            R.drawable.jefe3,
            R.drawable.jefe4,
            R.drawable.jefe5,
            R.drawable.jefe6,
        )
    ),
    Pasos(
        titular = "PASO 11",
        description = "Final del Easter Egg.\n\n" +
                "Una vez derrotado al Guardian deben colocar la llave de invocacion en el centro de la piramide\n" +
                "Esperamos unos segundos a que se llene\n" +
                "Una vez se llene sonara un sonido y la llave brillara de color amarillo, deben tomarla e ir a la terminal a un lado de la torre del reloj e interactuar en el centro de la terminar.\n",
        imagenRes = listOf(
            R.drawable.final1,
            R.drawable.final2,
            R.drawable.final3,
            R.drawable.final4,
        )
    ),
    Pasos(
        titular = "\uD83C\uDFC6 LOGRO OBTENIDO",
        description = "El Guardian de Mi Hermano.\n\n",
    )

)