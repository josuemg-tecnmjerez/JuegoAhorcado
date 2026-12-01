import java.util.Scanner;
import java.util.Arrays;
import java.util.Locale;
import java.io.IOException;




public class App{
    public static final String AZUL = "\u001B[34m";
    public static final String VERDE = "\u001B[32m";
    
    
    public static final String ROJO = "\u001B[31m";
    public static final String RESET = "\u001B[0m";


    public static void main(String[] args) {
        ArchivoPalabras archivo = new ArchivoPalabras("JuegoAhorcado/src/PalabrasJuegoAhorcado.txt");
        
        Scanner sc = new Scanner(System.in);
        String nombreUser;
        int Opcion = 0;
        int ingEsp = 0;



        System.out.println(VERDE + "JUEGO DEL AHORCADO/HAGMAN GAME🕹️");
        System.out.println("=====================================================================================" + RESET);
        




        System.out.println("Para comenzar dime tu nombre/To start, tell me your name.🤔");
        //Leemos y guardamos en nombre user
        nombreUser = sc.nextLine().toUpperCase(Locale.ROOT);//Upercase para convertir en mayusculas las letras
        //System.out.println("Selecciona ESpa;ol/ Ingles");
        //System.out.println("1. Español");
        //System.out.println("2. Ingles");
        //ingEsp = sc.nextInt();
        //sc.nextLine(); // Limpiar el buffer



                System.out.println("====================================================================================");
                System.out.println(AZUL + "Hola 👋 " + nombreUser + "!!!");
                System.out.println("Bienvenid@ Potro 🐴🙋‍♂️!!!" + "Al juego del ahorcado, para empezar solo selecciona una opcion" );
                System.out.println("Potro "  + nombreUser  + "🐴!!! Recuerda que las palabras son relacionadas con Ing en Sistemas"  + RESET);
                boolean mostrarMenu = true;
                while (mostrarMenu) {
                    System.out.println("=====================================================================================");
                    System.out.println(VERDE + "1. Jugar de una▶️" + RESET);
                    System.out.println("=====================================================================================");
                    System.out.println(VERDE + "2. Jugar con mis propias palabras▶️" + RESET);
                    System.out.println(ROJO + "3. Salir😰" + RESET);

                    Opcion = sc.nextInt();
            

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
            System.out.println("La palabra tiene " + palabra.length + " letras/caracteres");

            
            

                //WHile para que de vueltas con las vidas y las letras ingresadas

                //String.VALUEOF ---Como char palabra java no puede compararlo directamente con string y lo convierte a texto
                //Equals. Compara dos elementos, en este casoprogreso y palabra secreta
                //! INvierte el resultado JUNTANDO TODOS ESTOS SIGNIFICA QUE LA PALABRA AUN NO ESTA COMPLETA
                //Mientras el jugador tenga vidas y todavía no haya descubierto toda la palabra, seguir jugando."
            while(vidas.getvidas()>0 && !String.valueOf(progreso).equals(palabraSecreta)){
                
                
                System.out.println("Palabra: " + String.valueOf(progreso));
                System.out.println("Vidas restantes: " + vidas.getvidas());
                System.out.print("Alfabeto (* = ya usada): ");
                letrasIntentadas.mostrarAlfabeto();
                System.out.println("Ingresa una sola letra.");
                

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
                   System.out.println("Ya intentaste esa letra.");
               } else {
                   System.out.println("Esa letra no está en las letras disponibles.");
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
            System.out.println(VERDE + "¡Ganaste! La palabra era: " + palabraSecreta + RESET);
        } else {
           System.out.println(AZUL +"La palabra secreta es 🔎 ✅"+ palabraSecreta+  RESET);



        }

           
                            
           


        } catch (IOException e) {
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

                seleccionManual = sc.nextInt();

                switch (seleccionManual) {
                    case 1:
                        try {                            
                            System.out.println("Leer palabras en Espa;ol");
                            System.out.println("1.Espa;ol");
                            System.out.println("2.Ingles");
                            ingEsp = sc.nextInt();
                            
                            
                            if(ingEsp==1){
                                palabrasPropias palabrasUsuario = new palabrasPropias();
                            palabrasUsuario.leerArchivo();}
                            else if (ingEsp==2){
                                palabrasPropias PalabrasIngles = new palabrasPropias();

                                PalabrasIngles.leerArchivo();

                            }
                        } catch (IOException e) {
                            System.out.println("No se pudo crear o leer palabras.txt: "
                                    + e.getMessage());
                        }
                        break;

                    case 2:
                        try {
                            System.out.println("Agregar palabras en Espa;ol");
                            System.out.println("1.Espa;ol");
                            System.out.println("2.Ingles");
                            ingEsp = sc.nextInt();
                            sc.nextLine();//Limpiar buffer
                            if(ingEsp==1){
                            palabrasPropias palabrasUsuario  = new palabrasPropias();
                            


                            System.out.print("¿Cuántas palabras quieres agregar? ");
                            if (!sc.hasNextInt()) {
                                sc.next();
                                sc.nextLine();
                                System.out.println("Ingresa una cantidad válida.");
                                break;
                            }

                            int cantidadPalabras = sc.nextInt();
                            if (cantidadPalabras <= 0) {
                                System.out.println("La cantidad debe ser mayor que cero.");
                                break;
                            }

                            sc.nextLine();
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
                        }else if (ingEsp==2){
                            palabrasPropias PalabrasIngles  = new palabrasPropias();
                            


                            System.out.print("¿Cuántas palabras quieres agregar? ");
                            if (!sc.hasNextInt()) {
                                sc.next();
                                sc.nextLine();
                                System.out.println("Ingresa una cantidad válida.");
                                break;
                            }

                            int cantidadPalabras = sc.nextInt();
                            if (cantidadPalabras <= 0) {
                                System.out.println("La cantidad debe ser mayor que cero.");
                                break;
                            }

                            sc.nextLine();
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
                                PalabrasIngles.agregarPalabra(palabraUsuario);
                            }
                            System.out.println("Se guardaron las palabras. Volviendo al menú principal.");

                        } 




                        } catch (IOException | IllegalArgumentException e) {
                            System.out.println("No se pudieron guardar las palabras: "
                                    + e.getMessage());
                        }
                        break;
                    case 3:
                        try {
                            new EliminarPalabras().eliminarTodas();
                            System.out.println("Se eliminaron todas las palabras de palabras.txt.");
                        } catch (IOException e) {
                            System.out.println("No se pudieron eliminar las palabras: "
                                    + e.getMessage());
                        }
                        break;
                    
                
                    case 4:
                        System.out.println("Volviendo al menú joprincipal.");
                        break;

                        /////
                        ///            
                         case 5:

            try {

        palabrasPropias archivoUsuario = new palabrasPropias();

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
            System.out.println("---------------------------------------------------------");
            System.out.println("La palabra tiene " + palabra.length + " letras/caracteres");

            
            

                //WHile para que de vueltas con las vidas y las letras ingresadas

                //String.VALUEOF ---Como char palabra java no puede compararlo directamente con string y lo convierte a texto
                //Equals. Compara dos elementos, en este casoprogreso y palabra secreta
                //! INvierte el resultado JUNTANDO TODOS ESTOS SIGNIFICA QUE LA PALABRA AUN NO ESTA COMPLETA
                //Mientras el jugador tenga vidas y todavía no haya descubierto toda la palabra, seguir jugando."
            while(vidas.getvidas()>0 && !String.valueOf(progreso).equals(palabraSecreta)){
                
                System.out.println("Palabra: " + String.valueOf(progreso));
                System.out.println("Vidas restantes: " + vidas.getvidas());
                System.out.print("Alfabeto (* = ya usada): ");
                letrasIntentadas.mostrarAlfabeto();
                System.out.println("Ingresa una sola letra.");
                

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
                    System.out.println("Ya intentaste esa letra.");
                } else {
                    System.out.println("Esa letra no está en las letras disponibles.");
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
                
                System.out.println("\u001B[31mEl caracter es incorrecto vuelve a intentarlo\u001B[0m❌");

            }
        }
//Si el progreso es igual a palabra secreta enconces ganaste, y si no, perdiste
        if (String.valueOf(progreso).equals(palabraSecreta)) {
            System.out.println(VERDE + "¡Ganaste🎉!" + nombreUser + "🐴 La palabra era: " + palabraSecreta + RESET);
        } else {
           System.out.println(AZUL +"La palabra secreta es 🔎 ✅"+ palabraSecreta+  RESET);



        }

           
                            
           


        } catch (IOException e) {
            System.out.println("No se pudieron cargar las palabras: " + e.getMessage());
        }

                
                break;





                    default:
                        System.out.println("Has seleccionado una opcion invalida potro, vuelve a intentar el juego nuevamente 🐴");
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
                System.out.println("Opcion invalida bro!!!😮‍💨");
                
                break;
            }
        }













                
        }



        

        



        
    }
