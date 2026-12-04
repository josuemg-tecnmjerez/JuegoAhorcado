import java.util.Scanner;
import java.util.Arrays;
import java.util.Locale;
import java.io.File;
import java.io.IOException;




public class App{
    public static final String AZUL = "\u001B[34m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO  = "\u001B[33m" ; 
    public static final String ROJO = "\u001B[31m"; 
    public static final String RESET = "\u001B[0m";
    public static void ordenar(String[] args) {


        // Generar un vector de 10,000,000
        //aleatorioArray g = new aleatorioArray();
        
        //int[] desordenado = {9,243,1236,2,8,9,4,2,6,7,8,9,8,76,654,3,23,456,7,8,94,1213};


    }
    public static void main(String[] args) {
        
        ArchivoPalabras archivo = new ArchivoPalabras("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/PalabrasJuegoAhorcado.txt");
        
        
        Scanner sc = new Scanner(System.in);
        String nombreUser;
        int Opcion = 0;
        boolean opcionValida = false;


        int ingEsp = 0;



        System.out.println(AMARILLO  + "JUEGO DEL AHORCADO/HAGMAN GAME🕹️");
        System.out.println("=====================================================================================" + RESET);
        




        System.out.println(AMARILLO + "Para comenzar dime tu nombre/To start, tell me your name.🤔" + RESET);
        //Leemos y guardamos en nombre user
        nombreUser = sc.nextLine().toUpperCase(Locale.ROOT);//Upercase para convertir en mayusculas las letras
        //System.out.println("Selecciona ESpa;ol/ Ingles");
        //System.out.println("1. Español");
        //System.out.println("2. Ingles");
        //ingEsp = sc.nextInt();
        //sc.nextLine(); // Limpiar el buffer


                System.out.println("===================================================================================="+ RESET);
                System.out.println(AMARILLO + "Hola 👋 " + nombreUser + "!!!");
                System.out.println(AMARILLO + "Bienvenid@ Potro 🐴🙋‍♂️!!!" + "Al juego del ahorcado, para empezar solo selecciona una opcion" );
                System.out.println("Potro "  + nombreUser  + "🐴!!! Recuerda que las palabras son relacionadas con Ing en Sistemas"  + RESET);
                boolean mostrarMenu = true;
                
                while (mostrarMenu) {
                    opcionValida = false;


                    System.out.println("=====================================================================================");
                    System.out.println(AMARILLO + "1. Jugar de una▶️" + RESET);
                    System.out.println("=====================================================================================");
                    System.out.println(AMARILLO + "2. Jugar con mis propias palabras▶️" + RESET);
                    System.out.println(ROJO + "3. Salir😰" + RESET);


                    

                    while(!opcionValida){
                        try{
                            Opcion = Integer.parseInt(sc.nextLine());//Por que Opcion = scNextLine(); Agarra directamente un numero
                             // Consume el salto de línea
                    
                        if(Opcion == 1 || Opcion == 2 || Opcion == 3) {

                        opcionValida = true;
                    
                    
            
                    

                        switch (Opcion) {
                         case 1:
                            try {
                

                             String palabraSecreta = archivo.elegirPalabra();
                            char[] progreso = palabraSecreta.toCharArray();
                             Arrays.fill(progreso, '_');

                             for (int i = 0; i < palabraSecreta.length(); i++) {
                            char caracter = palabraSecreta.charAt(i);
                            if (!Character.isLetter(caracter)) {
                            progreso[i] = caracter;
            }
        }

        EstructuraPila letrasIntentadas = new EstructuraPila();
        //int vidas = 10;
        oportunidades vidas = new oportunidades();
        
                
           
            char[] palabra = palabraSecreta.toCharArray();
            // Usa palabraSecreta en la lógica del ahorcado; no la muestres al jugador.
            System.out.println("---------------------------------------------------------");
            System.out.println(VERDE + "La palabra tiene " + palabra.length + " letras/caracteres" + RESET);

            
            

                //WHile para que de vueltas con las vidas y las letras ingresadas

                //String.VALUEOF ---Como char palabra java no puede compararlo directamente con string y lo convierte a texto
                //Equals. Compara dos elementos, en este casoprogreso y palabra secreta
                //! INvierte el resultado JUNTANDO TODOS ESTOS SIGNIFICA QUE LA PALABRA AUN NO ESTA COMPLETA
                //Mientras el jugador tenga vidas y todavía no haya descubierto toda la palabra, seguir jugando."
                
            while(vidas.getvidas()>0 && !String.valueOf(progreso).equals(palabraSecreta)){
                
                
                System.out.println(VERDE + "Palabra: " + String.valueOf(progreso));
                System.out.println("Vidas restantes: " + vidas.getvidas());
                System.out.println("Alfabeto (* = ya usada): "  + RESET);

                //letrasIntentadas.mostrarAlfabeto();
                
                System.out.println(VERDE +"Ingresa una sola letra." + RESET);
                

                //To upper case, convierte las letras a mayus
                //Locale.Root Sirve para tener un comportamiento consistente con las letras del sistema
                String entrada = sc.next().toUpperCase(Locale.ROOT);
                

                //Character.isLetter(...) Para que solo reciba datos del alfabeto
                //entrada.length() != 1 DEVUELVE CUANTOS CARACTERES TIENE LA CADENA
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
            
            continue;
            }
           char letra = entrada.charAt(0);//Funcion que guarda los caracteres para saber si estan bien
            if (!letrasIntentadas.registrarLetra(letra)) {
               if (letrasIntentadas.contiene(letra)) {
                   System.out.println(VERDE +"Ya intentaste esa letra." + RESET);
               } else {
                   System.out.println(ROJO +"Esa letra no está en las letras disponibles." + RESET);
               }
                continue;
            }


            //Si la letra encontrada es incorrecta que mande un false a
            
            //El for recorre el arreglo 
            boolean encontrada = false;
            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) == letra) {//la letra es la que ingreso el user
                    progreso[i] = letra;//Guarda la letra en el arreglo que ve el user
                    encontrada = true; //Indica que la letra si aparecio al menos una vez
                }
            }
            if (encontrada) {
                System.out.println(AZUL + "✅ La letra '" + letra + "' sí está en la palabra." + RESET);
            } else {
                vidas.perderVida();//Nos resta vidas
                
                System.out.println(ROJO + "El caracter es incorrecto vuelve a intentarlo❌" + RESET);

            }
        }
//Si el progreso es igual a palabra secreta enconces ganaste, y si no, perdiste
        if (String.valueOf(progreso).equals(palabraSecreta)) {
            System.out.println(VERDE + "¡Ganaste!" + RESET);
        } else {
           System.out.println(ROJO + "Se acabaron tus oportunidades." + RESET);



        }

           
                            
           


        } catch (IOException | IllegalStateException e) {
            System.out.println("No se pudieron cargar las palabras: " + e.getMessage());
        }

                
                break;
            
            case 2:
                int seleccionManual = 0 ;
                System.out.println("=============================================");
                System.out.println(AZUL + "1. Leer mi archivo📖");
                System.out.println("2. Llenar tu archivo con palabras🫡" + RESET);
                System.out.println(ROJO + "3. Eliminar tu archivo con palabras ❌" + RESET);
                System.out.println(VERDE +"4. Volver al menú principal"+RESET);
                System.out.println(VERDE +"5. JUGAR CON PALABRAS PROPIAS"+RESET);
                System.out.println("=============================================");

                if (!sc.hasNextInt()) {
                    sc.next();
                    sc.nextLine();
                    System.out.println(ROJO +"Selecciona una opción válida." + RESET);
                    break;
                }
                seleccionManual = sc.nextInt();
                sc.nextLine();

                switch (seleccionManual) {
                    case 1:
                        try {
                            System.out.println(VERDE + "Leer palabras de:");
                            System.out.println("1. Español");
                            System.out.println("2. Inglés" + RESET);
                            if (!sc.hasNextInt()) {
                                sc.next();
                                sc.nextLine();
                                System.out.println(ROJO +"Selecciona una opción válida." + RESET);
                                break;
                            }
                            ingEsp = sc.nextInt();
                            sc.nextLine();
                            if (ingEsp == 1) {
                                new palabrasPropias("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/palabras.txt").leerArchivo();
                            } else if (ingEsp == 2) {
                                new palabrasPropias("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/PalabrasIngles.txt").leerArchivo();
                            } else {
                                System.out.println(VERDE + "Selecciona 1 o 2." + RESET);
                            }
                        } catch (IOException e) {
                            System.out.println(ROJO +"No se pudo crear o leer el archivo:🥺 "
                                    + e.getMessage()+ RESET);
                        }
                        break;

                    case 2:
                        try {
                            System.out.println(VERDE +"Agregar palabras en:");
                            System.out.println("1. Español");
                            System.out.println("2. Inglés" + RESET);
                            if (!sc.hasNextInt()) {
                                sc.next();
                                sc.nextLine();
                                System.out.println(ROJO +"Selecciona una opción válida." + RESET);
                                break;
                            }
                            ingEsp = sc.nextInt();
                            sc.nextLine();
                            if (ingEsp != 1 && ingEsp != 2) {
                                System.out.println("Selecciona 1 o 2.");
                                break;
                            }

                            palabrasPropias palabrasUsuario;
                            if (ingEsp == 1) {
                                palabrasUsuario = new palabrasPropias("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/palabras.txt");
                            } else {
                                palabrasUsuario = new palabrasPropias("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/PalabrasIngles.txt");

                            }

                            System.out.print("¿Cuántas palabras quieres agregar? ");
                            if (!sc.hasNextInt()) {
                                sc.next();
                                sc.nextLine();
                                System.out.println("Ingresa una cantidad válida.");
                                break;
                            }

                            int cantidadPalabras = sc.nextInt();
                            sc.nextLine();
                            if (cantidadPalabras <= 0) {
                                System.out.println("La cantidad debe ser mayor que cero.");
                                break;
                            }

                            for (int i = 1; i <= cantidadPalabras; i++) {
                                String palabraUsuario;
                                do {
                                    System.out.print("Escribe la palabra " + i + " de "
                                            + cantidadPalabras + ": ");
                                    palabraUsuario = sc.nextLine().trim();
                                    if (palabraUsuario.isEmpty()) {
                                        System.out.println("La palabra no puede quedar vacía.");
                                    }
                                } while (palabraUsuario.isEmpty());
                                palabrasUsuario.agregarPalabra(palabraUsuario);
                            }
                            System.out.println("Se guardaron las palabras. Volviendo al menú principal.");
                        } catch (IOException | IllegalArgumentException e) {
                            System.out.println("No se pudieron guardar las palabras: "
                                    + e.getMessage());
                        }
                        break;
                    case 3:
                        try {
                            System.out.println(AZUL + "¿Qué archivo quieres vaciar?");
                            System.out.println("1. Español");
                            System.out.println("2. Inglés" + RESET);
                            if (!sc.hasNextInt()) {
                                sc.next();
                                sc.nextLine();
                                System.out.println( ROJO +"Selecciona una opción válida." + RESET);
                                break;
                            }
                            ingEsp = sc.nextInt();
                            sc.nextLine();

                            if (ingEsp == 1) {
                                new EliminarPalabras("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/palabras.txt").eliminarTodas();
                            } else if (ingEsp == 2) {
                                new EliminarPalabras("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/PalabrasIngles.txt")
                                        .eliminarTodas();
                            } else {
                                System.out.println(VERDE +"Selecciona 1 o 2."+ RESET);
                                break;
                            }
                            System.out.println(VERDE +"Se vació el archivo seleccionado." + RESET);
                        } catch (IOException e) {
                            System.out.println(ROJO +"No se pudieron eliminar las palabras: "
                                    + e.getMessage() + RESET);
                        }
                        break;
                    
                
                    case 4:
                        System.out.println(AMARILLO + "Volviendo al menú joprincipal." + RESET);
                        break;

                        /////
                        ///            
                         case 5:

            try {
                System.out.println(VERDE +"Selecciona Español o Inglés");
                
                System.out.println("1. Español");
                System.out.println("2. Inglés" + RESET);
                if (!sc.hasNextInt()) {
                    sc.next();
                    sc.nextLine();
                    System.out.println(AZUL +"Selecciona una opción válida." + RESET);
                    break;
                }
                ingEsp = sc.nextInt();
                sc.nextLine();

                if (ingEsp != 1 && ingEsp != 2) {
                    System.out.println(VERDE +"Selecciona 1 o 2." + RESET);
                    break;
                }

                palabrasPropias archivoUsuario;
                if (ingEsp == 1) {
                    archivoUsuario = new palabrasPropias("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/palabras.txt");
                } else {
                    archivoUsuario = new palabrasPropias("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/PalabrasIngles.txt");
                }

        String palabraSecreta = archivoUsuario.elegirPalabra();
        char[] progreso = palabraSecreta.toCharArray();
        Arrays.fill(progreso, '_');//fill agrega _ segun la longitud del array

        for (int i = 0; i < palabraSecreta.length(); i++) {
            char caracter = palabraSecreta.charAt(i);
            if (!Character.isLetter(caracter)) {
                progreso[i] = caracter;
            }
        } //nos ayuda a que el usuario no tenga que adivinar caraacteres especiales

        EstructuraPila letrasIntentadas = new EstructuraPila();
        
        oportunidades vidas = new oportunidades();
                
           
            char[] palabra = palabraSecreta.toCharArray();
            // Usa palabraSecreta en la lógica del ahorcado; no la muestres al jugador.
            System.out.println(AZUL +"---------------------------------------------------------");
            System.out.println("La palabra tiene " + palabra.length + " letras/caracteres" + RESET);

            
            

                //WHile para que de vueltas con las vidas y las letras ingresadas

                //String.VALUEOF ---Como char palabra java no puede compararlo directamente con string y lo convierte a texto
                //Equals. Compara dos elementos, en este casoprogreso y palabra secreta
                //! INvierte el resultado JUNTANDO TODOS ESTOS SIGNIFICA QUE LA PALABRA AUN NO ESTA COMPLETA
                
                //Mientras el jugador tenga vidas y todavía no haya descubierto toda la palabra, seguir jugando."
                String us = "";
                //EstructuraPila letrasusadas = new EstructuraPila();
                String[] letrasusadas = new String[40];

                //j
                // Burbuja.burbuja(letrasusadas);
                int contador = 0;
                EstructuraPila letrasDisponibles = new EstructuraPila();
                String[] ordenadas = new String[40];
                int letrasDisponibles1 = 27;
                //ordenar vector letras disponibles CON burbuj
                

                
                





                while(vidas.getvidas()>0 && !String.valueOf(progreso).equals(palabraSecreta)){   
                    
                    Burbuja.burbuja(letrasusadas, contador);
                    System.out.println(AZUL +"Palabra: " + String.valueOf(progreso) + RESET);
                    
                                   
                    System.out.println("Letras ingresadas: "+ Arrays.toString(Arrays.copyOf(letrasusadas, contador)));
                    

                    System.out.println(AZUL + "Ingresa una sola letra."+ RESET);
                    
                    letrasIntentadas.mostrarAlfabeto();
                    
                    System.out.println("Total letras sobrantes; " + letrasDisponibles1);
                    System.out.println(ROJO +"Vidas restantes: " + vidas.getvidas() + RESET);
                    System.out.println("Ingresa letra; ");
                    letrasDisponibles1--;
                    //To upper case, convierte las letras a mayus
                    //Locale.Root Sirve para tener un comportamiento consistente con las letras del sistema
                    boolean yausada = false;
                    String entrada = sc.next().toUpperCase(Locale.ROOT);
                    for(int i = 0; i < contador; i++) {
                        if(letrasusadas[i].equals(entrada)){
                        yausada = true;
                        break; 
                }   

                }
                
                // 1. Comparar si la entrada ya está en el arreglo
                // 2. Si ya se usó, avisar y repetir el turno
                    if(yausada){
                        System.out.println("Esta letra ya se uso");
                        continue;


                }
                    if(contador < letrasusadas.length){
                        letrasusadas[contador] = entrada;
                        contador++;


                }

                


                
                
                
                //Character.isLetter(...) Para que solo reciba datos del alfabeto
                //entrada.length() != 1 DEVUELVE CUANTOS CARACTERES TIENE LA CADENA
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
            
            continue;
            }
           char letra = entrada.charAt(0);//Funcion que guarda los caracteres para saber si estan bien
           
            if (!letrasIntentadas.registrarLetra(letra)) {
                if (letrasIntentadas.contiene(letra)) {
                    System.out.println(AZUL +"Ya intentaste esa letra." + RESET);
                } else {
                    System.out.println(ROJO +"Esa letra no está en las letras disponibles." + RESET);
                }
                continue;
            }
            



            //Si la letra encontrada es incorrecta que mande un false a
            
            //El for recorre el arreglo 
            boolean encontrada = false;
            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) == letra) {//la letra es la que ingreso el user
                    progreso[i] = letra;//Guarda la letra en el arreglo que ve el user
                    encontrada = true; //Indica que la letra si aparecio al menos una vez
                }
            }

            if (encontrada) {
                System.out.println(AZUL + "✅ La letra '" + letra + "' sí está en la palabra." + RESET);
            } else {
                vidas.perderVida();//Nos resta vidas
                
                System.out.println(ROJO + "El caracter es incorrecto vuelve a intentarlo❌" + RESET);

            }
        }
        
//Si el progreso es igual a palabra secreta enconces ganaste, y si no, perdiste
        if (String.valueOf(progreso).equals(palabraSecreta)) {
            System.out.println(VERDE + "¡Ganaste🎉!"  + nombreUser + "🐴" + RESET);
            //Preguntar si quiere jugar de nuevo
        } else {
           System.out.println(ROJO + "Se acabaron tus oportunidades." + RESET);
        }




           
                            
           


        } catch (IOException | IllegalStateException e) {
            System.out.println(ROJO +"No se pudieron cargar las palabras: " +RESET + e.getMessage());
        }

                
                break;





                    default:
                        System.out.println(ROJO +"Has seleccionado una opcion invalida potro, vuelve a intentar el juego nuevamente 🐴" + RESET);
                        break;


                }


                break;

            case 3:
                //Salr del juego
                System.out.println(ROJO + "Saliendo del juego");
                System.out.println("Has salido del juego" + RESET);
                mostrarMenu = false;
                break;

                
            



            
        
            default:
                System.out.println(ROJO + "Opcion invalida bro!!!😮‍💨" + RESET);
                
                break;
            }
        }  else {
                        System.out.println(ROJO +"Opcion no valida potro ingresa uno de los numeros permitidos 😰" + RESET);
                    }}catch(NumberFormatException e) {
                    System.out.println(ROJO + "Error no puedes ingresas letras" + RESET);
    
                    }
                }
                }
                
    }
}













                
        



        

        



        
    
