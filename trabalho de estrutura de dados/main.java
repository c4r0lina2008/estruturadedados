import java.util.Scanner;

class Node {
    int valor;
    Node proximo;

    Node(int valor) {
        this.valor = valor;
        this.proximo = null;
    }
}

class FilaEncadeada {
    private Node inicio;
    private Node fim;

    public FilaEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    public void enfileirar(int valor) {
        Node novoNo = new Node(valor);
        if (fim != null) {
            fim.proximo = novoNo;
        }
        fim = novoNo;
        if (inicio == null) {
            inicio = novoNo;
        }
        System.out.println("Enfileirado: " + valor);
    }

    public Integer desenfileirar() {
        if (inicio == null) {
            System.out.println("A fila está vazia, não há o que remover.");
            return null;
        }
        int valor = inicio.valor;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        System.out.println("Desenfileirado: " + valor);
        return valor;
    }

    public Integer primeiro() {
        if (inicio == null) {
            System.out.println("A fila está vazia.");
            return null;
        }
        System.out.println("Primeiro da fila: " + inicio.valor);
        return inicio.valor;
    }

    public void exibir() {
        if (inicio == null) {
            System.out.println("A fila está vazia.");
            return;
        }
        Node atual = inicio;
        System.out.print("Fila: ");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) {
                System.out.print(" <- ");
            }
            atual = atual.proximo;
        }
        System.out.println();
    }
}

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaEncadeada fila = new FilaEncadeada();
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Enfileirar");
            System.out.println("2. Desenfileirar");
            System.out.println("3. Exibir o primeiro");
            System.out.println("4. Exibir a fila");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para enfileirar: ");
                    int valor = scanner.nextInt();
                    fila.enfileirar(valor);
                    break;

                case 2:
                    fila.desenfileirar();
                    break;

                case 3:
                    fila.primeiro();
                    break;

                case 4:
                    fila.exibir();
                    break;

                case 5:
                    System.out.println("Encerrando o programa.");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 5);

        scanner.close();
    }
}
