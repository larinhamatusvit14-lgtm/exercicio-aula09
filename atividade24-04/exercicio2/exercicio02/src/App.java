public class App {

    // Exercício 02: Função que retorna a soma (tipo int)
    public static int somarArray(int[] array) {
        int somaTotal = 0; // Variável para acumular a soma

        for (int i = 0; i < array.length; i++) {
            somaTotal += array[i]; // Adiciona o valor atual ao total
        }

        return somaTotal; // Retorna o resultado final
    }

    public static void main(String[] args) {
        // Exemplo 1 do PDF
        int[] numeros1 = { 1, 2, 3, 4, 5 };
        int resultado1 = somarArray(numeros1);
        System.out.println("Saída: Soma: " + resultado1);

        // Exemplo 2 do PDF
        int[] numeros2 = { 10, 20, 30 };
        int resultado2 = somarArray(numeros2);
        System.out.println("Saída: Soma: " + resultado2);
    }
}

