import java.util.Random;

class No {
    int valor;
    No proximo;

    No(int valor) {
        this.valor = valor;
        this.proximo = null;
    }
}

class Pilha {
    private No topo;

    public Pilha() {
        topo = null;
    }

    public void empilhar(int valor) {
        No novo = new No(valor);
        novo.proximo = topo;
        topo = novo;
    }

    public int desempilhar() {
        if (estaVazia()) return -1;
        int valor = topo.valor;
        topo = topo.proximo;
        return valor;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        No atual = topo;
        while (atual != null) {
            sb.append(atual.valor).append("\n");
            atual = atual.proximo;
        }
        return sb.toString();
    }
}

public class PilhasAleatorias {

    public static void main(String[] args) {
        Random random = new Random();
        Pilha pilha1 = new Pilha();
        Pilha pilha2 = new Pilha();
        Pilha pilha3 = new Pilha();

        for (int i = 0; i < 100; i++) {
            int numero = random.nextInt(9) + 1;
            if (numero >= 1 && numero <= 3) pilha1.empilhar(numero);
            else if (numero >= 4 && numero <= 6) pilha2.empilhar(numero);
            else pilha3.empilhar(numero);
        }

        System.out.println("=== FASE 1: PILHAS INICIAIS ===");
        imprimirPilhas(pilha1, pilha2, pilha3);

        System.out.println("\n=== FASE 2: TRANSFERÊNCIAS ===");

        for (int i = 0; i < 100; i++) {
            int sorteio = random.nextInt(3) + 1;

            if (pilha1.estaVazia() || pilha2.estaVazia() || pilha3.estaVazia()) {
                System.out.println("\nO programa foi encerrado porque uma das pilhas está vazia.");
                imprimirPilhas(pilha1, pilha2, pilha3);
                return;
            }

            int valor1, valor2;

            switch (sorteio) {
                case 1:
                    valor1 = pilha2.desempilhar();
                    valor2 = pilha3.desempilhar();
                    System.out.println("\nEmpilhando os números " + valor1 + " e " + valor2 + " na pilha 1");
                    pilha1.empilhar(valor2);
                    pilha1.empilhar(valor1);
                    break;
                case 2:
                    valor1 = pilha1.desempilhar();
                    valor2 = pilha3.desempilhar();
                    System.out.println("\nEmpilhando os números " + valor1 + " e " + valor2 + " na pilha 2");
                    pilha2.empilhar(valor2);
                    pilha2.empilhar(valor1);
                    break;
                case 3:
                    valor1 = pilha1.desempilhar();
                    valor2 = pilha2.desempilhar();
                    System.out.println("\nEmpilhando os números " + valor1 + " e " + valor2 + " na pilha 3");
                    pilha3.empilhar(valor2);
                    pilha3.empilhar(valor1);
                    break;
            }
        }

        System.out.println("\nO programa foi encerrado porque atingiu o total de 100 sorteios.");
        imprimirPilhas(pilha1, pilha2, pilha3);
    }

    public static void imprimirPilhas(Pilha p1, Pilha p2, Pilha p3) {
        System.out.println("\nPilha 1:\n" + p1);
        System.out.println("Pilha 2:\n" + p2);
        System.out.println("Pilha 3:\n" + p3);
    }
}
