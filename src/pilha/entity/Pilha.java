package pilha.entity;

//Classe entidade que realizará os metodos para as funções do sistema
public class Pilha {
    //Atributos da classe entidade, lista que possui o tipo objeto e o contador da lista
    private Object[] pilha;
    private int contadorTopo = 0;

    //Construtor onde recebe a variavel tamanho para definir o tamanho da lista
    public Pilha(int tamanho){
        //Definir o tamanho da lista
        pilha = new Object[tamanho];
    }

    //Função que retorna os elementos dentro da lista
    public Object[] getPilha() {
        return pilha;
    }

    //Função que adiciona um valor a lista pilha
    public void adicionarEmpilharLista(Object obj){
        //Validação que verifica se a lista está cheia ou não
        //Se estiver cheia o sistema pede para retirar um valor de dentro da lista
        //Se não estiver cheia ela adicionara um valor a lista
        if(!pilhaCheia()) {

            //Parametro que adiciona um elemento a posi~ção da lista e a posição é definida pelo contador
            pilha[contadorTopo] = obj;
            contadorTopo++;

            System.out.println(String.format("Objeto %s foi adicionado", obj));
            System.out.println();
        }
        else{
            System.out.println("A lista está cheia, remova um valor!");
        }

    }

    //Função que tem como objetivo retirar um valor da lista
    public void desempilharLista(){
        //Parametro que verifica se a lista está vazia ou não
        //Se a lista estiver vazia ele exibirá uma mensagem informando que a lista está vazia
        //Se não estiver ele removerá o ultimo elemento adicionado pelo metodo pilha
        if(!pilhaVazia()){

        //O contador diminuirá a contagem em 1 e atribuirá o valor nulo a posição que o usuario desejar remover
        contadorTopo--;
        System.out.println(String.format("O objeto %s foi desempilhado", pilha[contadorTopo]));
        pilha[contadorTopo] = null;
    }
        else{
            System.out.println("A lista está vazia adicione algo!");
        }
    }

    //Função que mostra os valores da lista
    public void mostrarPilha(){
            for (int x = 0; x < pilha.length; x++) {
                if(pilha[x] != null){
                    System.out.println(pilha[x]);
                }
            }
    }

    //Função que verifica se a lista está vazia
    private boolean pilhaVazia(){
        //Ela verifica se o contador da lista for igual a 0,siginifca que nenhum elemento foi adicionado
        //Este return ele apenas retorna o boolen, se o contadorTopo for igual a 0 então é true
        return contadorTopo == 0;
    }

    //Função que verifica se a lista está cheia
    private boolean pilhaCheia(){
        //Ela verifica se o contador da lista é igual a quantidade de elementos dentro da lista
        //Se for verdadeiro então significa que a lista está cheia.
        return contadorTopo == pilha.length;
    }
}
