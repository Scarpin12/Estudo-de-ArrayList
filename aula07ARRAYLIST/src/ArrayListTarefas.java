import java.util.ArrayList;
import java.util.Collections;
public class ArrayListTarefas {
    public static void main(String[] args) {

        ArrayList<String> ListaDeTarefas = new ArrayList<String>();

        /// Criar um ArrayList<String> para armazenar tarefas.
        /// Adicionar algumas tarefas. <--|||  Exibir todas. <--
        /// Alterar uma tarefas <--  ||| Remover uma tarefa. <--
        /// Verificar se uma tarefa existe. <-- ||| Ordenar tarefas. <--
        /// Mostrar tamanho da lista. <-- ||| Percorrer usando for e for-each.

        System.out.println("==========================================");

        /// adicionar tarefas
        ListaDeTarefas.add("Organizar aa minha cama");
        ListaDeTarefas.add("estudar para cp's");
        ListaDeTarefas.add("ir para o trabalho ");
        ListaDeTarefas.add("acordar cedo para o trabalho");

        System.out.println("==========================================");

        /// visualizar tarefas
        System.out.println("essas são as minhas tarefas: " + ListaDeTarefas);

        System.out.println("==========================================");

        /// alterar tarefa
        ListaDeTarefas.set(2,"lavar a louça");
        System.out.println("alterei uma tarefa " + ListaDeTarefas);

        System.out.println("==========================================");

        /// removendo uma tarefa
        ListaDeTarefas.remove(0);
        System.out.println("item removido: " + ListaDeTarefas);

        System.out.println("==========================================");

        /// verificando se a tarefa existe ou não checando na lista

        System.out.println("essa tarefa existe?");   System.out.println(ListaDeTarefas.contains("estudar para cp's") ? "sim" : "não \n");
        System.out.println("essa tarefa existe?");  System.out.println(ListaDeTarefas.contains("mijar no ap b 7 L74") ? "sim" : "não \n");

        System.out.println("==========================================");

        Collections.sort(ListaDeTarefas);
        System.out.println(ListaDeTarefas);

        System.out.println("==========================================");

        System.out.println(ListaDeTarefas.size());

        System.out.println("==========================================");

        for(int i=0; i<ListaDeTarefas.size(); i ++){
            System.out.printf("%d - %S \n", i + 1, ListaDeTarefas.get(i));
        }

        System.out.println("==========================================");
        int i = 0;
        for(String tarefas : ListaDeTarefas){
            System.out.printf("%d - %S \n", i + 1, tarefas);
            i++;
        }













    }
}
