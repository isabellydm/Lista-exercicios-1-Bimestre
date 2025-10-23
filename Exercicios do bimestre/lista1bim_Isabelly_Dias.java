import java.util.Random;
import java.util.Scanner;

class lista1bim_Isabelly_Dias {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int exercicio;

        do {
            System.out.println("\nQual o número do exercício que você deseja visualizar? (Digite 0 para encerrar)");
            exercicio = s.nextInt();

            switch (exercicio) {
                case 1:
                    exercicio1();
                    break;
                case 2:
                    exercicio2();
                    break;
                case 3:
                    exercicio3();
                    break;
                case 4:
                    exercicio4();
                    break;
                case 5:
                    exercicio5();
                    break;
                case 6:
                    exercicio6();
                    break;
                case 7:
                    exercicio7();
                    break;
                case 8:
                    exercicio8();
                    break;
                case 9:
                    exercicio9();
                    break;
                case 10:
                    exercicio10();
                    break;
                case 11:
                    exercicio11();
                    break;
                case 12:
                    exercicio12();
                    break;
                case 13:
                    exercicio13();
                    break;
                case 14:
                    exercicio14();
                    break;
                case 15:
                    exercicio15();
                    break;
                case 0:
                    System.out.println("Programa encerrado!");
                    break;
                default:
                    System.out.println("Opção inválida! Digite um número entre 0 e 15.");
                    break;
            }
        } while (exercicio != 0);

        s.close();
    }

    public static void exercicio1() {

        Scanner s = new Scanner(System.in);

        // Faça um programa que peça dois números inteiros ao usuário.
        // Depois exiba se o primeiro é maior, menor ou igual ao segundo.
        int num1;
        int num2;

        System.out.println("Informe dois numeros inteiros: ");
        System.out.println("Número 1: ");
        num1 = s.nextInt();
        System.out.println("Número 2: ");
        num2 = s.nextInt();

        System.out.println("Resultado se primeiro número é igual, maior ou menor que o segundo número: ");

        if (num1 == num2) {
            System.out.println("Igual");
        } else {
            if (num1 > num2) {
                System.out.println("Maior");
            } else {
                if (num1 < num2) {
                    System.out.println("Menor");
                }
            }
        }
    }

    public static void exercicio2() {

        Scanner s = new Scanner(System.in);

        // Faça um programa que peça um número ao usuário.
        // Exiba se esse número é Par ou Ímpar.
        // (use o operador de resto da divisão - mod %).
        double numero;

        System.out.println("Informe um número inteiro: ");
        numero = s.nextInt();
        System.out.println("Resultado se o número é par ou ímpar: ");
        double resto_divisao = numero % 2;

        if (resto_divisao == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar.");
        }
    }

    public static void exercicio3() {

        Scanner s = new Scanner(System.in);

        //Faça um programa que peça ao usuário o valor do relógio de água de uma residência.
        //No dia 1º do mês e no dia 30º do mesmo mês.
        //Depois mostre quantos litros foram consumidos e a média por dia. 
        //Considere 30 dias.
        double valor1;
        double valor30;
        double total = 0;
        double media = 0;

        System.out.println("Informe o valor do relógio de água no 1º dia do mês: ");
        valor1 = s.nextDouble();
        System.out.println("Informe o valor do relógio de água no 30º dia do mês: ");
        valor30 = s.nextDouble();
        total = valor30 - valor1;
        media = total / 30;
        System.out.println("Quantidade total de litros de água consumidos: " + total);
        System.out.println("Média de litros de água consumidos por dia: " + media);

    }

    public static void exercicio4() {

        Scanner s = new Scanner(System.in);

        //Faça um programa que peça ao usuário um número inteiro qualquer.
        //Se ele for maior que 10 e menor que 100, calcule a potência dele elevado a 2. 
        //Se ele for maior que 100 ou menor que 10, exiba a raiz quadrada do valor.
        //Exiba os valores com 5 casas decimais.
        int numero;
        double resultado = 0;

        System.out.println("Informe um número inteiro: ");
        numero = s.nextInt();

        if (numero > 10 && numero < 100) {
            System.out.println("Potência elevado a 2: ");
            resultado = Math.pow(numero, 2);
        } else if (numero > 100 || numero < 10) {
            System.out.println("Raiz quadrada: ");
            resultado = Math.sqrt(numero);
        }

        System.out.printf("%.5f\n", resultado);

    }

    public static void exercicio5() {

        Scanner s = new Scanner(System.in);
        //Dado os três valores, A, B e C.
        //Verificar se eles podem ser os comprimentos dos lados de um triângulo
        //Se forem, verificar se compõem um triângulo equilátero, isósceles ou escaleno. 
        //Dados de Entrada: Três lados de um suposto triângulo A, B e C.
        //Dados de saída: mensagens: não compõem um triângulo, triângulo equilátero, triângulo isósceles, triângulo escaleno.

        int A;
        int B;
        int C;

        System.out.println("Informe tres números correspondentes aos lados de um triangulo: ");
        System.out.println("Lado A: ");
        A = s.nextInt();
        System.out.println("Lado B: ");
        B = s.nextInt();
        System.out.println("Lado C: ");
        C = s.nextInt();

        if (A < B + C && B < A + C && C < A + B) {
            System.out.println("É um triangulo!");
        } else {
            System.out.println("Não é um triangulo!");
        }

        if (A == B && B == C) {
            System.out.println("É um triangulo equilátero!");
        } else if (A == B || A == C || B == C) {
            System.out.println("É um triangulo isósceles!");
        } else {
            System.out.println("É um triangulo escaleno!");
        }
    }

    public static void exercicio6() {

        Scanner s = new Scanner(System.in);

        // Tendo como dados de entrada a altura, o peso e o sexo de uma pessoa.
        // Construa um algoritmo que calcule seu peso ideal.
        // Usando as fórmulas exiba se a pessoa está abaixo, no peso ou acima do peso ideal.
        double altura;
        double peso;
        String genero;
        double peso_ideal;

        System.out.println("Forneça as seguintes informações: ");
        System.out.println("Gênero: ");
        genero = s.next();
        System.out.println("Altura: ");
        altura = s.nextDouble();
        System.out.println("Peso atual: ");
        peso = s.nextDouble();

        if (genero.equalsIgnoreCase("M")) { // masculino
            peso_ideal = (72.7 * altura) - 58;
        } else { // feminino
            peso_ideal = (62.1 * altura) - 44.7;
        }

        System.out.println("Peso ideal: " + peso_ideal);

        if (peso < peso_ideal) {
            System.out.println("Você está abaixo do peso ideal.");
        } else if (peso == peso_ideal) {
            System.out.println("Você está exatamente no peso ideal.");
        } else {
            System.out.println("Você está acima do peso ideal.");
        }
    }

    public static void exercicio7() {

        Scanner s = new Scanner(System.in);

        // Faça um algoritmo que leia o ano de nascimento de uma pessoa.
        // calcule e exiba se: ela já tem idade para votar (16 anos ou mais).
        // Se já tem idade para tirar habilitação (18 anos ou mais).
        // Ou se é menor de 16 anos “não pode nem votar nem tirar carteira”.
        int ano_atual;
        int ano_nascimento;

        System.out.println("Informe o ano atual em que estamos: ");
        ano_atual = s.nextInt();
        System.out.println("Informe o seu ano de nascimento: ");
        ano_nascimento = s.nextInt();
        System.out.println("Resultado se pode votar e tirar habilitação: ");

        if (ano_atual - ano_nascimento < 16) {
            System.out.println("Não pode votar e nem tirar habilitação!");
        } else if ((ano_atual - ano_nascimento >= 16) && (ano_atual - ano_nascimento < 18)) {
            System.out.println("Pode votar!");
        } else if (ano_atual - ano_nascimento >= 18) {
            System.out.println("Pode votar e tirar habilitação!");
        }
    }

    public static void exercicio8() {

        Scanner s = new Scanner(System.in);

        //Faça um algoritmo que, dada a idade de um nadador.
        //Mostre a qual classificação ele pertence conforme a tabela.
        int idade_nadador;

        System.out.println("Informe a idade do nadador");
        idade_nadador = s.nextInt();

        System.out.println("Resultado de qual classificação ele pertence:");

        if (idade_nadador < 5) {
            System.out.println("Inválido");
        } else {
            if (idade_nadador >= 5 && idade_nadador <= 7) {
                System.out.println("Infantil A");
            } else if (idade_nadador >= 8 && idade_nadador <= 10) {
                System.out.println("Infantil B");
            } else if (idade_nadador >= 11 && idade_nadador <= 13) {
                System.out.println("Juvenil A");
            } else if (idade_nadador >= 14 && idade_nadador <= 17) {
                System.out.println("Juvenil B");
            } else {
                System.out.println("Adulto");
            }
        }
    }

    public static void exercicio9() {

        Scanner s = new Scanner(System.in);

        //Construa um algoritmo que calcule a soma de números pares que o usuário informar enquanto ele não digitar zero.
        //O usuário pode informar qualquer número entre 0 e 100.
        //Mas só deve ser somado se ele for par. Encerrar o laço quando o usuário digitar 0.
        int numero;
        int soma = 0;

        System.out.println("Informe um número (digite 0 para sair): ");
        numero = s.nextInt();

        while (numero != 0) {
            System.out.println("Informe um número (digite 0 para sair): ");
            numero = s.nextInt();

            if (numero > 0 && numero <= 100) {
                if (numero % 2 == 0) {
                    soma += numero;
                    System.out.println("Número somado! ");
                } else {
                    System.out.println("Número não somado!");
                }
            } else if (numero != 0) {
                System.out.println("Número fora do padrão esperado (0 - 100).");
            }
            System.out.println("Resultado da soma dos valores pares é = " + soma);
        }
    }

    public static void exercicio10() {
        //Imagine uma brincadeira entre dois colegas onde um fornece um número e o outro deve adivinhar qual é.
        //Como dica, indique se o chute dado foi alto ou baixo em relação ao número escolhido. 
        //Pode sortear um número aleatório também. (repita)

        Random gerador = new Random();
        int numeroAleatorio = gerador.nextInt(10);
        int numeroAdvinhado;

        Scanner s = new Scanner(System.in);

        do {
            System.out.println("Digite um número para adivinhar: ");
            numeroAdvinhado = s.nextInt();

            if (numeroAdvinhado > numeroAleatorio) {
                System.out.println("O número é mais baixo.");
            }

            if (numeroAdvinhado < numeroAleatorio) {
                System.out.println("O número é mais alto.");
            }

        } while (numeroAdvinhado != numeroAleatorio);

        System.out.println("Voce adivinhou o número!");
    }

    public static void exercicio11() {

        Random gerador = new Random();
        Scanner s = new Scanner(System.in);

        //Crie um programa que fique pedindo ao usuário um número qualquer entre 10 e 29.
        //Depois sorteie um número qualquer (Randon) e compare os dois números.
        //Caso sejam iguais exiba a mensagem “PARABÉNS! Você acertou!”.
        //Caso contrário, exiba a mensagem “QUE PENA. Não foi desta vez. Tente novamente!”. 
        //Encerre o laço quando o usuário digitar 9.
        int numero_qualquer1;
        int numero_qualquer2 = gerador.nextInt(10, 29);

        do {
            System.out.println("Escolha um número qualquer entre 10 e 29: ");
            numero_qualquer1 = s.nextInt();

            if (numero_qualquer1 == numero_qualquer2) {
                System.out.println("PARABÉNS! Você acertou");
            }
            if (numero_qualquer1 != numero_qualquer2) {
                System.out.println("QUE PENA. Não foi desta vez. Tente novamente!");
            }
        } while (numero_qualquer1 != 9);

    }

    public static void exercicio12() {

        Scanner s = new Scanner(System.in);

        //Crie um laço de repetição que peça ao usuário 3 números inteiros.
        //Se ele deseja ordená-los em ordem crescente ou decrescente.
        //Exiba os números conforme a ordem selecionada. 
        int num1;
        int num2;
        int num3;
        String ordem;

        System.out.println("Informe 3 números inteiros: ");
        System.out.println("1° número: ");
        num1 = s.nextInt();
        System.out.println("2° número: ");
        num2 = s.nextInt();
        System.out.println("3° número: ");
        num3 = s.nextInt();

        System.out.println("Você deseja ordená-los em ordem crescente ou decrescente?");
        ordem = s.next();

        int[] numeros = {num1, num2, num3};

        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[i] > numeros[j]) {
                    int temp = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = temp;
                }
            }
        }

        if (ordem.equalsIgnoreCase("crescente")) {
            System.out.println("Números em ordem crescente:");
            for (int i = 0; i < numeros.length; i++) {
                System.out.print(numeros[i] + " ");
            }
        } else if (ordem.equalsIgnoreCase("decrescente")) {
            System.out.println("Números em ordem decrescente:");
            for (int i = numeros.length - 1; i >= 0; i--) {
                System.out.print(numeros[i] + " ");
            }
        } else {
            System.out.println("Opção inválida. Digite 'crescente' ou 'decrescente'.");
        }

    }

    public static void exercicio13() {

        Scanner s = new Scanner(System.in);

        //Solicite ao usuário uma palavra.
        //Use um laço “for” para percorrer a string e estruturas de decisão.
        //(if-else ou switch) para contar o número total de vogais (a, e, i, o, u).
        //E o número total de consoantes.
        //Ignore os espaços. 
        //Exiba o número de vogais e o número de consoantes que a palavra informada possui.
        System.out.println("Digite uma palavra: ");
        String palavra = s.nextLine();

        int vogais = 0;
        int consoantes = 0;

        for (int i = 0; i < palavra.length(); i++) {
            char c = Character.toLowerCase(palavra.charAt(i));

            if (c == ' ') {
                continue;
            }

            switch (c) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    vogais++;
                    break;
                default:
                    if (Character.isLetter(c)) {
                        consoantes++;
                    }
                    break;
            }
        }

        System.out.println("Número de vogais: " + vogais);
        System.out.println("Número de consoantes: " + consoantes);

    }

    public static void exercicio14() {

        Scanner s = new Scanner(System.in);

        //Crie um validador de senha que peça ao usuário uma senha a ser verificada.
        //O nome da pessoa, o sobrenome da pessoa e retorne o resultado da avaliação da senha.
        //(“Atende critérios” ou “Não atende Critérios”). Os critérios são:
        //A senha deve conter no mínimo 8 caracteres.
        //Pelo menos um dos caracteres deve ser ‘@’ ou ‘!’ ou ‘#’.
        //Primeiro caractere da senha não pode ser o primeiro caractere do nome nem do sobrenome.
        //Senha não pode conter o nome ou sobrenome inteiro da pessoa. 
        System.out.print("Digite seu nome: ");
        String nome = s.nextLine();

        System.out.print("Digite seu sobrenome: ");
        String sobrenome = s.nextLine();

        System.out.print("Digite sua senha: ");
        String senha = s.nextLine();

        boolean resultado = validarSenha(nome, sobrenome, senha);

        if (resultado) {
            System.out.println("Atende critérios");
        } else {
            System.out.println("Não atende critérios");
        }
    }

    static boolean validarSenha(String nome, String sobrenome, String senha) {

        if (senha.length() < 8) {
            return false;
        }

        if (!(senha.contains("@") || senha.contains("!") || senha.contains("#"))) {
            return false;
        }

        char primeiroSenha = senha.charAt(0);
        if (Character.toLowerCase(primeiroSenha) == Character.toLowerCase(nome.charAt(0))
                || Character.toLowerCase(primeiroSenha) == Character.toLowerCase(sobrenome.charAt(0))) {
            return false;
        }

        if (senha.toLowerCase().contains(nome.toLowerCase())
                || senha.toLowerCase().contains(sobrenome.toLowerCase())) {
            return false;
        }

        return true;
    }

    public static void exercicio15() {

        Scanner s = new Scanner(System.in);

        //Crie uma função chamada “cálculo”.
        //Com retorno double e que receba dois parâmetros double (num1 e num2).
        //Quando num1 for maior que num2, ela deve retornar a multiplicação dos dois. 
        //Quando o num1 for menor que num2, deve-se retornar a divisão entre os dois. 
        //Quando eles forem iguais, deve-se retornar a soma deles. 
        //No final, exiba qual a condição atendida e o resultado do cálculo. 
        double num1;
        double num2;

        System.out.print("Digite o primeiro número: ");
        num1 = s.nextDouble();

        System.out.print("Digite o segundo número: ");
        num2 = s.nextDouble();

        double resultado = calculo(num1, num2);

        if (num1 > num2) {
            System.out.println("Condição atendida: num1 é maior que num2");
        } else if (num1 < num2) {
            System.out.println("Condição atendida: num1 é menor que num2");
        } else {
            System.out.println("Condição atendida: num1 é igual a num2");
        }

        System.out.println("Resultado do cálculo: " + resultado);
    }

    static double calculo(double num1, double num2) {
        if (num1 > num2) {
            return num1 * num2;
        } else if (num1 < num2) {
            return num1 / num2;
        } else {
            return num1 + num2;
        }
    }
}