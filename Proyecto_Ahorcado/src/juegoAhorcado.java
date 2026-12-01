import java.util.*;

public class juegoAhorcado {
    //Declaramos los valores de que cambian de color
    public static final String AZUL = "\u001B[34m";
    public static final String VERDE = "\u001B[32m"; 
    public static final String ROJO = "\u001B[31m";
    public static final String RESET = "\u001B[0m";




    public static void main(String[] args) throws Exception {
        
        try (Scanner sc = new Scanner(System.in)) {
        

        int idioma = 0;
        int juego = 0  ; //Selecciona valores del juego
        String nombre;//Guardar nombre
        


        System.out.println(VERDE + "JUEGO DEL AHORCADO/HANGMAN GAME🕹️");
        System.out.println("=====================================================================================" + RESET);

        System.out.println("Ingles o spanish?");

        System.out.println("1. spanish");
        System.out.println("2. Ingles");
        
        idioma = sc.nextInt();
        sc.nextLine(); // Consume el salto de linea que deja nextInt()

        
        switch (idioma) {
            case 1://Espa;ol
                
                
                System.out.println("Para comenzar dime tu nombre🤔");
                nombre = sc.nextLine().toUpperCase(Locale.ROOT);//Upercase para convertir en mayusculas las letras


                System.out.println("====================================================================================");
                System.out.println(AZUL + "Hola 👋 " + nombre + "!!!");
                System.out.println("Bienvenid@ Potro 🐴🙋‍♂️!!!" + "Al juego del ahorcado, para empezar solo selecciona una opcion" );
                System.out.println("Potro "  + nombre  + "🐴!!! Recuerda que las palabras son relacionadas con Ing en Sistemas"  + RESET);
                System.out.println("====================================================================================");
                System.out.println("");

                boolean mostrarMenu = true;

                while(mostrarMenu) {
                    
                     System.out.println("=====================================================================================");
                     System.out.println(VERDE + "1. Jugar de una▶️" + RESET);
                      System.out.println("=====================================================================================");
                     System.out.println(VERDE + "2. Jugar con mis propias palabras▶️" + RESET);
                     System.out.println(ROJO + "3. Salir😰" + RESET);

                     juego = sc.nextInt();

                     switch (juego) {
                        case 1://Jugar de una con valores que tenemos guardados
                        



                            
                            break;
                        case 2://Jugar con palabras propias
                        
                            break;
                        
                        case 3: //Salir
                            break;

                     
                        default: //opcion invalida
                            break;
                     }

                }


                


                
                break;

                case 2://ingles
                    break;
        
            default:
                break;
        }

        
    }catch (Exception e) {
        // TODO: handle exception
    }






        }

        
        
    }

