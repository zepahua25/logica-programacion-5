import java.util.HashMap;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class MiniDiccionario {
    public static void main(String[] args){

        HashMap<String, String> diccionario = new HashMap<>();

        diccionario.put("hola", "Hello");
        diccionario.put("adios", "Goodbye");
        diccionario.put("gracias", "Thank you");
        diccionario.put("por favor", "Please");
        diccionario.put("si", "Yes");
        diccionario.put("no", "No");
        diccionario.put("agua", "Water");
        diccionario.put("comida", "Food");
        diccionario.put("perro", "Dog");
        diccionario.put("gato", "Cat");
        diccionario.put("casa", "House");
        diccionario.put("coche", "Car");
        diccionario.put("trabajo", "Work");
        diccionario.put("dormir", "Sleep");
        diccionario.put("libro", "Book");
        diccionario.put("mundo", "World");
        diccionario.put("amor", "Love");
        diccionario.put("feliz", "Happy");
        diccionario.put("grande", "Big");
        diccionario.put("pequeño", "Small");
        diccionario.put("sol", "Sun");
        diccionario.put("luna", "Moon");
        Set<String> palabraSpanish = diccionario.keySet();
        ArrayList<String> palabrasSpanish = new ArrayList<>(palabraSpanish);

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;
        int palabrasTotales = palabrasSpanish.size();

        System.out.println("--- ¡Bienvenido al Mini Diccionario! ---");
        System.out.println("Adivina la traducción al inglés de 5 palabras aleatorias.");

        ArrayList<String> palabrasElegidas = new ArrayList<>();

        for(int i = 0; i < 5; i++){

            int indiceAleatorio = random.nextInt(palabrasTotales);
            String palabraEspanol = palabrasSpanish.get(indiceAleatorio);

            while (palabrasElegidas.contains(palabraEspanol)) {
                indiceAleatorio = random.nextInt(palabrasTotales);
                palabraEspanol = palabrasSpanish.get(indiceAleatorio);
            }
            palabrasElegidas.add(palabraEspanol);

            String traduccionCorrecta = diccionario.get(palabraEspanol);

            System.out.print("\nPalabra " + (i + 1) + "/5: ¿Cómo se traduce '" + palabraEspanol + "' al inglés? ");
            String respuestaUsuario = scanner.nextLine().trim();

            if (respuestaUsuario.equalsIgnoreCase(traduccionCorrecta)) {
                System.out.println("¡Correcto!");
                correctas++;
            } else {
                System.out.println("Incorrecto. La traducción correcta es: **" + traduccionCorrecta + "**");
                incorrectas++;
            }
        }


        System.out.println("\n========================================");
        System.out.println("  ¡Juego Terminado! Resultados:");
        System.out.println("========================================");
        System.out.println("  Respuestas Correctas: " + correctas);
        System.out.println("  Respuestas Incorrectas: " + incorrectas);
        System.out.println("========================================");

        scanner.close();
    }
}