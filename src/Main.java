
void main() {


    int numerosLista[] = new int[100];
    int numero;
    int totalLidos = 0;
    int mediaNumeros = 0;
    int maiorNumero = 0;
    int menorPrimo = Integer.MAX_VALUE;
    int maiorPrimo = 0;
    int numeroMaisFrequente = numerosLista[0];
    int maiorFrequencia = 0;

    boolean SemPrimo = false;


    Scanner sc = new Scanner(System.in);

    System.out.print("\n" + "\t" + "---------------------------- Bem-vindo " +
            "Ao Sistema De Analise Numerica " + "----------------------------" + "\t" + "\n" + "\n");

    System.out.println("Insira um número para ser adicionado na lista [Ele precisa ser positivo] \n");

    for (int i = 0; i < 100; i++) {
        System.out.print("Digite o " + (i + 1) + "º número: ");
        numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("\t" + "----------------------------" + " [ ENCERRADO ] O programa não permite a entrada de números negativos." + "---------------------------- " + "\t");
            break;
        }
        numerosLista[i] = numero;
        totalLidos++;

        System.out.println("O número " + numerosLista[i] + ": [ " + ParImpar(numerosLista[i]) + ", " + Multiplo(numerosLista[i]) + ", " + Escopo(numerosLista[i]) + ", " + verificarPrimo(numerosLista[i]) + listarDivisores(numerosLista[i]) + "]");
    }
    if (numerosLista[0] > 0) {

        System.out.print("Quantidade total de números informado: ");
        for (int i = 0; i < totalLidos; i++) {
            System.out.print(numerosLista[i]);

            if (i < totalLidos - 1) {
                System.out.print(",");
            }
        }


        for (int i = 0; i < totalLidos; i++) {
            mediaNumeros += numerosLista[i];

        }
        System.out.println("\n" + "Média aritmética de todos os números: " + mediaNumeros / totalLidos);


        for (int i = 0; i < totalLidos; i++) { //Me

            if (numerosLista[i] > maiorNumero) {
                maiorNumero = numerosLista[i];
            }
        }
        System.out.println("Maior número da lista é: " + maiorNumero);

        int menorNumero = numerosLista[0];

        for (int i = 1; i < totalLidos; i++) {
            if (numerosLista[i] < menorNumero) {
                menorNumero = numerosLista[i];
            }
        }
        System.out.println("Menor número da lista é: " + menorNumero);

        System.out.print("Quantidade total de números primos encontrados: ");
        for (int i = 0; i < totalLidos; i++) {
            if (verificarPrimo(numerosLista[i]).equals("É primo")) {
                System.out.print(numerosLista[i]);
                if (i < totalLidos - 1) {
                    System.out.print(",");
                }
                SemPrimo = true;
            }
        }
        if (!SemPrimo) {
            System.out.print("Nenhum número primo encontrado");

        }
        for (int i = 0; i < totalLidos; i++) {
            if (verificarPrimo(numerosLista[i]).equals("É primo")) {
                if (numerosLista[i] < menorPrimo) {
                    menorPrimo = numerosLista[i];
                }
            }
        }
        System.out.print("\nMenor numero primo é: " + menorPrimo);

        for (int i = 0; i < totalLidos; i++) {
            if (verificarPrimo(numerosLista[i]).equals("É primo")) {
                if (numerosLista[i] > maiorPrimo) {
                    maiorPrimo = numerosLista[i];
                }
            }
        }
        System.out.print("\nMaior numero primo é: " + maiorPrimo);


        for (int i = 0; i < totalLidos; i++) {

            int frequencia = 0;

            for (int j = 0; j < totalLidos; j++) {
                if (numerosLista[i] == numerosLista[j]) {
                    frequencia++;
                }
            }

            if (frequencia > maiorFrequencia) {
                maiorFrequencia = frequencia;
                numeroMaisFrequente = numerosLista[i];
            }
        }System.out.println("\nNúmero que mais se repetiu na lista: " + numeroMaisFrequente);
         System.out.println("Quantidade de ocorrências: " + maiorFrequencia);

        System.out.print("\n" + "\t" + "---------------------------- Fim do Programa" + "----------------------------" + "\t");
    }
}

public static String ParImpar(int numero) {
    return (numero % 2 == 0) ? "Par" : "Impar";
}

public static String Multiplo(int numero) {
    return (numero % 3 == 0) ? "É multiplo" : "não é multiplo de 3";
}

public static String Escopo(int numero) {
    return (numero >= 100 && numero <= 200) ? "Está no escopo" : "Não está no escopo";
}

public static String verificarPrimo(int numero) {
    if (numero <= 1) {
        return "Não é primo";
    }

    int divisores = 0;

    for (int i = 1; i <= numero; i++) {
        if (numero % i == 0) {
            divisores++;
        }
    }
    if (divisores == 2) {
        return "É primo";
    } else {
        return "Não é primo";
    }
}

public static String listarDivisores(int numero) {
    String divisores = "";

    for (int i = 1; i <= numero; i++) {
        if (numero % i == 0) {
            if (!divisores.isEmpty()) {
                divisores += ", ";
            }
            divisores += i;
        }
    }
    return " (Divisores: " + divisores + ") ";
}


