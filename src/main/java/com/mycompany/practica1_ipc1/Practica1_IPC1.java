/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practica1_ipc1;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author noego
 */
public class Practica1_IPC1 {
    
    public static Scanner scanner = new Scanner(System.in);
    
    public static int vecesIniciadoBatalla;
    public static int vecesIniciadoWordle;
    public static int vecesIniciadoBasketball;
    public static int punteoMaxBatalla;
    public static int vecesDerrotasWordle;
    public static int vecesAciertoWordle;
    public static int victoriasBatalla;
    
    //====== PROGRAMA PRINCIPAL ======
    public static void main(String[] args) {
        
        int seleccion;
        int respuesta;
        int salidaMenu;
        
        System.out.println("");
        System.out.println("== BIENVENIDO AL LA GALERIA DE JUEGOS PARA CONSOLA :)==");
        System.out.println("-------------------- (Coden Bugs) --------------------");
        
        do {
            
            System.out.println("");
            System.out.println("======================================================");
            System.out.println("=================== MENU PRINCIPAL ==================="); 
            System.out.println("======================================================");
            System.out.println("");
            System.out.println("Puedes Seleccionar un Juego a Ejecutar...");
            System.out.println("Tambien puedes ver las estadisticas de cada juego...");
            System.out.println("#1 Juego de Batalla");
            System.out.println("#2 Juego Wordle");
            System.out.println("#3 Juego de Basketball");
            System.out.println("#4 Ver estadisticas de Juegos");
            System.out.println("#5 Salir.");
            System.out.println("------------------------------------------------------");
            System.out.println("Ingrese el numero de seleccion");
            System.out.println("------------------------------------------------------");
            
            //sirve para que el usuario pueda ingresar a cualquier juego inmediatamente mediante un parámetro.
            //primero se detecta si el usuario envía un parámetro
            if (args.length > 0 && args.length < 5) {
                //se convierte el parámetro enviado en un entero y se guarda
                seleccion = Integer.parseInt(args[0]);
                //luego se borra el parámetro para que no se repita
                args = new String[0];
            
            } else { //si no hay parámetro, ingreserá normalmente al programa 
                
                seleccion = Integer.valueOf(scanner.nextLine());
            } 
            
            
            
            if (seleccion == 1) {
                respuesta = juegoBatalla();
                
                if  (respuesta == 3) {
                    seleccion = 5;
                }
                    
            } else if (seleccion == 2) {
                respuesta = juegoWordle();
                
                if (respuesta == 3) {
                    seleccion = 5;
                }
            } else if (seleccion == 3) {
                respuesta = juegoBasketball();
                
                if (respuesta == 3) {
                    seleccion = 5;
                }
            } else if (seleccion == 4) {
                
                salidaMenu = 0;
                
                while (salidaMenu == 0) {
                    
                
                    System.out.println("");
                    System.out.println("================= ESTADISTICAS ================ ");
                    System.out.println("-----------------------------------------------");
                    System.out.println("CANTIDAD DE VECES QUE SE HA INICIADO CADA JUEGO");
                    System.out.println("1. Juego Batalla: " + vecesIniciadoBatalla);
                    System.out.println("2. Juego Wordle: " + vecesIniciadoWordle);
                    System.out.println("3. Juego Basketball: " + vecesIniciadoBasketball);
                    System.out.println("------------------------------------------------");
                    System.out.println("CANTIDAD DE VECES QUE SE HA PERDIDO EN WORDLE:");
                    System.out.println(vecesDerrotasWordle);
                    System.out.println("------------------------------------------------");
                    System.out.println("ACIERTOS DE PALABRA EN WORDLE");
                    System.out.println(vecesAciertoWordle);
                    System.out.println("------------------------------------------------");
                    System.out.println("CANTIDAD DE VICTORIAS EN BATALLA");
                    System.out.println(victoriasBatalla);
                    System.out.println("------------------------------------------------");
                    System.out.println("PUNTEO MAS ALTO ALCANZADO EN BATALLA");
                    System.out.println(punteoMaxBatalla);
                    System.out.println("------------------------------------------------");
                    System.out.println("Ingresa 1 para volver al menu principal...");
                    
                    salidaMenu = Integer.valueOf(scanner.nextLine());
                }
            }
            
        } while (seleccion !=5);  
        
        System.out.println("==========================");
        System.out.println("Fin del Programa :) ");
        System.out.println("--------------------------");
        System.out.println("HASTA LA PROXIMA!!");
        
    }
    
    
    
    
    //========== JUEGO BATALLA ==============
    public static int juegoBatalla() {
        
        Scanner scanner = new Scanner(System.in);
        
        int danioAlJugador;
        int danioAlCPU;
        int conteoCorrecto;
        int conteoIncorrecto;
        int puntosDeVidaUsuario;
        int puntosDeVidaCPU;
        int nivelJugador;
        int nivelCPU;
        char letraIngresada;
        char letraSecreta;
        int respuesta = 0;
        int punteoAciertos = 0;
        
        conteoCorrecto = 0;
        conteoIncorrecto = 0;
        puntosDeVidaUsuario = 200;
        puntosDeVidaCPU = 200;
        nivelJugador = 0;
        nivelCPU = 0;
        
        vecesIniciadoBatalla++;
        
        System.out.println("================================= BIENVENIDO AL JUEGO DE BATALLA ================================");
        System.out.println("=================================================================================================");
        System.out.println("Este Juego se basa en adivinar la letra que la computadora este pensando");
        System.out.println("Si adivinas 3 letras, subiras de nivel y aumentaras tus puntos de vida.");
        System.out.println("Si fallas 4 veces, la computadora subira de nivel y de igual forma, aumentara sus puntos de vida.");
        System.out.println("Por cada fallo que tengas, sufriras un danio entre 15 y 30 pts.");
        System.out.println("Y por cada hacierto que tengas, le causaras un danio a la computadora entre 15 y 30 puntos.");
        System.out.println("Perdera el que se quede sin puntos de vida");
        System.out.println("Buena Suerte Jugando!!");
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.println("Puntos de vida Inicial del Jugador: " + puntosDeVidaUsuario);
        System.out.println("Puntos de vida Inicial del CPU: " + puntosDeVidaCPU);
        
        //activando funcion de generación de letra
        letraSecreta = letraGenerada();
        //System.out.println("letra: " + letraSecreta);
        
        do {
             //System.out.println("letra: " + letraSecreta);   //se puede activar esto si se necesita ver la letra generada.
            while((puntosDeVidaCPU > 0 && puntosDeVidaUsuario > 0)) {
                //Iniciando el Juego
                do {
                    System.out.println("====================================================================================");
                    System.out.println("ADIVINA LA LETRA QUE ESTOY PENSANDO...");
                    
                    do{
                        System.out.println("Ingrese una letra del abecedario: ");
                        //esto hace que si el usuario ingresa una letra minúscula, lo convierta a mayúscula.s
                        letraIngresada =  Character.toUpperCase(scanner.nextLine().charAt(0));
                        
                        //Analizando la veracidad de la letra
                        if(letraIngresada == letraSecreta) {
                            
                            System.out.println("CORRECTO, HACERTAZTE!");
                            danioAlCPU = generarDanio(); //Generando daño a la compu al acertar la letra.
                            punteoAciertos = punteoAciertos + 1;
                            punteoMaxBatalla++;
                            
                            System.out.println("Has hecho un danio de " + danioAlCPU);
                            puntosDeVidaCPU = danioHecho(puntosDeVidaCPU, danioAlCPU);
                            
                            //Esto hace que la vida del CPU no sea negativo
                            if(puntosDeVidaCPU < 0) {
                                puntosDeVidaCPU = 0; 
                            }
                            
                            System.out.println("Vida restante del CPU: " + puntosDeVidaCPU);
                            conteoCorrecto = conteoCorrecto + 1; //sirve para llevar el conteo de las veces hacertadas
                            
                            while(letraIngresada == letraSecreta) {
                                letraSecreta = letraGenerada();
                                //System.out.println("letra: " + letraSecreta);    //se puede activar esto si se necesita ver la letra generada.
                                //Esto hace que se genere una nueva letra aleatoria por cada acierto.
                                
                                if(conteoCorrecto < 3 && puntosDeVidaCPU > 0) {
                                    
                                    System.out.println("---------------------------------------");
                                    System.out.println("FANTASTICO, LO ESTAS HACIENDO MUY BIEN");
                                    System.out.println("Nueva letra generada");
                                    System.out.println("========================================");
                                }
                            }
                        }
                        else {
                            System.out.println("FALLASTE :( ");
                            danioAlJugador = generarDanio();
                            System.out.println("Has recibido un danio de " + danioAlJugador + " puntos");
                            
                            //generando daño a la vida del Jugador.
                            puntosDeVidaUsuario = danioHecho(puntosDeVidaUsuario, danioAlJugador);
                            
                            if (puntosDeVidaUsuario < 0) {
                                puntosDeVidaUsuario = 0;
                            }
                            
                            System.out.println("Vida restante del JUGADOR: " + puntosDeVidaUsuario);
                            //se lleva el control de los intentos incorrectos.
                            conteoIncorrecto = conteoIncorrecto + 1;
                            
                            if(conteoIncorrecto < 4 && puntosDeVidaUsuario > 0) {
                                
                                System.out.println("Intentalo de nuevo...");
                                System.out.println("--------------------------");
                            } 
                        }
                    }
                    while(conteoCorrecto != 3 && conteoIncorrecto != 4 && puntosDeVidaCPU > 0 && puntosDeVidaUsuario > 0);
                    
                    //Haciendo que el jugador suba de nivel cada 3 aciertos.
                    if(conteoCorrecto == 3 && puntosDeVidaCPU > 0) {
                        
                        nivelJugador = nivelJugador + 1;
                        //Reesctableciendo los puntos de vida iniciales del jugador.
                        puntosDeVidaUsuario = 200;
                        //Aumentando la vida del jugador dependiendo del nivel en el que este.
                        puntosDeVidaUsuario = puntosDeVidaUsuario + (nivelJugador * 20);
                        
                        System.out.println("--------------------------------------------------");
                        System.out.println("FELICIDADES, Has conseguido adivinar 3 letras");
                        System.out.println("SUBES DE NIVEL!!!");
                        System.out.println("Nuevos puntos de vida del Jugador: " + puntosDeVidaUsuario);
                        
                        System.out.println("Levas " + punteoAciertos + " puntos");
                        
                        //se reinicia la cuenta de los intentos correctos.
                        conteoCorrecto = 0;    
                    }
                    
                    //Haciendo que el CPU suba de nivel cuando el jugador falle 4 veces.
                    if(conteoIncorrecto == 4 && puntosDeVidaUsuario > 0) {
                        
                        nivelCPU = nivelCPU + 1;
                        //Se reinicia los puntos de vida inicial del CPU
                        puntosDeVidaCPU = 200;
                        //Aumentando la vida del CPU dependiendo del nivel en el que este.
                        puntosDeVidaCPU = puntosDeVidaCPU + (nivelCPU * 20);
                        
                        System.out.println("----------------------------------------------------------");
                        System.out.println("Has fallado 4 veces :( ");
                        System.out.println("Ahora el CPU sube de nivel y aumenta sus puntos de vida");
                        System.out.println("Nuevos puntos de vida del CPU: " + puntosDeVidaCPU);
                        
                        //se reinicia la cuenta de los intentos incorrectos.
                        conteoIncorrecto = 0;
                        
                    }
                }
                while(puntosDeVidaCPU != 0 && puntosDeVidaUsuario != 0);
                
                //se le da la victoria al jugador cuando la vida del CPU llegue a 0
                if(puntosDeVidaCPU == 0) {
                    
                    System.out.println("---------------------------------------------------------------");
                    System.out.println("GANASTE LA BATALLA");
                    System.out.println("Puntos obtenidos: " + punteoAciertos);
                    System.out.println("---------------------------------------------------------------");
                    victoriasBatalla++;
                    
                }
                
                //si la vida del jugador llega a 0, automaticamente perdera en el juego.
                if(puntosDeVidaUsuario == 0) {
                    
                    System.out.println("---------------------------------------------------------------");
                    System.out.println("HAS PERDIDO LA BATALLA :( ");
                    System.out.println("Te has quedado sin puntos de vida...");
                    System.out.println("Puntos obtenidos: " + punteoAciertos);
                    System.out.println("---------------------------------------------------------------");
                }
                
                System.out.println("GAME OVER");
                //Se le pregunta al usuario si quiere volver a jugar, si quiere regresar al menú o desea terminar el programa....
                System.out.println("-------------------------------------------------------------------");
                System.out.println("ELIGE UNA OPCION PARA CONTINUAR");
                System.out.println("-------------------------------------------------------------------");
                System.out.println("#1 Jugar de nuevo!!");
                System.out.println("#2 Volver al menu principal...");
                System.out.println("#3 Salir del programa.");
                System.out.println("Ingresa el numero de opcion... ");
                respuesta = Integer.valueOf(scanner.nextLine());
                
                //si el usuario decide volver a jugar, se reiniciaran los puntos de vida iniciales del jugador y del CPU.
                if (respuesta == 1) {
                    
                    puntosDeVidaCPU = 200;
                    puntosDeVidaUsuario = 200;
                    
                    System.out.println("PUNTOS DE VIDA REESTABLECIDOS!!");
                    System.out.println("Puntos de vida Inicial del Jugador: " + puntosDeVidaUsuario);
                    System.out.println("Puntos de vida Inicial del CPU: " + puntosDeVidaCPU);
                    conteoIncorrecto = 0;
                    conteoCorrecto = 0;
                    nivelJugador = 0;
                    nivelCPU = 0;
                    punteoAciertos = 0;
                    //volver al Juego.
                }
            }
        }
        while(respuesta == 1);
        
        return respuesta;
        
    }
    
    //-------- Funcion para BATALLA -----------
    public static char letraGenerada () {
        //En este subprograma se utiliza el metodo Random
       char letra;
        
        Random random = new Random();
        
        letra = (char)(random.nextInt(26) + 'A');
        
        
        return letra;
        
    }
    
    //-------- Funcion para BATALLA -----------
    public static int generarDanio() {
        //En este subprograma se utiliza el metodo Math.random
        int danio;
        
        danio = (int)(Math.random()*16) + 15;
        
        return danio;
    }
    
    //-------- Funcion para BATALLA -----------
    public static int danioHecho(int seleccion1, int seleccion2) {
        
        int resultado;
        
        resultado = seleccion1 - seleccion2;
        
        return resultado;
    }
    
    //================================================================================
    
    //========== JUEGO WORDLE ==============
    public static int juegoWordle() {
        
        Scanner scanner = new Scanner(System.in);

        boolean existeLaLetra;

        char letraIntento;
        char letraOculta;

        char buscarLetra;
        String resultado;
        String palabraOculta;
        String palabraIntento;
        int respuesta;
        boolean caracterOc = false;
        boolean caracterIn = false;
        

        int intento;

        String VERDE = "\033[32m";
        String AMARILLO = "\033[33m";
        String ROJO = "\033[31m";
        String RESET = "\033[0m";

        String Intentos[] = new String[6];
        String Colores[] = new String[6];

        intento = 0;

        resultado = "";
        
        vecesIniciadoWordle++;

        //se inicia el arreglo vacío para guardar los intentos
        for (int i = 0; i <= 5; i++) {
            Intentos[i] = "";
        }
        
        System.out.println("=============== BIENVENIDO AL JUEGO WORDLE ==============");
        System.out.println("---------------------------------------------------------");
        System.out.println("Este juego consiste en adivinar una palabra de 5 letras en unicamente 6 intentos.");
        System.out.println("Puedes pedirle ayuda a un amigo, familiar o compañero para que pueda ingresar una palabra oculta de 5 letras.");
        System.out.println("Lugo deberas utilizar tus habilidades psicologicas para poder adivinar la palabra oculta.");
        System.out.println("Si en tu intento, la palabra no es la correcta, el juego te mostrará cuales son las letras que si estan en la palabra oculta");
        System.out.println("y que estan en el lugar correcto, como tambien te mostrara las letras que no estan en la palabra oculta");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Si la letra esta en la palabra oculta y en el lugar correcto, la letra sera de color: VERDE");
        System.out.println("Si la letra esta en la palabra oculta pero no en el lugar correcto, la letra sera de color: AMARILLO");
        System.out.println("Si la letra no forma parte de la palbra oculta, sera de color: ROJO");
        System.out.println("Si luego de 6 intentos no logras adivinar la palabra, perderas el juego :( ");
        System.out.println("--------------------------------------------------------------------------------------------------------");
        System.out.println("BUENA SUERTE JUGANDO!! ;) ");
        
        
        do {

            do {
                System.out.println("Ingresa la palabra oculta: (por un amigo/ familiar/ companiero)");
                palabraOculta = scanner.nextLine();

                //se verifica que la palabra tenga exactamente 5 letras
                if (palabraOculta.length() != 5) {
                    
                    System.out.println("INVALIDO");
                    System.out.println("La Palabra deber tener 5 letras exactas.");
                
                } else {
                    //se verifica que el caracter sea una letra real.
                    for (int i = 0; i < palabraOculta.length(); i++) {
                        
                        char letra = palabraOculta.charAt(i);
                        
                        if ((letra >= 'A' && letra <= 'Z') || (letra >= 'a' && letra <= 'z')) {
                            caracterOc = true;
                        } else {
                            caracterOc = false; 
                        }        
                    } 
                    
                    if (caracterOc == false) {
                        System.out.println("CARACTERES INVALIDOS");
                        System.out.println("Intentelo de nuevo...");
                    }
                }
                   
             } while (palabraOculta.length() != 5 || caracterOc == false);
              //este bucle sirve para que la palabra oculta sea exactamente de 5 letras y con caracteres validos

            //se avanza que la palabra oculta tenga exactamente 5 letras
            System.out.println("Palabra Guardada");
            System.out.println("===================================================");

            do {
                
                do {
                    System.out.println("ADIVINA LA PALBRA...");
                    System.out.println("Intento numero: " + (intento + 1));
                    palabraIntento = scanner.nextLine();

                    //se verifica que la palabra tenga exactamente 5 letras y que sea un caracter válido.
                    if (palabraIntento.length() != 5) {
                        
                        System.out.println("INVALIDO");
                        System.out.println("La Palabra deber tener 5 letras exactas.");
                        
                    } else {
                        
                        for (int i = 0; i < palabraIntento.length(); i++) {
                            
                            char letra = palabraIntento.charAt(i);
                            
                            if ((letra >= 'A' && letra <= 'Z') || (letra >= 'a' && letra <= 'z')) {
                                caracterIn = true;
                            } else {
                                caracterIn = false;
                                
                            }        
                        } 
                        
                        if (caracterIn == false) {
                            System.out.println("CARACTERES INVALIDOS");
                            System.out.println("Intentalo de nuevo...");
                        }
                    }
                      
                    
                } while (palabraOculta.length() != 5 || caracterIn == false);
                   

                //sirve para crear un string vacío
                //aquí se irá construyendo la palabra con colores
                resultado = "";

                //se recorre letra por letra de la palabra Intento...
                for (int j = 0; j <= 4; j++) {
                    /* Aqui se obtiene la letra en la posición (j) de ambas palabras
                    tanto la palabra oculta, como la que ingreso el usuario
                    se va detectando si la letra de la palabra intento esta en la misma posicion 
                    que la letra de la palbra oculta */
                    letraIntento = palabraIntento.charAt(j);
                    letraOculta = palabraOculta.charAt(j);

                    //Si las posiciones de las letras coinciden, se pintaran de verde
                    if (letraIntento == letraOculta) {
                        resultado = resultado + VERDE + letraIntento + RESET;

                    } else {
                        //esto sirve para limpiar la variable y asume aque "aún" no existe.
                        existeLaLetra = false;

                        //aqui se comienza a buscar la letra que se asumió antes que "aún" no existia.
                        //se busca letra por letra en la palabra oculta.
                        for (int f = 0; f <= 4; f++) {
                            buscarLetra = palabraOculta.charAt(f);

                            //si la encuentra, el programa detectará que si existe
                            //si no la encuentra, asumirá que no existe
                            if (letraIntento == buscarLetra) {
                                existeLaLetra = true;
                            }
                        }

                        //si la letra está en la palabra oculta, pero no el posicion correcta, la pintará de amarillo. 
                        if (existeLaLetra) {
                            resultado = resultado + AMARILLO + letraIntento + RESET;
                        } else { //si no existe, la pintará de rojo.
                            resultado = resultado + ROJO + letraIntento + RESET;
                        }
                    }

                }

                //Se guarda la palabra que ingreso el jugador en el arreglo
                Intentos[intento] = palabraIntento;
                //se guarda la palabra con los colores de las letras que ya fueron verificadas.
                Colores[intento] = resultado;

                //se llama al subprograma que irá mostrando las palabras con las letras pintadas.
                verLetra(Intentos, Colores);

                //si la palabra intento, coincide con la oculta, se ganará automaticamente.
                if (palabraIntento.equals(palabraOculta)) {
                    System.out.println("Correcto, La Adivinaste!!");
                    vecesAciertoWordle++;

                } else {

                    //si no coincide y tiene intentos, pedirá que se vuelva intentar
                    if (intento < 5) {
                        System.out.println("UFFF, FALLASTE :( ");
                        System.out.println("Vuelve a Intentarlo...");
                        System.out.println("========================");

                    } else if (intento == 5) { //si se queda sin intentos, se mostrará este mensaje y se acabará el juego...
                        System.out.println("-------------------------------------");
                        System.out.println("PERDISTE, TE HAS QUEDADO SIN INTENTOS");
                        System.out.println("-----------------------------");
                        System.out.println("La Palabra Oculta era: " + palabraOculta);
                        System.out.println("-----------------------------");
                         System.out.println("FIN DEL JUEGO :( ");
                        vecesDerrotasWordle++;
                    }

                    intento = intento + 1;

                }
            } while (!palabraIntento.equals(palabraOculta) && intento != 6);

            //Se le pregunta al usuario si quiere volver a jugar, si quiere regresar al menú o desea terminar el programa....
                System.out.println("-------------------------------------------------------------------");
                System.out.println("ELIGE UNA OPCION PARA CONTINUAR");
                System.out.println("-------------------------------------------------------------------");
                System.out.println("#1 Jugar de nuevo!!");
                System.out.println("#2 Volver al menu principal...");
                System.out.println("#3 Salir del programa.");
                System.out.println("Ingresa el numero de opcion... ");
                respuesta = Integer.valueOf(scanner.nextLine());

            if (respuesta == 1) {
                System.out.println("DE LUJO :), A JUGAR SE HA DICHO!!");

                //se borran los datos en los arreglos y se reinicia el juego
                for (int i = 0; i <= 5; i++) {
                    Intentos[i] = "";
                    Colores[i] = "";
                }

                intento = 0;
            }
        } while (respuesta == 1);
        
        return respuesta;
        
    } 
    
    //-------- Funcion para WORDLE -----------
    public static void verLetra(String Intentos[], String Colores[]) {
       //este subprograma sirve para ver las letras guardadas con colores en los arreglos.
        
        System.out.println("=============================");
        
        if(!Intentos[0].equals("")){
            System.out.println(Colores[0]);
        }
        
        if(!Intentos[1].equals("")){
            System.out.println(Colores[1]);
        }
        
        if(!Intentos[2].equals("")){
            System.out.println(Colores[2]);
        }
        
        if(!Intentos[3].equals("")){
            System.out.println(Colores[3]);
        }
        
        if(!Intentos[4].equals("")){
            System.out.println(Colores[4]);
        }
        
        if(!Intentos[5].equals("")){  
            System.out.println(Colores[5]);
        }
    }
    
    //================================================================================
    
    //========== JUEGO BASKETBALL ==============
    public static int juegoBasketball() {
        
        Scanner scanner = new Scanner(System.in);
        
        String jugadorLocal;
        String jugadorVisitante;

        String jugadorInicio;
        String jugadorActual;
        String decision;

        int opcionLanzamiento;
        int opcionDefensa;

        int turno;
        int turnosJugadas;
        int contadorPuntosJL;
        int contadorPuntosJV;
        boolean numTurnos;

        int respuesta;

        contadorPuntosJL = 0;
        contadorPuntosJV = 0;
        
        vecesIniciadoBasketball++;

        System.out.println("================== BIENVENIDO AL JUEGO DE BASKETBALL ==================");
        System.out.println("Este juego simula un juego de Batketball real, al estilo NBA!!");
        System.out.println("Es un juego para 2 jugadores");
        System.out.println("Cada jugador tiene un turno para atacar y para defender durante el juego");
        System.out.println("Los jugadores eligen cuantos turnos desean jugar");
        System.out.println("El juego finaliza cuando se hayan acabado los turnos para cada Jugador");
        System.out.println("------------------------------------------------------------------------");
        System.out.println("A JUGAR SE HA DICHO :) ");
        System.out.println("------------------------------------------------------------------------");

        do {
            //Se solicitan los datos para el Juego...
            System.out.println("Ingrese el nombre del Jugador Local: ");
            jugadorLocal = scanner.nextLine();

            System.out.println("Ingrese el nombre del Jugador Visitante:");
            jugadorVisitante = scanner.nextLine();

            //se verifica que el número de turnos ingresados sea positivo
            do {
                 System.out.println("Ingrese el numero de Turnos (jugadas) que desean realizar:");
                turnosJugadas = Integer.valueOf(scanner.nextLine());
                
                if (turnosJugadas <= 0) {
                    System.out.println("NUMERO INVALIDO");
                    System.out.println("Ingresa un numero mayor a 0...");
                    numTurnos = false;
                
                } else {
                    numTurnos = true;
                }
            
            } while (numTurnos == false);    
            
            System.out.println("------------------------------------------------------------------");
            System.out.println("SAQUE INICIAL");
            System.out.println("------------------------------------------------------------------");

            //Se llama al subprograma que nos indica quien inicia el jeugo (aleatoriamente)
            jugadorInicio = quienSaca();
            jugadorActual = jugadorInicio;

            //mostamos por pantalla quien será quien inicie...
            if (jugadorActual.equals("Local")) {
                System.out.println("Inicia el Juego: " + jugadorLocal + " (JugadorLocal)");

            } else {
                System.out.println("Inicia el Juego: " + jugadorVisitante + " (Jugador Visitante)");

            }

            System.out.println("------------------------------------------------------------------");

            //este ciclo significa que se repetirá hasta que alcance los turnos máximos ingresados por el usuario.
            //cada vez que se repita, ira contando 1 turno.
            for (turno = 1; turno <= turnosJugadas; turno++) {

                if (jugadorActual.equals("Local")) {

                    System.out.println(jugadorLocal + ", ingresa el numero de lanzamiento que desees realizar...");
                    System.out.println("-------------------------------------------------------------------------");
                    System.out.println("#1. Salto Largo (5 metros) = 3 puntos (65% de efectividad)'");
                    System.out.println("#2. Salto Corto (3 metros) = 2 puntos (80% de efectividad)");
                    opcionLanzamiento = Integer.valueOf(scanner.nextLine());
                    System.out.println("-------------------------------------------------------------------------");

                    System.out.println(jugadorVisitante + ", ingresa el numero de Defensa que deseas aplicar sobre tu rival...");
                    System.out.println("--------------------------------------------------------------------------------------");
                    System.out.println("#1. Defensa Cuerpo a Cuerpo = Reduce 15% la probabilidad de anotar de tu rival");
                    System.out.println("#2. Defensa Fuerte = Reduce 30% la probabilidad de anotar de tu rival'");
                    System.out.println("================================= OJO =================================");
                    System.out.println("Para Defensa #1: Hay una probabilidad del 35% de cometer una falta");
                    System.out.println("Para Defensa #2: Hay una probabilidad del 65% de cometer una falta");
                    opcionDefensa = Integer.valueOf(scanner.nextLine());
                    System.out.println("--------------------------------------------------------------------------------");

                    //Se ponen cada convinacion posible entre Lanzamiento y Defensa
                    if (opcionLanzamiento == 1 && opcionDefensa == 1) {

                        //se restan las probabilidades: 65 - 15 = 50
                        //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                        contadorPuntosJL = contadorPuntosJL + lanzamientoTriple(50, jugadorLocal);

                        //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                        contadorPuntosJL = contadorPuntosJL + lanzarTiroLibre(35, jugadorLocal, jugadorVisitante);

                        //Se le muestra el marcador actual a los jugadores
                        System.out.println("----- MARCADOR -----");
                        System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                        System.out.println(jugadorVisitante + ": " + contadorPuntosJV);

                    }

                    if (opcionLanzamiento == 1 && opcionDefensa == 2) {

                        //se restan las probabilidades: 65 - 30 = 35
                        //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                        contadorPuntosJL = contadorPuntosJL + lanzamientoTriple(35, jugadorLocal);

                        //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                        contadorPuntosJL = contadorPuntosJL + lanzarTiroLibre(65, jugadorLocal, jugadorVisitante);

                        System.out.println("----- MARCADOR -----");
                        System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                        System.out.println(jugadorVisitante + ": " + contadorPuntosJV);
                    }

                    if (opcionLanzamiento == 2 && opcionDefensa == 1) {

                        //se restan las probabilidades: 80 - 15 = 65
                        //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                        contadorPuntosJL = contadorPuntosJL + lanzamientoDoble(65, jugadorLocal);

                        //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                        contadorPuntosJL = contadorPuntosJL + lanzarTiroLibre(35, jugadorLocal, jugadorVisitante);

                        System.out.println("----- MARCADOR -----");
                        System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                        System.out.println(jugadorVisitante + ": " + contadorPuntosJV);
                    }

                    if (opcionLanzamiento == 2 && opcionDefensa == 2) {

                        //se restan las probabilidades: 80 - 30 = 50
                        //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                        contadorPuntosJL = contadorPuntosJL + lanzamientoDoble(50, jugadorLocal);

                        //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                        contadorPuntosJL = contadorPuntosJL + lanzarTiroLibre(65, jugadorLocal, jugadorVisitante);

                        System.out.println("----- MARCADOR -----");
                        System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                        System.out.println(jugadorVisitante + ": " + contadorPuntosJV);
                    }

                    jugadorActual = "Visitante";

                } else {

                    if (jugadorActual.equals("Visitante")) {

                        System.out.println(jugadorVisitante + ", ingresa el numero de lanzamiento que desees realizar...");
                        System.out.println("-------------------------------------------------------------------------");
                        System.out.println("#1. Salto Largo (5 metros) = 3 puntos (65% de efectividad)'");
                        System.out.println("#2. Salto Corto (3 metros) = 2 puntos (80% de efectividad)");
                        opcionLanzamiento = Integer.valueOf(scanner.nextLine());
                        System.out.println("-------------------------------------------------------------------------");

                        System.out.println(jugadorLocal + ", ingresa el numero de Defensa que deseas aplicar sobre tu rival...");
                        System.out.println("--------------------------------------------------------------------------------------");
                        System.out.println("#1. Defensa Cuerpo a Cuerpo = Reduce 15% la probabilidad de anotar de tu rival");
                        System.out.println("#2. Defensa Fuerte = Reduce 30% la probabilidad de anotar de tu rival'");
                        System.out.println("================================= OJO =================================");
                        System.out.println("Para Defensa #1: Hay una probabilidad del 35% de cometer una falta");
                        System.out.println("Para Defensa #2: Hay una probabilidad del 65% de cometer una falta");
                        opcionDefensa = Integer.valueOf(scanner.nextLine());
                        System.out.println("--------------------------------------------------------------------------------");

                        if (opcionLanzamiento == 1 && opcionDefensa == 1) {

                            //se restan las probabilidades: 65 - 15 = 50
                            //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                            contadorPuntosJV = contadorPuntosJV + lanzamientoTriple(50, jugadorVisitante);

                            //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                            contadorPuntosJV = contadorPuntosJV + lanzarTiroLibre(35, jugadorVisitante, jugadorLocal);

                            System.out.println("----- MARCADOR -----");
                            System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                            System.out.println(jugadorVisitante + ": " + contadorPuntosJV);

                        }

                        if (opcionLanzamiento == 1 && opcionDefensa == 2) {

                            //se restan las probabilidades: 65 - 30 = 35
                            //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                            contadorPuntosJV = contadorPuntosJV + lanzamientoTriple(35, jugadorVisitante);

                            //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                            contadorPuntosJV = contadorPuntosJV + lanzarTiroLibre(65, jugadorVisitante, jugadorLocal);

                            System.out.println("----- MARCADOR -----");
                            System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                            System.out.println(jugadorVisitante + ": " + contadorPuntosJV);

                        }

                        if (opcionLanzamiento == 2 && opcionDefensa == 1) {

                            //se restan las probabilidades: 80 - 15 = 65
                            //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                            contadorPuntosJV = contadorPuntosJV + lanzamientoDoble(65, jugadorVisitante);

                            //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                            contadorPuntosJV = contadorPuntosJV + lanzarTiroLibre(35, jugadorVisitante, jugadorLocal);

                            System.out.println("----- MARCADOR -----");
                            System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                            System.out.println(jugadorVisitante + ": " + contadorPuntosJV);

                        }

                        if (opcionLanzamiento == 2 && opcionDefensa == 2) {

                            //se restan las probabilidades: 80 - 30 = 50
                            //se activa la posibilidad de acierto del lanzamiento a traves del subprograma específico.
                            contadorPuntosJV = contadorPuntosJV + lanzamientoDoble(50, jugadorVisitante);

                            //se activa la posibilidad de recibiar una falta, a través del subprograma "lanzarTiroLibre"
                            contadorPuntosJV = contadorPuntosJV + lanzarTiroLibre(65, jugadorVisitante, jugadorLocal);

                            System.out.println("----- MARCADOR -----");
                            System.out.println(jugadorLocal + ": " + contadorPuntosJL);
                            System.out.println(jugadorVisitante + ": " + contadorPuntosJV);
                        }

                    }

                    jugadorActual = "Local";
                }

                //una condicional para saber cuando si y cundo no mostrar dicho mensaje
                if (turno < turnosJugadas) {
                    System.out.println("================================= CAMBIO DE TURNO ==================================");
                }
            }

            System.out.println("=========================== TURNOS ACABADOS ===========================");
            System.out.println("GENIAL, HA SIDO UN GRAN PARTIDO!");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("-MARCADOR FINAL-");
            System.out.println(jugadorLocal + ": " + contadorPuntosJL + " Puntos");
            System.out.println(jugadorVisitante + ": " + contadorPuntosJV + " Puntos");
            System.out.println("-----------------------------------------------------------------------");

            if (contadorPuntosJL == 0 && contadorPuntosJV == 0) {
                System.out.println("NADIE GANA ESTA VEZ :( ");

            } else {

                if (contadorPuntosJL == contadorPuntosJV) {
                    System.out.println("WOOOW, HA SIDO UN EMPATE");
                    System.out.println("Ambos han jugado muy bien, FELICIDADES!");

                } else {

                    if (contadorPuntosJL > contadorPuntosJV) {
                        System.out.println("El GANADOR EEES: " + jugadorLocal);
                        System.out.println("FELICIDADES " + jugadorLocal + "!! lo has hecho de MARAVILLA!!");

                    } else {
                        System.out.println("EL GANADOR EES: " + jugadorVisitante);
                        System.out.println("FELICIDADES " + jugadorVisitante + "!! lo has hecho de MARAVILLA!!");
                    }
                }
            }

            System.out.println("=========================== GAME OVER ===========================");

            //Se le pregunta al usuario si quiere volver a jugar, si quiere regresar al menú o desea terminar el programa....
            System.out.println("-------------------------------------------------------------------");
            System.out.println("ELIGE UNA OPCION PARA CONTINUAR");
            System.out.println("-------------------------------------------------------------------");
            System.out.println("#1 Jugar de nuevo!!");
            System.out.println("#2 Volver al menu principal...");
            System.out.println("#3 Salir del programa.");
            System.out.println("Ingresa el número de opcion... ");
            respuesta = Integer.valueOf(scanner.nextLine());
            
            if (respuesta == 1) {
                System.out.println("QUE EMPIEZE EL PARTIDOO!!");
                contadorPuntosJL = 0;
                contadorPuntosJV = 0;
            }

        } while (respuesta == 1);
        
        return respuesta;
    }
    
    //-------- Funcion para BASKETBALL -----------
    public static int lanzarTiroLibre(int probFalta, String jugadorAtacante, String jugadorDefensor) {
        
        boolean falta;
        boolean tiroLibre;
        String decision;
        int puntosTiroLibre;
        
        puntosTiroLibre = 0;
        
        //Llamando al subprobrama que nos dice si hay falta o no.
        falta = foul(probFalta);
        
        //si hay falta, entonces...
        if (falta == true) {
            System.out.println("FAULLLL");
            System.out.println(jugadorDefensor + ", has cometido una falta a tu rival :( ");
            
            System.out.println(jugadorAtacante + ", tienes un tiro Libre");
            System.out.println("Si aciertas, obtendras 2 puntos");
            
            //Un pequeño detalle de preguntarle al jugador cuando este listo para lanzar...
            do { 
                System.out.println("-----------------------------------");
                System.out.println("Listo para lanzar?... (si/no)");
                decision = scanner.nextLine();
                
                if (decision.equals("no")) {
                    System.out.println("No te preocupes, es un mmomento importante, intenta calmar tus neervios :) ");
                    System.out.println("Cuando estes listo, solo escribe - si -");
                    
                }
            } while (decision.equals("no"));
            
            //si hay falta, se activará automaticamente el tiro libre.
            tiroLibre = puntosTL(90);
            
            if (tiroLibre == true) {
                System.out.println("ENCESTAAA!!");
                System.out.println("2 Puntos para " + jugadorAtacante);
                
                puntosTiroLibre = 2;
            }
        }
         //se retornan los puntos obtenidos en este subprograma.
        return puntosTiroLibre;
    }
    
    //-------- Funcion para BASKETBALL -----------
    public static int lanzamientoTriple(int probTriple, String jugadorAtacante) {
        
        int puntosTriple;
        boolean probabilidad;
        
        puntosTriple = 0;
        
        //Utilizamos el subprograma que nos da la probabilidad del tiro.
        probabilidad = probFinal(probTriple);
        
        if (probabilidad == true) {
            System.out.println("CHAAAAAAAZZ, TRIPLEEEE!!");
            System.out.println("3 Puntos para " + jugadorAtacante);
            
            puntosTriple = 3;
        }
        
        return puntosTriple;
        
    }
    
    //-------- Funcion para BASKETBALL -----------
     public static int lanzamientoDoble(int probDoble, String jugadorAtacante) {
        
        int puntosDoble;
        boolean probabilidad;
        
        puntosDoble = 0;
        
        //Se utiliza el subprograma de la posibilidad de acertar el tiro.
        probabilidad = probFinal(probDoble);
        
        if (probabilidad == true) {
            System.out.println("CUENTAAAA!!");
            System.out.println("2 Puntos para " + jugadorAtacante);
            
            puntosDoble = 2;
        }
        
        return puntosDoble;
    }
     
     //-------- Funcion para BASKETBALL -----------
     public static boolean puntosTL(int probTL) {
        //subprograma para validar los puntos del tiro libre
         
        int num;
        boolean puntos;
        
        //se genera un numero aleatorio entre 1 a 100
        num = (int)(Math.random()*100)+1;
        
        //si el numero aleatorio es menor o igual a la probabilidad, entonces si cuenta el lanzamiento.
        if (num <= probTL) {
            puntos = true;
            
        } else {
            System.out.println("UUUY Fallaste el tiro libre :( ");
            System.out.println("Suerte para la proxima");
            puntos = false;
            
        }
        
        return puntos;
    }
     
     //-------- Funcion para BASKETBALL -----------
      public static boolean foul(int probFalta) {
        //subprograma para determinar si se hace una falta al rival
        int num;
        boolean puntos;
        
        //generar un numero aleatorio 
        num = (int)(Math.random()*100)+1;
        
        //comparar el numero aleatorio con la probabilidad del tiro
        if (num <= probFalta) {
            puntos = true;
            
        } else {
            System.out.println("NO HAY FALTA");
            puntos = false;
            
        }
        
        return puntos;
    }
      
      //-------- Funcion para BASKETBALL -----------
      public static boolean probFinal(int numprob) {
            //subprograma para determinar la probabilidad del lanzamiento.
            int num;
            boolean puntos;

            //Generar un numero aleatorio
            num = (int)(Math.random()*100)+1;

            if (num<= numprob) {
                puntos = true;

            } else {
                System.out.println("UFFF, tiro fallado, eso estuvo cerca");
                puntos = false;

            }

            return puntos;
    }
      
      //-------- Funcion para BASKETBALL -----------
      public static String quienSaca() {
        //subprograma que determina quien será el que inicie el juego.
          
        int numeroAleatorio;
        
        //Genera un numero aleatorio entre 1 y 2.
        numeroAleatorio = (int)(Math.random()*2)+1;
        
        String saque = "";
        
        switch (numeroAleatorio) {
            case 1: saque = "Local"; break;
            case 2: saque = "Visitante"; break;
        }
        
        return saque;
    }
      
}
    
    
 
