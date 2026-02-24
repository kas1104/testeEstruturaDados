import java.util.Scanner;
import pilha.entity.Pilha;

public class EstruturaPilha {
    public static void main(String[] args){
        //Objeto da classe Scanner instanciado
        Scanner sc = new Scanner(System.in);

        //Parametro que pergunta ao usuario o tamanho da lista que ele quer
        System.out.println("Digite o tamanho da lista: ");
        //Variavel que recebe o valor digitado pelo usuario
        int tamanhoLista = sc.nextInt();

        //Objeto da classe entidade Pilha instanciado e que atribui o valor digitado pelo usuario a variavel da classe entidade
        Pilha pilhaObjeto = new Pilha(tamanhoLista);

        //Metodo que adiciona um valor a Lista
        adicionarLista(pilhaObjeto, sc, tamanhoLista);

        //Quebra de linha
        System.out.println();

        //Metodo que pergunta ao usuario qual operação quer fazer com a lista
        decidir(pilhaObjeto, sc, tamanhoLista);

        sc.close();
   }

    //Função que faz com o usurio adicione um valor a lista
   public static void adicionarLista(Pilha pilhaObjeto, Scanner sc, int tamanhoLista){

        //Estrutura de repetição que pergunta ao usuario qual valor quer colocar na lista
       //E a contagem começa da posição 0 até a quantidade de elementos dentro da lista
           for (int x = 0; x < pilhaObjeto.getPilha().length; x++) {

               //Estrutura de condição que verifica se algum dos valores dentro da lista é nulo, se for ele pergunta ao usuario qual valor le quer colocar na lista
               //Caso não ele avisa ao usuario que todas as posições da lista estão cheias
                if(pilhaObjeto.getPilha()[x] == null){
               System.out.println("Escreva qualquer coisa, para compor a lista: ");
               Object obj = sc.next();

               pilhaObjeto.adicionarEmpilharLista(obj);
           }
       }
   }
    //Função que pergunta ao usuario qual operação eele quer realizar com a lista que foi criada
   public static void decidir(Pilha pilhaObjeto, Scanner sc, int tamanhoLista){

        //Parametro que pergunta ao usuario qual das operações ele quer realizar
       System.out.println("Deseja ver a lista ou desempilhar? 1--Ver lista, 2--Desempilhar, 3--Adicionar a lista ou 4--Encerrar o sistema");
       int decidir = sc.nextInt();

       //Estrutura condicional que exibe a função que o usuario escolheu
       switch(decidir){
           case 1:
               //Objeto instanciado que puxa o metodo mostrar a lista na classe entidade
               pilhaObjeto.mostrarPilha();
               //main(new String[0]);
               decidir(pilhaObjeto, sc, tamanhoLista);
               break;
           case 2:
               //Objeto instanciado que puxa o metodo desempilharLista da classe entidade, para remover um elemento da lista
               pilhaObjeto.desempilharLista();
               //main(new String[0]);
               decidir(pilhaObjeto, sc, tamanhoLista);
               break;
           case 3:
               //Metodo que puxa a função adicionar a lista caso o usuario tenha removido um elemento da lista e queira adicionar um novo
               adicionarLista(pilhaObjeto, sc, tamanhoLista);
               decidir(pilhaObjeto, sc, tamanhoLista);
               break;
           case 4:
               System.exit(0);
               break;
           default:
               System.out.println("Digite um valor valido!");
               decidir(pilhaObjeto, sc, tamanhoLista);
               break;
       }
   }
}
