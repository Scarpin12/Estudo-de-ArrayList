import java.util.ArrayList;

public class ArrayListCar {

    public static void main(String[] args) {
        ArrayList<String> Carros = new ArrayList<>();
        /// imprimindoo listas vazias
        System.out.println(Carros);
        /// adicionando valores a lista
        Carros.add("chevette");
        Carros.add("vectra");
        Carros.add("royalle");
        Carros.add("GolBolinha");

        System.out.println(Carros);

        //acessar elemento especifico

        System.out.println("Carros: " + Carros.get(3));
        System.out.println("Carros: " + Carros.get(2));

        ///aterar algo na lista

        //Carros.set(2, "caravan");
        System.out.printf("Carros: ", Carros.set(2, "CARAVAN"));
        System.out.println(Carros);

        Carros.set(0, "Jetta");
        System.out.println(Carros);

        /// remover itens da lista

        Carros.remove(0);
        System.out.println(Carros);

        /// apagar lista completa
        //Carros.clear();
        //System.out.println(Carros);

        /// obter tamanho de lista == lenhtgh
        System.out.println("Tamanho da Lista = " + Carros.size());

        System.out.println("==========================================");

        /// percorer Lista em for e for it
        //para percorer sempre i menor que a lista por conta do 0

        for (int i = 0; i < Carros.size(); i++) {
            System.out.printf("%d - %S \n", i + 1, Carros.get(i));
        }
        System.out.println("==========================================");
        /// agora comm for it lista mais padrão
        int i = 0;
        for(String carro : Carros){
            System.out.printf("%d - %S \n", i + 1, carro);
            i++;
        }

        System.out.println("==========================================");

        /// obter indice de um elementoo especiffico
        // VAI TRAZER O PRIMEIRO QUE ENCONTRAR SE TIVER REPETIÇÕES NA LISTA
        // se voce buscar na lista e não tiver vai trazer -1 porque não existe valor negativo em arraylist: possibilidades de fazer ifs pra logicas atravezs desse -1
        System.out.println("Indice: " + Carros.indexOf("vectra"));

            if(Carros.indexOf("Santaé") == -1){
                System.out.println( "veiculo não encontrado na lista");
            }
        System.out.println("==========================================");

        ///manipulação de dados
        ///verriffica ocorrencias de um ellemento especifico
        System.out.println("cóntem: " + (Carros.contains("Hb20") ? "sim" : "não"));
        System.out.println( "veiculo não encontrado na lista");
        System.out.println("cóntem: " + (Carros.contains("vectra") ? "sim" : "não"));
        System.out.println( "veiculo  encontrado na lista");
        //possivel utilizar operador ternario com esse dad
        // var teste? verdadeiro : false

        System.out.println("==========================================");





    }
}