package ExcluireInserir.entity;

public class ExcluireInserir {

    //Atributos da classe entidade
    private Object[] listaInserirExcluir;
    private int contadorInserirExcluir = 0;

    //Construtor que instancia a lista e define o tamanho
    public ExcluireInserir(int tamanho){
        listaInserirExcluir = new Object[tamanho];

    }
    //Função que retorna os valores da lista
    public Object[] getListaInserirExcluir() {
        return listaInserirExcluir;
    }

    //Função que adiciona os valores a lista
    public void adicionarALista(Object obj, int index){
        //Estrutura condicional que verifica se o indice é valido ou não
        if(indiceDisponivel(index)) {
            //Se o indice for valido ele executa a seguinte verificação.
            //Estrutura condiciona que verifica se o valor nas posições dentro da lista estão nulas, isso possibilita que o usuário posso adicionar outros elements,
            //Após a exclusão de outros elementos existentes sem a necessidade de mostrar ao usuário o caminho percorrido até chegar na posição nula
            if (listaInserirExcluir[index] == null) {

                //Parâmetro que atribuiu um valor do tipo Objeto a lista e possui o contador para acessar outra posição da lista
                listaInserirExcluir[index] = obj;
                contadorInserirExcluir++;

                //Mensagem que avisa ao usuário que o objeto foi adicionado a lista com sucesso
                System.out.println(String.format("O objeto %s foi adicionado á lista.", obj));

                //Quebra de linha
                System.out.println();
            }
        }
        //Se o indice não for valido, ele mostra uma mensagem avisando que o indice não é valido
        else {
            System.out.println("O índice que você colocou não está disponível!");
        }
    }

    //Função que exibe os valores dentro da lista
    public void mostrarLista(){
        //Estrutura de repetição que acessa cada uma das posições dentro da lista para exibir todos os valores dentro dela
        for(int x = 0; x < listaInserirExcluir.length; x++){
            System.out.println((x+1) + "-- [" + listaInserirExcluir[x] + "]\n");
        }
    }

    //Função que exclui um valor pelo indice da posição do objeto dentro da lista
    public void excluirIndex(int index) {
            //Ao invés de tornar vazio a posição dentro da lista, ela atribui o valor null
            listaInserirExcluir[index] = null;
            //E após a operação ele diminui em um ao contador para que o contador ele volte sempre uma posição e não exceda o número de posições dentro da lista e para evitar exceções com arrayOutFounds
            contadorInserirExcluir--;

            System.out.println(String.format("O elemento %d foi excluído da lista", index + 1));

    }

    //Função que possui a função de excluir os elementos pelo nome do objeto
    public void excluirObjeto(Object obj){

        //Estrutura de repetição que verifica todas as posições da lista
        for(int x = 0; x < listaInserirExcluir.length; x++){
            //Estrutura condicional que verifica se a posição da lista não esta nula e se ela possui o nome do Objeto da lista ou o valor do objeto(Em casos de valores inteiros, double e char)
            if(listaInserirExcluir[x] != null && listaInserirExcluir[x].toString().toLowerCase().contains(obj.toString().toLowerCase()) || listaInserirExcluir[x] == obj){

                //Caso possua ele atribui o valor nulo
                listaInserirExcluir[x] = null;

                //Parâmetro que exibe a mensagem de que foi apagado com sucesso
                System.out.println("O objeto foi apagado");

                //Parâmetro que interrompe o processo de loop caso ache o nome do Objeto
                break;
            }

            //Senão achar o nome do valor, ele exibirá uma mensagem afirmando que o elemento não existe dentro da lista depois de verificar todas as posições da lista
            else{
                if(listaInserirExcluir[x] == null && x == listaInserirExcluir.length - 1 ){
                System.out.println("O elemento não existe na lista!");
                }
            }
        }

    }

    //Função que exclui todos os elementos dentro da lista e atribui o valor nulo a todas as posições
    public void excluirTodos(){
        for(int x = 0; x < listaInserirExcluir.length; x++){
            listaInserirExcluir[x] = null;
        }
    }

    //Função que retorna os objetos dentro da lista
    public Object getObjetoLista(Object obj){
        for(int x = 0; x < listaInserirExcluir.length; x++){
            if(listaInserirExcluir[x] != null && listaInserirExcluir[x] == obj){
                return listaInserirExcluir[x];
            }
        }

        System.out.println("O elemento não existe na lista!!");
        return null;
    }

    //Função de validação que verifica se o indice está disponível ou não e por ser booleano o retorno da função é verdadeiro ou falso e não um cálculo
    private boolean indiceDisponivel(int index){
        //Se o indice for valido e a posição dentro do indice for nulo ele será validado
        return indiceValido(index) && listaInserirExcluir[index] == null;
    }

    //Função de validação que verifica se o indice colocado pelo usuário é valido ou não e por ser booleano o retorno da função é verdadeiro ou falso e não um cálculo
    private boolean indiceValido(int index){
        //Se o indice for maior ou igual a 0 e for menor que o número de elementos dentro da lista ele será Validado
        return index >= 0 && index < listaInserirExcluir.length;
    }

    //Função de validação que verifica se o indice está em uso ou não e por ser booleano o retorno da função é verdadeiro ou falso e não um cálculo
    private boolean indiceEmUso(int index){
        //Se o indice for valido e a posição dentro do indice não for nulo ele será validado
        return indiceValido(index) && listaInserirExcluir[index] != null;
    }

    //Função de validação o que verifica se a lista está vazia e por ser booleano o retorno da função é verdadeiro ou falso e não um cálculo
    private boolean listaVazia(){
        //Caso o contador esteja em 0 significa que a lista não possui nenhum valor
        return contadorInserirExcluir == 0;
    }
}