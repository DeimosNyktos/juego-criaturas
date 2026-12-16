package criaturas;

import java.util.Random;
import java.util.Scanner;

/*
 * =========================================================================
 *   BATALLA DE CRIATURAS
 *   M3 Programación · 1º DAW · INS La Ferreria
 * =========================================================================
 *
 *   CÓMO FUNCIONA ESTE ARCHIVO
 *   --------------------------
 *   - El juego ya está montado: el main y las "partidas" (al final del
 *     archivo) ya llaman a todas las funciones. Lo hizo tu profe.
 *   - Las funciones están VACÍAS. Cada sesión rellenarás una o dos.
 *   - Cada función tiene encima su descripción: QUÉ HACE, qué RECIBE,
 *     qué DEVUELVE y un EJEMPLO. Léela entera antes de empezar.
 *
 *   LAS MARCAS
 *   ----------
 *   [TE TOCA]   -> esto lo programas tú.
 *   [NO TOCAR]  -> esto ya está hecho. Puedes (¡y debes!) leerlo.
 *
 *   EL FORMATO DE CADA RETO
 *   -----------------------
 *   [CÓDIGO]              -> escribes el código de la función.
 *   [DIAGRAMA -> CÓDIGO]  -> el profe te da el diagrama; tú lo programas.
 *   [CÓDIGO -> DIAGRAMA]  -> la función ya está hecha; tú dibujas su diagrama.
 *   [DIAGRAMA + CÓDIGO]   -> primero dibujas el diagrama, luego lo programas.
 *
 *   LA NORMA DE ORO
 *   ---------------
 *   Usa los PARÁMETROS que recibe la función: son las variables que te
 *   damos. Si de verdad necesitas una variable nueva, déjala escrita con
 *   un comentario que explique para qué sirve.
 *
 * =========================================================================
 */
public class JuegoCriaturas {

    // =====================================================================
    //  SEMANA ACTUAL  ->  [NO TOCAR] hasta que te lo diga el profe
    //  Con 1 se juega la versión de la semana 1, con 2 la de la semana 2...
    // =====================================================================
    static final int SEMANA = 4;

    // Herramientas compartidas por todo el programa [NO TOCAR]
    static Scanner lector = new Scanner(System.in);
    static Random generador = new Random();

    // =====================================================================
    //  [TE TOCA] TU FICHA DE CRIATURA  ->  copia aquí tu ficha de papel
    //
    //  NORMAS DE EQUILIBRIO:
    //    - PS (puntos de salud) entre 80 y 150      <- lo comprueba esCriaturaLegal
    //    - ATQ + DEF no puede pasar de 45           <- lo comprueba esCriaturaLegal
    //    - Potencia de cada ataque: entre 10 y 25   <- lo comprueba sonAtaquesLegales
    //
    //  "static final" = es un dato FIJO: no cambia durante el programa.
    //  Por eso se escribe EN_MAYUSCULAS.
    // =====================================================================
    static final String MI_NOMBRE = "Flamazine";
    static final String MI_TIPO = "fuego";        // "fuego", "agua" o "planta" (en minúsculas)
    static final int MI_PS = 150;
    static final int MI_ATQ = 25;
    static final int MI_DEF = 20;
    static final String MI_ATAQUE1 = "Llamarada";
    static final int MI_POTENCIA1 = 25;
    static final String MI_ATAQUE2 = "Ascuas";
    static final int MI_POTENCIA2 = 25;

    // SEMANA 4 [TE TOCA]: tu criatura aprende 2 ataques más (cambia los ???)
    static final String[] MIS_ATAQUES = {MI_ATAQUE1, MI_ATAQUE2, "Lanzallamas", "Envite Ígneo"};
    static final int[] MIS_POTENCIAS = {MI_POTENCIA1, MI_POTENCIA2, 25, 25};

    // =====================================================================
    //  [NO TOCAR] EL RIVAL
    // =====================================================================
    static final String RIVAL_NOMBRE = "Gusarbol";
    static final String RIVAL_TIPO = "planta";
    static final int RIVAL_PS = 100;
    static final int RIVAL_ATQ = 18;
    static final int RIVAL_DEF = 12;
    static final String RIVAL_ATAQUE1 = "Latigazo";
    static final int RIVAL_POTENCIA1 = 15;
    static final String RIVAL_ATAQUE2 = "Hoja afilada";
    static final int RIVAL_POTENCIA2 = 20;

    static final int POCION_CURA = 30;          // PS que cura una poción
    static final int MAX_TURNOS = 50;           // [NO TOCAR] si un combate llega a 50 turnos, acaba en empate

    // SEMANA 4 [NO TOCAR]: la Torre de rivales
    static final String[] TIPOS = {"fuego", "agua", "planta"};
    static final String[] TORRE_NOMBRES = {"Gusarbol", "Charcolin", "Brasilla"};
    static final String[] TORRE_TIPOS = {"planta", "agua", "fuego"};
    static final int[] TORRE_PS = {100, 110, 120};
    static final int[] TORRE_ATQ = {18, 20, 22};
    static final int[] TORRE_DEF = {12, 14, 16};
    static final int[] TORRE_POTENCIAS = {15, 18, 20};

    // =====================================================================
    //  [NO TOCAR] MAIN: solo elige qué versión del juego se ejecuta
    // =====================================================================
    public static void main(String[] args) {
        switch (SEMANA) {
            case 1:
                partidaSemana1();
                break;
            case 2:
                partidaSemana2();
                break;
            case 3:
                partidaSemana3();
                break;
            case 4:
                partidaSemana4();
                break;
            default:
                System.out.println("SEMANA tiene que valer 1, 2, 3 o 4.");
        }
    }

    // #####################################################################
    // #####################################################################
    //
    //   SEMANA 1 · "EL PRIMER GOLPE"
    //   Funciones · println · if / else · && · switch · (int)
    //
    // #####################################################################
    // #####################################################################

    /* ---------------------------------------------------------------------
     * RETO 1.1 · mostrarBienvenida                              [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra por pantalla el título del juego.
     * RECIBE:    nada.
     * DEVUELVE:  nada (por eso es "void").
     * EJEMPLO:   puedes inventarte el diseño, por ejemplo:
     *              =====================================
     *                      BATALLA DE CRIATURAS
     *              =====================================
     * ------------------------------------------------------------------- */
    static void mostrarBienvenida() {
        // [TE TOCA]
        
        System.out.println("=====================================");
        System.out.println("        BATALLA DE CRIATURAS");
        System.out.println("=====================================");

    }

    /* ---------------------------------------------------------------------
     * RETO 1.2 · mostrarFicha                                   [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra la ficha de UNA criatura.
     *            Sirve para tu criatura y también para el rival:
     *            ¡por eso recibe los datos como parámetros!
     * RECIBE:    nombre, tipo, ps, atq y def de la criatura.
     * DEVUELVE:  nada (void).
     * PISTA:     con println y + se juntan textos y números:
     *              System.out.println("PS: " + ps);
     * EJEMPLO:   mostrarFicha("Flamaroc", "fuego", 120, 25, 15) muestra:
     *              ------------------------------
     *               Flamaroc [fuego]
     *               PS: 120  ATQ: 25  DEF: 15
     *              ------------------------------
     * EXTRA:     ¿te atreves a alinearla con printf? (teoría 4.3)
     * ------------------------------------------------------------------- */
    static void mostrarFicha(String nombre, String tipo, int ps, int atq, int def) {
        // [TE TOCA]
        
        System.out.println("------------------------------");
        System.out.printf(" %s [%s]%n PS: %d ATQ: %d DEF: %d%n", nombre, tipo, ps, atq, def);
        System.out.println("------------------------------");

    }

    /* ---------------------------------------------------------------------
     * RETO 1.3 · esCriaturaLegal                   [DIAGRAMA -> CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Es el "árbitro anti-trampas". Comprueba que la criatura
     *            cumple las 2 NORMAS DE EQUILIBRIO:
     *              - ps entre 80 y 150 (los dos incluidos)
     *              - atq + def no pasa de 45
     *            Si no existiera, alguien pondría 9999 PS y ganaría siempre.
     * RECIBE:    ps, atq y def de la criatura.
     * DEVUELVE:  true si cumple LAS DOS normas; false si falla alguna.
     * EJEMPLOS:  esCriaturaLegal(120, 25, 15)  -> true
     *            esCriaturaLegal(200, 25, 15)  -> false (demasiados PS)
     *            esCriaturaLegal(100, 30, 20)  -> false (30 + 20 = 50 > 45)
     * DIAGRAMA:  te lo da el profe en el enunciado.
     * ------------------------------------------------------------------- */
    static boolean esCriaturaLegal(int ps, int atq, int def) {
        // [TE TOCA]
        
        boolean legal;   // resultado que se devuelve al final
        if (ps >= 80 && ps <= 150) {
            if (atq + def <= 45) {
                legal = true;
            } else {
                legal = false;
            }
        } else {
            legal = false;
        }

        return legal;
    }

    /* ---------------------------------------------------------------------
     * RETO 1.4 · aplicarDanyo                      [CÓDIGO -> DIAGRAMA]
     * ---------------------------------------------------------------------
     * ¡ESTA YA ESTÁ HECHA! Tu trabajo: dibujar su DIAGRAMA DE FLUJO.
     *
     * QUÉ HACE:  Resta el daño a los PS de una criatura.
     *            Los PS nunca pueden quedar negativos: como mínimo 0.
     * RECIBE:    los ps actuales y el daño recibido.
     * DEVUELVE:  los PS que le quedan.
     * EJEMPLOS:  aplicarDanyo(100, 66) -> 34
     *            aplicarDanyo(34, 66)  -> 0   (no -32)
     * ------------------------------------------------------------------- */
    static int aplicarDanyo(int ps, int danyo) {
        // [NO TOCAR]
        int psRestantes = ps - danyo;
        if (psRestantes < 0) {
            psRestantes = 0;
        }
        return psRestantes;
    }

    /* ---------------------------------------------------------------------
     * RETO 1.5 · obtenerPotencia                   [DIAGRAMA -> CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  El jugador elige un ataque en el menú escribiendo 1 o 2.
     *            Esta función devuelve la POTENCIA (la fuerza) del ataque
     *            que ha elegido. Si escribe otro número, la criatura
     *            "se tropieza" y la potencia es 0.
     * RECIBE:    opcion    -> el número que ha escrito el jugador
     *            potencia1 -> la potencia de tu ATAQUE 1 (MI_POTENCIA1)
     *            potencia2 -> la potencia de tu ATAQUE 2 (MI_POTENCIA2)
     * DEVUELVE:  potencia1 si opcion es 1, potencia2 si opcion es 2,
     *            y 0 en cualquier otro caso.
     * ASÍ SE USA EN EL JUEGO (con la ficha de Flamaroc):
     *              1. Brasa (potencia 20)        <- potencia1 vale 20
     *              2. Embestida (potencia 15)    <- potencia2 vale 15
     *              El jugador escribe 2          <- opcion vale 2
     *              obtenerPotencia(2, 20, 15) devuelve 15
     * EJEMPLOS:  obtenerPotencia(1, 20, 15) -> 20
     *            obtenerPotencia(2, 20, 15) -> 15
     *            obtenerPotencia(7, 20, 15) -> 0
     * OBLIGATORIO: usar switch.
     * DIAGRAMA:  te lo da el profe en el enunciado.
     * ------------------------------------------------------------------- */
    static int obtenerPotencia(int opcion, int potencia1, int potencia2) {
        // [TE TOCA]
        int potencia;
        switch (opcion){
            case 1:
                potencia = potencia1;
                break;
            case 2: 
                potencia = potencia2;
                break;
            default:
                potencia = 0;
        }

        return potencia;
    }

    /* ---------------------------------------------------------------------
     * [NO TOCAR] calcularMultiplicador          (no es un reto: ya está hecha)
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Decide si un ataque es eficaz según los tipos.
     *            Fuego gana a planta, planta gana a agua, agua gana a fuego.
     * RECIBE:    el tipo de quien ataca y el tipo de quien defiende.
     * DEVUELVE:  2.0 si el atacante tiene ventaja, 1.0 si son del mismo
     *            tipo y 0.5 si tiene desventaja.
     * EJEMPLOS:  calcularMultiplicador("fuego", "planta") -> 2.0
     *            calcularMultiplicador("agua", "agua")    -> 1.0
     *            calcularMultiplicador("planta", "fuego") -> 0.5
     * ------------------------------------------------------------------- */
    static double calcularMultiplicador(String tipoAtacante, String tipoDefensor) {
        // [NO TOCAR]
        double multiplicador;
        if ((tipoAtacante.equals("fuego") && tipoDefensor.equals("planta"))
                || (tipoAtacante.equals("planta") && tipoDefensor.equals("agua"))
                || (tipoAtacante.equals("agua") && tipoDefensor.equals("fuego"))) {
            multiplicador = 2.0;
        } else if (tipoAtacante.equals(tipoDefensor)) {
            multiplicador = 1.0;
        } else {
            multiplicador = 0.5;
        }
        return multiplicador;
    }

    /* ---------------------------------------------------------------------
     * [NO TOCAR] sonAtaquesLegales               (no es un reto: ya está hecha)
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Comprueba la 3ª norma de la ficha: la potencia de cada
     *            ataque tiene que estar entre 10 y 25 (los dos incluidos).
     *            Así nadie puede poner un ataque de potencia 999.
     * RECIBE:    la potencia de tu ataque 1 y la de tu ataque 2.
     * DEVUELVE:  true si las dos están entre 10 y 25; false si no.
     * ------------------------------------------------------------------- */
    static boolean sonAtaquesLegales(int potencia1, int potencia2) {
        // [NO TOCAR]
        boolean legales;
        if (potencia1 >= 10 && potencia1 <= 25 && potencia2 >= 10 && potencia2 <= 25) {
            legales = true;
        } else {
            legales = false;
        }
        return legales;
    }

    /* ---------------------------------------------------------------------
     * RETO 1.6 · calcularDanyo                      [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Calcula cuánto daño hace un ataque:
     *              daño = (potencia + atq - defRival) x multiplicador
     *            pasado a entero con (int).
     *            Si sale menor que 1, el daño es 1 (un ataque siempre
     *            hace algo de daño).
     * RECIBE:    potencia      -> la fuerza del ataque elegido (la da obtenerPotencia)
     *            atq           -> el ataque de la criatura que golpea
     *            defRival      -> la defensa de la criatura que recibe el golpe
     *            multiplicador -> 2.0 ventaja, 1.0 mismo tipo, 0.5 desventaja
     *                             (lo da calcularMultiplicador)
     * DEVUELVE:  el daño (un int).
     * A MANO:    calcularDanyo(20, 25, 12, 2.0):
     *              20 + 25 = 45  ->  45 - 12 = 33  ->  33 x 2.0 = 66.0  ->  66
     * EJEMPLOS:  calcularDanyo(20, 25, 12, 2.0) -> 66   (33 x 2.0)
     *            calcularDanyo(20, 25, 12, 0.5) -> 16   (33 x 0.5 = 16.5)
     *            calcularDanyo(10, 5, 40, 1.0)  -> 1    (sale -25 -> mínimo 1)
     * OJO:       ¡cuidado con los paréntesis al hacer el (int)!
     * ------------------------------------------------------------------- */
    static int calcularDanyo(int potencia, int atq, int defRival, double multiplicador) {
        // [TE TOCA]
        
        int danyo = (int) ((potencia + atq - defRival) * multiplicador);
        if (danyo < 1){
            danyo = 1;
        }
        return danyo;
    }

    /* ---------------------------------------------------------------------
     * RETO 1.7 · mostrarEficacia                      [EXTRA · CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra un mensaje según el multiplicador:
     *              - mayor que 1.0 -> "¡Es súper eficaz!"
     *              - menor que 1.0 -> "No es muy eficaz..."
     *              - igual a 1.0   -> no muestra nada
     * RECIBE:    el multiplicador.
     * DEVUELVE:  nada (void).
     * ------------------------------------------------------------------- */
    static void mostrarEficacia(double multiplicador) {
        // [TE TOCA]
        if (multiplicador > 1.0){
            System.out.println("¡Es súper eficaz!");
        }
        else if (multiplicador < 1.0){
            System.out.println("No es muy eficaz...");
        }
    }

    // #####################################################################
    // #####################################################################
    //
    //   SEMANA 2 · "EL COMBATE DE VERDAD"
    //   while · do-while · validar datos con hasNextInt()
    //
    // #####################################################################
    // #####################################################################

    /* ---------------------------------------------------------------------
     * RETO 2.1 · estaDebilitada                                 [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Dice si una criatura ya no puede luchar.
     * RECIBE:    sus ps.
     * DEVUELVE:  true si ps es 0 o menos; false si aún puede luchar.
     * EJEMPLOS:  estaDebilitada(0) -> true     estaDebilitada(34) -> false
     * ------------------------------------------------------------------- */
    static boolean estaDebilitada(int ps) {
        return ps <= 0;
    }

    /* ---------------------------------------------------------------------
     * RETO 2.2 · leerEntero                        [DIAGRAMA -> CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Pide un número al jugador HASTA que escriba un número
     *            entero que esté entre min y max (los dos incluidos).
     *            Si escribe "patata" o un número fuera de rango, avisa
     *            y vuelve a pedirlo. ¡El programa ya no petará nunca!
     * RECIBE:    min y max.
     * DEVUELVE:  el número válido.
     * USA:       la variable "lector" (ya existe) y hasNextInt().
     * EJEMPLO:   leerEntero(1, 3) con el jugador escribiendo:
     *              patata  -> "Eso no es un número. Prueba otra vez:"
     *              7       -> "Tiene que estar entre 1 y 3. Prueba otra vez:"
     *              2       -> devuelve 2
     * ------------------------------------------------------------------- */
    static int leerEntero(int min, int max) {
        int numero = 0;
        boolean valido = false;
        while (!valido) {
            if (!lector.hasNextInt()) {
                System.out.println("Eso no es un número. Prueba otra vez:");
            } else {
                numero = lector.nextInt();
                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.println("Tiene que estar entre " + min + " y " + max + ". Prueba otra vez:");
                }
            }
            lector.nextLine();   // limpia la línea, sea lo que sea
        }
        return numero;
    }

    /* ---------------------------------------------------------------------
     * RETO 2.3 · leerSiNo                            [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra la pregunta seguida de "(s/n)" y la repite
     *            HASTA que el jugador conteste s o n (mayúscula o
     *            minúscula, da igual).
     * RECIBE:    el texto de la pregunta.
     * DEVUELVE:  true si contesta s/S; false si contesta n/N.
     * OBLIGATORIO: usar do-while.
     * ------------------------------------------------------------------- */
    static boolean leerSiNo(String pregunta) {
        String respuesta;
        do {
            System.out.println(pregunta + " (s/n)");
            respuesta = lector.nextLine();
        } while (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n"));
        return respuesta.equalsIgnoreCase("s");
    }

    /* ---------------------------------------------------------------------
     * RETO 2.4 · mostrarEstado                                  [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra los PS de las dos criaturas, alineados.
     * RECIBE:    nombre y ps de la primera, nombre y ps de la segunda.
     * DEVUELVE:  nada (void).
     * EJEMPLO:   mostrarEstado("Flamaroc", 111, "Gusarbol", 34) muestra:
     *               Flamaroc     PS: 111
     *               Gusarbol     PS:  34
     * ------------------------------------------------------------------- */
    static void mostrarEstado(String nombre1, int ps1, String nombre2, int ps2) {
        System.out.printf(" %-12s PS: %3d%n", nombre1, ps1);
        System.out.printf(" %-12s PS: %3d%n", nombre2, ps2);
    }

    /* ---------------------------------------------------------------------
     * RETO 2.5 · usarPocion                          [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Cura a la criatura POCION_CURA puntos, pero nunca por
     *            encima de sus PS máximos.
     * RECIBE:    los ps actuales y los psMax de la criatura.
     * DEVUELVE:  los ps después de curarse.
     * EJEMPLOS:  usarPocion(50, 120)  -> 80
     *            usarPocion(110, 120) -> 120   (no 140)
     * ------------------------------------------------------------------- */
    static int usarPocion(int ps, int psMax) {
        int nueva = ps + POCION_CURA;
        if (nueva > psMax) {
            nueva = psMax;
        }
        return nueva;
    }

    // #####################################################################
    // #####################################################################
    //
    //   SEMANA 3 · "AZAR Y ESTILO"
    //   for · Random · métodos de String
    //
    // #####################################################################
    // #####################################################################

    /* ---------------------------------------------------------------------
     * RETO 3.1 · dibujarBarraVida                    [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Dibuja una barra de 20 casillas: '#' para la vida que
     *            queda y '.' para la que falta. Al final, los números.
     *            Casillas llenas = ps * 20 / psMax   (división entera)
     * RECIBE:    ps y psMax.
     * DEVUELVE:  nada (void).
     * EJEMPLO:   dibujarBarraVida(34, 100) muestra:
     *              [######..............] 34/100
     * OBLIGATORIO: usar for.
     * ------------------------------------------------------------------- */
    static void dibujarBarraVida(int ps, int psMax) {
        int llenos = ps * 20 / psMax;   // multiplicar ANTES de dividir
        System.out.print("[");
        for (int i = 0; i < 20; i++) {
            if (i < llenos) {
                System.out.print("#");
            } else {
                System.out.print(".");
            }
        }
        System.out.printf("] %d/%d%n", ps, psMax);
    }

    /* ---------------------------------------------------------------------
     * RETO 3.2 · esCritico                                      [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Tira un "dado de 100 caras" y decide si el golpe es
     *            crítico (hace el doble de daño).
     * RECIBE:    la probabilidad de crítico, en % (por ejemplo 10).
     * DEVUELVE:  true si el número aleatorio (0-99) es menor que la
     *            probabilidad; false si no.
     * USA:       la variable "generador" (ya existe).
     * ------------------------------------------------------------------- */
    static boolean esCritico(int probabilidad) {
        return generador.nextInt(100) < probabilidad;
    }

    /* ---------------------------------------------------------------------
     * RETO 3.3 · variarDanyo                         [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Para que no todos los golpes sean iguales, el daño final
     *            es un % aleatorio entre el 85% y el 100% del daño.
     *              - Si el daño es 0, sigue siendo 0.
     *              - Si no, como mínimo 1.
     * RECIBE:    el daño calculado.
     * DEVUELVE:  el daño variado.
     * EJEMPLO:   variarDanyo(66) -> cualquier número entre 56 y 66.
     * ------------------------------------------------------------------- */
    static int variarDanyo(int danyo) {
        int resultado;
        if (danyo == 0) {
            resultado = 0;
        } else {
            int porcentaje = generador.nextInt(85, 101);   // el 101 no sale: llega hasta el 100
            resultado = danyo * porcentaje / 100;
            if (resultado < 1) {
                resultado = 1;
            }
        }
        return resultado;
    }

    /* ---------------------------------------------------------------------
     * RETO 3.4 · elegirAtaqueRival                              [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  El rival ya no ataca siempre igual: elige al azar.
     * RECIBE:    nada.
     * DEVUELVE:  1 o 2, al azar.
     * ------------------------------------------------------------------- */
    static int elegirAtaqueRival() {
        return generador.nextInt(1, 3);   // solo 1 o 2
    }

    /* ---------------------------------------------------------------------
     * RETO 3.5 · formatearNombre                     [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Pone la primera letra en mayúscula y el resto en
     *            minúsculas. Si el texto está vacío, lo devuelve tal cual.
     * RECIBE:    un nombre tal y como lo ha escrito el jugador.
     * DEVUELVE:  el nombre arreglado.
     * EJEMPLOS:  formatearNombre("fLAmIta") -> "Flamita"
     *            formatearNombre("")        -> ""
     * USA:       length(), substring(), toUpperCase(), toLowerCase().
     * ------------------------------------------------------------------- */
    static String formatearNombre(String nombre) {
        String resultado = nombre;
        if (nombre.length() > 0) {
            resultado = nombre.substring(0, 1).toUpperCase() + nombre.substring(1).toLowerCase();
        }
        return resultado;
    }

    /* ---------------------------------------------------------------------
     * RETO 3.6 · dibujarMarco                         [EXTRA · CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra un texto dentro de un marco de asteriscos que
     *            se adapta a su longitud.
     * EJEMPLO:   dibujarMarco("¡HAS GANADO!") muestra:
     *              ****************
     *              * ¡HAS GANADO! *
     *              ****************
     * ------------------------------------------------------------------- */
    static void dibujarMarco(String texto) {
        for (int i = 0; i < texto.length() + 4; i++) {
            System.out.print("*");
        }
        System.out.println();
        System.out.println("* " + texto + " *");
        for (int i = 0; i < texto.length() + 4; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    // #####################################################################
    // #####################################################################
    //
    //   SEMANA 4 · "LA TORRE"
    //   arrays · recorrer arrays con for · bucles anidados
    //
    // #####################################################################
    // #####################################################################

    /* ---------------------------------------------------------------------
     * RETO 4.1 · mostrarAtaques                                 [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra el menú con TODOS los ataques, numerados desde 1.
     * RECIBE:    un array con los nombres y otro con las potencias
     *            (la posición i de uno va con la posición i del otro).
     * DEVUELVE:  nada (void).
     * EJEMPLO:   1. Brasa          (potencia 20)
     *            2. Embestida      (potencia 15)
     *            3. Llamarada      (potencia 25)
     *            4. Placaje        (potencia 10)
     * ------------------------------------------------------------------- */
    static void mostrarAtaques(String[] nombres, int[] potencias) {
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%d. %-14s (potencia %d)%n", i + 1, nombres[i], potencias[i]);
        }
    }

    /* ---------------------------------------------------------------------
     * RETO 4.2 · indiceMaximo                        [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Busca la POSICIÓN del valor más grande del array.
     *            (Se usa para la opción "Automático": tu ataque más fuerte.)
     * RECIBE:    un array de enteros.
     * DEVUELVE:  la posición (índice) del mayor.
     * EJEMPLO:   indiceMaximo({20, 15, 25, 10}) -> 2
     * ------------------------------------------------------------------- */
    static int indiceMaximo(int[] valores) {
        int indice = 0;   // posición del mayor encontrado hasta ahora
        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > valores[indice]) {
                indice = i;
            }
        }
        return indice;
    }

    /* ---------------------------------------------------------------------
     * RETO 4.3 · sumarArray                                     [CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Suma todos los valores de un array.
     * RECIBE:    un array de enteros.
     * DEVUELVE:  la suma.
     * EJEMPLO:   sumarArray({100, 51, 0}) -> 151
     * ------------------------------------------------------------------- */
    static int sumarArray(int[] valores) {
        int suma = 0;   // va acumulando el total
        for (int i = 0; i < valores.length; i++) {
            suma = suma + valores[i];
        }
        return suma;
    }

    /* ---------------------------------------------------------------------
     * RETO 4.4 · mostrarTablaTipos                   [DIAGRAMA + CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Muestra la tabla de todos los tipos contra todos,
     *            usando calcularMultiplicador (¡reutiliza tu semana 1!).
     * RECIBE:    el array de tipos.
     * DEVUELVE:  nada (void).
     * EJEMPLO:   ATQ\DEF   fuego   agua    planta
     *            fuego     x1,0    x0,5    x2,0
     *            agua      x2,0    x1,0    x0,5
     *            planta    x0,5    x2,0    x1,0
     * OBLIGATORIO: dos for, uno dentro del otro.
     * ------------------------------------------------------------------- */
    static void mostrarTablaTipos(String[] tipos) {
        System.out.printf("%-10s", "ATQ\\DEF");
        for (int j = 0; j < tipos.length; j++) {
            System.out.printf("%-8s", tipos[j]);
        }
        System.out.println();
        for (int i = 0; i < tipos.length; i++) {
            System.out.printf("%-10s", tipos[i]);
            for (int j = 0; j < tipos.length; j++) {
                System.out.printf("x%-7.1f", calcularMultiplicador(tipos[i], tipos[j]));
            }
            System.out.println();
        }
    }

    /* ---------------------------------------------------------------------
     * RETO 4.5 · mostrarResumen                       [EXTRA · CÓDIGO]
     * ---------------------------------------------------------------------
     * QUÉ HACE:  Al acabar la torre, muestra el daño hecho a cada rival
     *            y el total (usa sumarArray).
     * EJEMPLO:   ------ RESUMEN DE LA TORRE ------
     *             Gusarbol      100 de daño
     *             Charcolin      51 de daño
     *             Brasilla        0 de daño
     *             TOTAL         151 de daño
     * ------------------------------------------------------------------- */
    static void mostrarResumen(String[] nombres, int[] danyos) {
        System.out.println("------ RESUMEN DE LA TORRE ------");
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf(" %-12s %4d de daño%n", nombres[i], danyos[i]);
        }
        System.out.printf(" %-12s %4d de daño%n", "TOTAL", sumarArray(danyos));
    }

    // #####################################################################
    // #####################################################################
    //
    //   [NO TOCAR] LAS PARTIDAS
    //   Aquí el profe ha montado cada versión del juego usando TUS
    //   funciones. Léelas: verás desde dónde se llama cada una.
    //
    // #####################################################################
    // #####################################################################

    static void partidaSemana1() {
        mostrarBienvenida();
        System.out.println("Tu criatura:");
        mostrarFicha(MI_NOMBRE, MI_TIPO, MI_PS, MI_ATQ, MI_DEF);

        if (esCriaturaLegal(MI_PS, MI_ATQ, MI_DEF) && sonAtaquesLegales(MI_POTENCIA1, MI_POTENCIA2)) {
            System.out.println("\n¡Un " + RIVAL_NOMBRE + " salvaje aparece!");
            mostrarFicha(RIVAL_NOMBRE, RIVAL_TIPO, RIVAL_PS, RIVAL_ATQ, RIVAL_DEF);

            System.out.println("\n¿Qué ataque usas?");
            System.out.println("1. " + MI_ATAQUE1 + " (potencia " + MI_POTENCIA1 + ")");
            System.out.println("2. " + MI_ATAQUE2 + " (potencia " + MI_POTENCIA2 + ")");
            int opcion = lector.nextInt();

            int potencia = obtenerPotencia(opcion, MI_POTENCIA1, MI_POTENCIA2);
            double multiplicador = calcularMultiplicador(MI_TIPO, RIVAL_TIPO);
            int danyo;
            if (potencia == 0) {
                danyo = 0;   // opción que no existe: se tropieza y no hace daño
                System.out.println(MI_NOMBRE + " se ha tropezado... ¡No hace nada!");
            } else {
                danyo = calcularDanyo(potencia, MI_ATQ, RIVAL_DEF, multiplicador);
                System.out.println(MI_NOMBRE + " ataca!");
                mostrarEficacia(multiplicador);
            }
            int psRival = aplicarDanyo(RIVAL_PS, danyo);
            System.out.printf("%s recibe %d de daño. Le quedan %d PS.%n", RIVAL_NOMBRE, danyo, psRival);

            if (psRival == 0) {
                System.out.println("¡" + RIVAL_NOMBRE + " se ha debilitado! ¡HAS GANADO!");
            } else {
                System.out.println("\n" + RIVAL_NOMBRE + " sigue en pie...");
                System.out.println("¿Cómo hacemos que el combate continúe? -> ¡SEMANA 2!");
            }
        } else if (!esCriaturaLegal(MI_PS, MI_ATQ, MI_DEF)) {
            System.out.println("\n¡CRIATURA ILEGAL! Tu ficha no cumple las normas. Revísala.");
        } else {
            System.out.println("\n¡ATAQUE ILEGAL! La potencia de cada ataque tiene que estar entre 10 y 25. Revisa tu ficha.");
        }
    }

    static void partidaSemana2() {
        mostrarBienvenida();
        mostrarFicha(MI_NOMBRE, MI_TIPO, MI_PS, MI_ATQ, MI_DEF);
        if (!esCriaturaLegal(MI_PS, MI_ATQ, MI_DEF)) {
            System.out.println("\n¡CRIATURA ILEGAL! Tu ficha no cumple las normas. Revísala.");
            return; // "return" en una función void: salir de la función ya
        }
        if (!sonAtaquesLegales(MI_POTENCIA1, MI_POTENCIA2)) {
            System.out.println("\n¡ATAQUE ILEGAL! La potencia de cada ataque tiene que estar entre 10 y 25. Revisa tu ficha.");
            return;
        }

        do {
            int psMia = MI_PS;
            int psRival = RIVAL_PS;
            int pociones = 2;
            int turno = 1;
            System.out.println("\n¡Un " + RIVAL_NOMBRE + " salvaje aparece!");

            while (!estaDebilitada(psMia) && !estaDebilitada(psRival) && turno <= MAX_TURNOS) {
                System.out.printf("%n----- TURNO %d -----%n", turno);
                mostrarEstado(MI_NOMBRE, psMia, RIVAL_NOMBRE, psRival);
                System.out.println("¿Qué haces?");
                System.out.println("1. " + MI_ATAQUE1 + " (potencia " + MI_POTENCIA1 + ")");
                System.out.println("2. " + MI_ATAQUE2 + " (potencia " + MI_POTENCIA2 + ")");
                System.out.println("3. Poción (te quedan " + pociones + ")");
                int opcion = leerEntero(1, 3);

                if (opcion == 3) {
                    if (pociones > 0) {
                        psMia = usarPocion(psMia, MI_PS);
                        pociones--;
                        System.out.printf("%s se cura. Ahora tiene %d PS.%n", MI_NOMBRE, psMia);
                    } else {
                        System.out.println("¡No te quedan pociones! Pierdes el turno.");
                    }
                } else {
                    int potencia = obtenerPotencia(opcion, MI_POTENCIA1, MI_POTENCIA2);
                    double multiplicador = calcularMultiplicador(MI_TIPO, RIVAL_TIPO);
                    int danyo = calcularDanyo(potencia, MI_ATQ, RIVAL_DEF, multiplicador);
                    System.out.println(MI_NOMBRE + " ataca!");
                    mostrarEficacia(multiplicador);
                    psRival = aplicarDanyo(psRival, danyo);
                    System.out.printf("%s recibe %d de daño.%n", RIVAL_NOMBRE, danyo);
                }

                if (!estaDebilitada(psRival)) {
                    double multRival = calcularMultiplicador(RIVAL_TIPO, MI_TIPO);
                    int danyoRival = calcularDanyo(RIVAL_POTENCIA1, RIVAL_ATQ, MI_DEF, multRival);
                    psMia = aplicarDanyo(psMia, danyoRival);
                    System.out.printf("%s usa %s. %s recibe %d de daño.%n",
                            RIVAL_NOMBRE, RIVAL_ATAQUE1, MI_NOMBRE, danyoRival);
                }
                turno++;
            }

            if (estaDebilitada(psRival)) {
                System.out.println("\n¡" + RIVAL_NOMBRE + " se ha debilitado! ¡HAS GANADO!");
            } else if (estaDebilitada(psMia)) {
                System.out.println("\n" + MI_NOMBRE + " se ha debilitado... Has perdido.");
            } else {
                System.out.println("\n¡COMBATE DEMASIADO LARGO! Tras " + MAX_TURNOS + " turnos se acaba en EMPATE.");
                System.out.println("(Si no te dejaba elegir nada, revisa tus funciones estaDebilitada y leerEntero.)");
            }
        } while (leerSiNo("¿Quieres jugar otra vez?"));

        System.out.println("¡Hasta la próxima, entrenador/a!");
    }

    static void partidaSemana3() {
        mostrarBienvenida();
        System.out.print("¿Qué apodo le pones a tu criatura? ");
        String apodo = formatearNombre(lector.nextLine());
        if (apodo.length() == 0) {
            apodo = MI_NOMBRE;
        }
        mostrarFicha(apodo, MI_TIPO, MI_PS, MI_ATQ, MI_DEF);
        if (!esCriaturaLegal(MI_PS, MI_ATQ, MI_DEF)) {
            System.out.println("\n¡CRIATURA ILEGAL! Tu ficha no cumple las normas. Revísala.");
            return;
        }
        if (!sonAtaquesLegales(MI_POTENCIA1, MI_POTENCIA2)) {
            System.out.println("\n¡ATAQUE ILEGAL! La potencia de cada ataque tiene que estar entre 10 y 25. Revisa tu ficha.");
            return;
        }

        do {
            int psMia = MI_PS;
            int psRival = RIVAL_PS;
            int pociones = 2;
            int turno = 1;
            System.out.println("\n¡Un " + RIVAL_NOMBRE + " salvaje aparece!");

            while (!estaDebilitada(psMia) && !estaDebilitada(psRival) && turno <= MAX_TURNOS) {
                System.out.printf("%n----- TURNO %d -----%n", turno);
                System.out.printf("%-12s", apodo);
                dibujarBarraVida(psMia, MI_PS);
                System.out.printf("%-12s", RIVAL_NOMBRE);
                dibujarBarraVida(psRival, RIVAL_PS);
                System.out.println("¿Qué haces?");
                System.out.println("1. " + MI_ATAQUE1 + " (potencia " + MI_POTENCIA1 + ")");
                System.out.println("2. " + MI_ATAQUE2 + " (potencia " + MI_POTENCIA2 + ")");
                System.out.println("3. Poción (te quedan " + pociones + ")");
                int opcion = leerEntero(1, 3);

                if (opcion == 3) {
                    if (pociones > 0) {
                        psMia = usarPocion(psMia, MI_PS);
                        pociones--;
                        System.out.printf("%s se cura. Ahora tiene %d PS.%n", apodo, psMia);
                    } else {
                        System.out.println("¡No te quedan pociones! Pierdes el turno.");
                    }
                } else {
                    int potencia = obtenerPotencia(opcion, MI_POTENCIA1, MI_POTENCIA2);
                    double multiplicador = calcularMultiplicador(MI_TIPO, RIVAL_TIPO);
                    int danyo = variarDanyo(calcularDanyo(potencia, MI_ATQ, RIVAL_DEF, multiplicador));
                    System.out.println(apodo + " ataca!");
                    if (danyo > 0 && esCritico(10)) {
                        danyo = danyo * 2;
                        System.out.println("¡GOLPE CRÍTICO!");
                    }
                    mostrarEficacia(multiplicador);
                    psRival = aplicarDanyo(psRival, danyo);
                    System.out.printf("%s recibe %d de daño.%n", RIVAL_NOMBRE, danyo);
                }

                if (!estaDebilitada(psRival)) {
                    int ataqueRival = elegirAtaqueRival();
                    String nombreAtaqueRival;
                    if (ataqueRival == 1) {
                        nombreAtaqueRival = RIVAL_ATAQUE1;
                    } else {
                        nombreAtaqueRival = RIVAL_ATAQUE2;
                    }
                    int potenciaRival = obtenerPotencia(ataqueRival, RIVAL_POTENCIA1, RIVAL_POTENCIA2);
                    double multRival = calcularMultiplicador(RIVAL_TIPO, MI_TIPO);
                    int danyoRival = variarDanyo(calcularDanyo(potenciaRival, RIVAL_ATQ, MI_DEF, multRival));
                    psMia = aplicarDanyo(psMia, danyoRival);
                    System.out.printf("%s usa %s. %s recibe %d de daño.%n",
                            RIVAL_NOMBRE, nombreAtaqueRival, apodo, danyoRival);
                }
                turno++;
            }

            if (estaDebilitada(psRival)) {
                dibujarMarco("¡" + RIVAL_NOMBRE + " se ha debilitado! ¡HAS GANADO!");
            } else if (estaDebilitada(psMia)) {
                dibujarMarco(apodo + " se ha debilitado... Has perdido.");
            } else {
                System.out.println("\n¡COMBATE DEMASIADO LARGO! Tras " + MAX_TURNOS + " turnos se acaba en EMPATE.");
                System.out.println("(Si no te dejaba elegir nada, revisa tus funciones estaDebilitada y leerEntero.)");
            }
        } while (leerSiNo("¿Quieres jugar otra vez?"));

        System.out.println("¡Hasta la próxima, entrenador/a!");
    }

    static void partidaSemana4() {
        mostrarBienvenida();
        System.out.print("¿Qué apodo le pones a tu criatura? ");
        String apodo = formatearNombre(lector.nextLine());
        if (apodo.length() == 0) {
            apodo = MI_NOMBRE;
        }
        mostrarFicha(apodo, MI_TIPO, MI_PS, MI_ATQ, MI_DEF);
        if (!esCriaturaLegal(MI_PS, MI_ATQ, MI_DEF)) {
            System.out.println("\n¡CRIATURA ILEGAL! Tu ficha no cumple las normas. Revísala.");
            return;
        }
        if (!sonAtaquesLegales(MI_POTENCIA1, MI_POTENCIA2)) {
            System.out.println("\n¡ATAQUE ILEGAL! La potencia de cada ataque tiene que estar entre 10 y 25. Revisa tu ficha.");
            return;
        }

        System.out.println("\nTABLA DE TIPOS (multiplicador de daño)");
        mostrarTablaTipos(TIPOS);

        int psMia = MI_PS;
        int pociones = 3;
        int[] danyoPorRival = new int[TORRE_NOMBRES.length];
        int vencidos = 0;
        int piso = 0;
        int opcionAuto = MIS_ATAQUES.length + 1;
        int opcionPocion = MIS_ATAQUES.length + 2;

        while (piso < TORRE_NOMBRES.length && !estaDebilitada(psMia)) {
            System.out.println();
            dibujarMarco("PISO " + (piso + 1) + " DE LA TORRE: " + TORRE_NOMBRES[piso]);
            mostrarFicha(TORRE_NOMBRES[piso], TORRE_TIPOS[piso], TORRE_PS[piso], TORRE_ATQ[piso], TORRE_DEF[piso]);
            int psRival = TORRE_PS[piso];
            int turno = 1;

            while (!estaDebilitada(psMia) && !estaDebilitada(psRival) && turno <= MAX_TURNOS) {
                System.out.println();
                System.out.printf("%-12s", apodo);
                dibujarBarraVida(psMia, MI_PS);
                System.out.printf("%-12s", TORRE_NOMBRES[piso]);
                dibujarBarraVida(psRival, TORRE_PS[piso]);
                System.out.println("¿Qué haces?");
                mostrarAtaques(MIS_ATAQUES, MIS_POTENCIAS);
                System.out.println(opcionAuto + ". Automático (tu ataque más fuerte)");
                System.out.println(opcionPocion + ". Poción (te quedan " + pociones + ")");
                int opcion = leerEntero(1, opcionPocion);

                if (opcion == opcionPocion) {
                    if (pociones > 0) {
                        psMia = usarPocion(psMia, MI_PS);
                        pociones--;
                        System.out.printf("%s se cura. Ahora tiene %d PS.%n", apodo, psMia);
                    } else {
                        System.out.println("¡No te quedan pociones! Pierdes el turno.");
                    }
                } else {
                    int indice;
                    if (opcion == opcionAuto) {
                        indice = indiceMaximo(MIS_POTENCIAS);
                    } else {
                        indice = opcion - 1;
                    }
                    double multiplicador = calcularMultiplicador(MI_TIPO, TORRE_TIPOS[piso]);
                    int danyo = variarDanyo(calcularDanyo(MIS_POTENCIAS[indice], MI_ATQ,
                            TORRE_DEF[piso], multiplicador));
                    System.out.println(apodo + " usa " + MIS_ATAQUES[indice] + "!");
                    if (danyo > 0 && esCritico(10)) {
                        danyo = danyo * 2;
                        System.out.println("¡GOLPE CRÍTICO!");
                    }
                    mostrarEficacia(multiplicador);
                    int psAntes = psRival;
                    psRival = aplicarDanyo(psRival, danyo);
                    danyoPorRival[piso] = danyoPorRival[piso] + (psAntes - psRival);
                    System.out.printf("%s recibe %d de daño.%n", TORRE_NOMBRES[piso], danyo);
                }

                if (!estaDebilitada(psRival)) {
                    double multRival = calcularMultiplicador(TORRE_TIPOS[piso], MI_TIPO);
                    int danyoRival = variarDanyo(calcularDanyo(TORRE_POTENCIAS[piso], TORRE_ATQ[piso],
                            MI_DEF, multRival));
                    psMia = aplicarDanyo(psMia, danyoRival);
                    System.out.printf("%s ataca. %s recibe %d de daño.%n",
                            TORRE_NOMBRES[piso], apodo, danyoRival);
                }
                turno++;
            }

            if (!estaDebilitada(psMia) && !estaDebilitada(psRival)) {
                System.out.println("\n¡COMBATE DEMASIADO LARGO! Tras " + MAX_TURNOS + " turnos se acaba en EMPATE.");
                System.out.println("(Si no te dejaba elegir nada, revisa tus funciones estaDebilitada y leerEntero.)");
                return;
            }

            if (estaDebilitada(psRival)) {
                System.out.println("¡" + TORRE_NOMBRES[piso] + " se ha debilitado!");
                vencidos++;
                psMia = usarPocion(psMia, MI_PS);
                System.out.printf("Descansas antes de subir: %s tiene %d PS.%n", apodo, psMia);
            }
            piso++;
        }

        System.out.println();
        mostrarResumen(TORRE_NOMBRES, danyoPorRival);
        if (vencidos == TORRE_NOMBRES.length) {
            dibujarMarco("¡HAS CONQUISTADO LA TORRE!");
        } else {
            dibujarMarco("Has caído en el piso " + piso + ". ¡Inténtalo otra vez!");
        }
    }
}
