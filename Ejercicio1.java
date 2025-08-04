public class Ejercicio1 {

    public static void main(String[] args) {
         int[] num = new int[12];

       
        num[0] = 39;
        num[1] = -2;
        num[4] = 0;
        num[6] = 14;
        num[8] = 5;
        num[9] = 120;

        
        System.out.println("Contenido del array:");
        for (int i = 0; i < num.length; i++) {
            System.out.println("Índice " + i + " -> Valor: " + num[i]);
        }

      
        System.out.println("\nLos elementos no inicializados explícitamente contienen el valor por defecto de tipo int, que es 0.");
    }
}
    
