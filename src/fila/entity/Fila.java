package fila.entity;

public class Fila {
    //Atributos da classe entidade
    private Object[] listaFila;
    private int contadorFilaInicio = 0;
    private int contadorFilaFim = 0;

    //Construtor que recebe um valor da classe principal e define o tamanho da lista
    public Fila(int tamanho){
        listaFila = new Object[tamanho];
    }

    //Metodo que possui a função de adicionar um elemento a lista
    public void adicionarEmfileirar(Object obj){
        //Estrutura Condicional que verifica se a lista não está cheia
        if(!listaFilaCheia()){
            //Se a lista não estiver cheia ela fará outra verificação na qual sse todos os as posições da lista foram completados ele moverá os objetos de posição
            if(contadorFilaFim == listaFila.length) {
                moverObjeto();
            }
            //Parametro que adiciona o obj digitado pelo usuario a uma posição na lista
            listaFila[contadorFilaFim] =obj;
            contadorFilaFim++;
        }
        //Se a lista estiver cheia ele imprimirá esta mensagem
        else{
            System.out.println("A fila está cheia é exclua um elemento!");
        }
    }

    //Metodo que possui a função de desenfileirar os elementos da lista
    //Pelo metodo FIFO o primeiro elemento adicionado é sempre o primeiro a sair
    public void desenfileirar(){
        //Estrutura condicional que verifica se a lista está vazia ou não
        if(!listaFilaVazia()){
            //Se a lista não estiver vazia ela atribui o valor nulo ,ao objeto que estiver no topo
        System.out.println(String.format("O objeto %s foi tirado da lista", listaFila[contadorFilaInicio]));
        listaFila[contadorFilaInicio] = null;
        contadorFilaInicio++;
        }
        //Caso a fila esteja vazia ela imprime está mensagem
        else{
            System.out.println("A fila está vazia, adicione objetos antes de remover");
        }
    }

    //Metodo que possui a função de mostrar a lista
    public void mostrarFila(){
        //Estrutura condicional que verifica se a lista está vazia ou não
        if(!listaFilaVazia()) {
            //Estrutura condicional que mostrar os elementos dentro da listaFila
            for (int x = contadorFilaInicio; x < contadorFilaFim; x++) {
                System.out.println("[" + listaFila[x] + "]");
            }
        }
        //Mensagem que mostra ao usuario que a lista está vazia
        else{
            System.out.println("A fila está vazia!");
        }
    }

    //Metodo que tem a função de mover os objetos de sua posição para outra
    //No caso do FIFO sempre mover os ultimos objetos para o topo
    public void moverObjeto(){
        //Variavel index serve com um contador
        int index = 0;

        //Estrutura de repetição na qual o contador x começa com o valor do contador inicio e vai até o contador fim
        //Para que cada uma das posições sejam movidas sempre do ultimo para o primeiro, a fim de evitar repetições desnecessarias e problemas
        for(int x = contadorFilaInicio; x < contadorFilaFim; x++){
            listaFila[index] = listaFila[x];
            index++;
        }

        //O contador Fila inicio reseta o valor para 0, para que ele não fique com um valor maior que o contador Fim para evitar erros
        contadorFilaInicio = 0;
        //E o contador Fim fica com o valor do index que se refere a quantidade de vezes em que houve a repetição
        contadorFilaFim = index;
        //Metodo que limpa os objetos removidos a fim de facilitar a limpeza da memoria
        limparObjetos(index);
    }

    //Metodo que faz a limpeza dos dados removidos pelo usuario
    private void limparObjetos(int index){
        //Estrutura de repetição do While que executa o parametro de adicionar o valor nulo a cada posição que o usuario tiver removida
        do{
            //Ele ira realizar o parametro de atribuir a cada posição do index o valor nulo
            listaFila[index] = null;
            index++;

            //Enquanto o index for menor que numero de elementos existentes dentro da lista
        }while(index < listaFila.length);
    }

    //Função que verifica se a lista está cheia ou não
    public boolean listaFilaCheia(){
        //Ela verifica se o valor da quantidade da lista é a mesma quantidade dos elementos dentro da lista
        return getQuantidadeListaFila() == listaFila.length;
    }

    //Metodo que verifica se a lista está vazia ou não
    public boolean listaFilaVazia(){
        //Para verificar se a lista está vazia o contador do inico tem que ser igual ao contador do Fim,
        return contadorFilaInicio == contadorFilaFim;
    }

    //Metodo que retorna a quantidade de elementos dentro da lista
    public int getQuantidadeListaFila() {
        //A quantidade total da lista para realizar a movimentção dos objetos dentro da lista se dá pelo calculo do contadorFim menos contador inicio
        return contadorFilaFim - contadorFilaInicio;
    }

}
