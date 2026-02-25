//Biblioteca da classe Scanner
import java.util.Scanner;
//Conexão entre a classe pricipal e a classe entidade
import ExcluireInserir.entity.ExcluireInserir;

public class EstruturaListaExcluireInserir {

    public static void main(String[] args){
        //Objeto do tipo da classe Scanner que recebe os valores digitados pelo usuario
        Scanner sc = new Scanner(System.in);

        //Parametro que pergunta ao usuario qual o tamanho da lista que ele quer e variavel que recebe o valor digitado pelo usuario
        System.out.println("Digite o tamanho da lista: ");
        int tamanho = sc.nextInt();

        //Objeto istanciado do tipo da classe entidade que define o tamanho da lista atribuindo o valor da variavel tamanho a variavel da classe entidade
        ExcluireInserir excluirInserirObjeto = new ExcluireInserir(tamanho);

        //Quebra de linha
        System.out.println();

        //Metodo que puxa a função de decisão
        decidir(excluirInserirObjeto, sc, tamanho);

    }

    //Função que adiciona os valores digitados pelo usuario a lista da classe entidade
    public static void adicionarLista(ExcluireInserir excluirInserirObjeto, Scanner sc, int tamanho){

        //Estrutura de repetição que possui os parametros de atribuir cada valor digitado pelo usuario a lista
        for(int x = 0; x < tamanho; x++){

            //Estrutura condicional que verifica se a posição da lista está nula
            if(excluirInserirObjeto.getListaInserirExcluir()[x] == null) {
                //Parametro que pergunta ao usuario qual valor quer colocar na posição e como é do tipo Objeto então pode ser qualquer valor
                System.out.println("Digite um valor para colocar na posição ");
                Object obj = sc.next();

                //Mensagem que mostra ao usuario que o objeto foi colocado na posição com sucesso
                System.out.println(String.format("O objeto %s foi colocado na posição ", obj));

                //Quebra de linha
                System.out.println();

                //Objeto instanciado que puxa a função de adicionar a lista da classe entidade
                excluirInserirObjeto.adicionarALista(obj, x);
            }
        }

        //Quebra de linha
        System.out.println();
    }

    //Função que exclui o valor digitado pelo usuario pelo index
    public static void excluirPeloIndex(ExcluireInserir excluirInserirObjeto, Scanner sc){
        //Objeto instanciado que puxa a função de mostrar a lista ao usuario, para que ele veja todos os valores digitados com seus index correspondente
        excluirInserirObjeto.mostrarLista();

        //Parametro que recebe o valor do digitado pelo usuario e verifica a posição para excluir o valor
        System.out.println("\nDigite o numero do objeto que você quer excluir: ");
        int excluir = sc.nextInt();

        //Quebra de linha
        System.out.println();

        //Objeto instanciado que puxa a função de excluir e recebe o valor digitado pelo usuario -1, pois os valores de posições da lista sempre começam de 0
        excluirInserirObjeto.excluirIndex(excluir - 1);

    }

    //Função que exclui os valores digitados pelo usuario pelo objeto
    public static void excluirPeloObjeto(ExcluireInserir excluirInserirObjeto, Scanner sc){
        //Objeto instanciado que puxa a função de mostrar a lista ao usuario, para que ele veja todos os valores digitados com seus index correspondente
        excluirInserirObjeto.mostrarLista();

        //Quebra de linha
        System.out.println();

        //Parametro que recebe o nome do objeto deigitado pelo usuario e o atribui a variavel obj
        System.out.println("Digite qual o nome do item que você quer remover: ");
        Object obj = sc.next();

        //Quebra de linha
        System.out.println();

        //Objeto instanciado que puxa a função de excluir o objeto pelo nome e recebe a variavel obj para realizar a operação
       excluirInserirObjeto.excluirObjeto(obj);

    }

    //Função que mostra ao usuario opções para definir o que ele deseja realizar com a lista
    public static void decidir(ExcluireInserir excluirInserirObjeto, Scanner sc, int tamanho){
        //Mensagem que mostra as opções ao usuario e possui uma variavel para recebe o valor digitado pelo usuario
        System.out.println("Qual operação você quer realizar? 1-- adicionar, 2--Ver lista, 3--Excluir Objeto pelo index, 4--Excluir pelo objeto, 5--Excluir Todos,6--Sair");
        int decidir = sc.nextInt();

        //Estrutura condicional que recebe o valor digitado pelo usuario e verifica qual operação ele quer realizar
        switch(decidir){
            case 1:
                //Caso ele escolha 1, ele ira para o metodo que puxa a função adicionar um elemento a lista
                adicionarLista(excluirInserirObjeto, sc, tamanho);
                //Metodo com o proprio nome da função que retorna para verificar qual outra operação ele o usuario deseja realizar
                decidir(excluirInserirObjeto, sc, tamanho);
                break;
            case 2:
                //Caso ele escolha 2, ele puxa o Objeto instanciado que puxa a função mostrar lista
                excluirInserirObjeto.mostrarLista();
                //Quebra de linha
                System.out.println();
                //Metodo com o proprio nome da função que retorna para verificar qual outra operação ele o usuario deseja realizar
                decidir(excluirInserirObjeto, sc, tamanho);
                break;
            case 3:
                //Caso ele escolha 3, ele ira para o metodo que puxa a função de excluir o objeto pelo index
                excluirPeloIndex(excluirInserirObjeto, sc);
                //Quebra de linha
                System.out.println();
                //Metodo com o proprio nome da função que retorna para verificar qual outra operação ele o usuario deseja realizar
                decidir(excluirInserirObjeto, sc, tamanho);
            case 4:
                //Caso ele escolha 4, ele ira para o metodo que puxa a função de excluir o valor pelo nome do objeto
                excluirPeloObjeto(excluirInserirObjeto, sc);
                //Metodo com o proprio nome da função que retorna para verificar qual outra operação ele o usuario deseja realizar
                decidir(excluirInserirObjeto, sc, tamanho);
                break;
            case 5:
                //Caso escolha 5, ele puxara o objeto instanciado que puxa a função de excluir todos os valores dentro da lista
                excluirInserirObjeto.excluirTodos();
                //Quebra de linha
                System.out.println();
                //Metodo com o proprio nome da função que retorna para verificar qual outra operação ele o usuario deseja realizar
                decidir(excluirInserirObjeto, sc, tamanho);
                break;
            case 6:
                //Caso escolha 6, ele encerrara o sistema
                System.exit(0);
                break;
            default:
                //Caso o valor digitado não seja valido ele exibira a seguinte mensagem e retorna para a função decidir novamente
                System.out.println("Digite um valor valido!!");
                decidir(excluirInserirObjeto, sc, tamanho);
                break;
        }
    }
}
