//Biblioteca Scanner
import java.util.Scanner;

//Conexão com a classe entidade
import fila.entity.Fila;

public class EstruturaFila {
    public static void main(String[] args){
        //Objeto da biblioteca Scanner instanciado
        Scanner sc = new Scanner(System.in);

        //Mensagem que pergunta ao usuario quantos elementos dentro da lista ele quer colocar
        System.out.println("Digite um numero: ");
        int tamanho = sc.nextInt();

        //Objeto da classe entidade fila sendo instanciado
        Fila filaObjeto = new Fila(tamanho);

        //Metodo que puxa a função de decidir o que o usuario quer fazer com a lista
        decidir(filaObjeto, sc, tamanho);

    }

    //Função que pergunta ao usuario quais elementos ele quer adicionar na lista
    public static void adicionarLista(Fila filaObjeto, Scanner sc, int tamanho){
        //Estrutura de repetição que pergunta ao usuario qual elemento ele quer compor a lista
        //O contador x ele começa a partir do numero de elementos dentro da lista e vai até o tamanho definido pelo usuario
        //E se dá por conta da que como o metodo fila(FIFO-first in--first out) é necessario adicionar o elemento na ultima posição, ja que ela estará vazia,
        //E o contador iniciando nessa posição impede que ele repita da primeira posição e apenas adicione na posição onde não há um elemento
        for(int x = filaObjeto.getQuantidadeListaFila(); x < tamanho; x++){
            System.out.println("Digite um valor para compor a lista: ");
            Object obj = sc.next();

            //Objeto instaciado que puxa a função adicionar a lista
            filaObjeto.adicionarEmfileirar(obj);
        }
    }

    //Função que pergunta ao usuario o qual operação ele deseja realizar
    public static void decidir(Fila filaObjeto, Scanner sc, int tamanho){
        System.out.println("Digite o que você quer fazer na lista? 1-- ver lista, 2--Remover elemento da lista, 3-- Adicionar á lista, 4--Encerrar Sistema ");
        int decidir = sc.nextInt();

        //Estrutura de condição que exibe a operação escolhida pelo usuario
        switch(decidir){
            case 1:
                //Objeto instanciado que puxa a função monstrar fila na classe entidade
                filaObjeto.mostrarFila();
                //metodo que retorna a propria função de decisão para apos a realização da operação ele já pergunte ao usuario o que deseja fazer
                decidir(filaObjeto, sc, tamanho);
                break;
            case 2:
                //Objeto instanciado que puxa a função de desemfileirar ou remover um elemento da lista,no metodo FIFO sempre o primeiro elemento
                filaObjeto.desenfileirar();
                //metodo que retorna a propria função de decisão para apos a realização da operação ele já pergunte ao usuario o que deseja fazer
                decidir(filaObjeto, sc, tamanho);
                break;
            case 3:
                //Metodo que puxa a função de adicionar um elemento a lista
                adicionarLista(filaObjeto, sc, tamanho);
                //metodo que retorna a propria função de decisão para apos a realização da operação ele já pergunte ao usuario o que deseja fazer
                decidir(filaObjeto, sc, tamanho);
                break;
            case 4:
                //Parametro que encerra o sistema
                System.exit(0);
                break;
            default:
                System.out.println("Digite um valor valido!");
                //metodo que retorna a propria função de decisão para apos a realização da operação ele já pergunte ao usuario o que deseja fazer
                decidir(filaObjeto, sc, tamanho);
                break;
        }
    }
}
