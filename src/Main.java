import com.entity.Hospede;

import java.util.Scanner;

public class Main {

    private static Hospede[] hospedes = new Hospede[10];

    private static int Contador = 0;

    public static void main(String[] args) throws Exception {
        Menu();
    }
    public static void Menu() throws Exception {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("Seja bem-vindo ao Hotel EBAC");
            System.out.println("Escolha uma das opções abaixo para continuar:");
            System.out.println("1- Nova reserva");
            System.out.println("2- Listar reservas");
            System.out.println("3- Buscar reserva");
            System.out.println("4- Ordenar reserva por quantidade de dias");
            System.out.println("5 - Sair do programa");

            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    Cadastro();
                    break;
                case 2:
                    Listagem();
                    break;
                case 3:
                    Busca();
                    break;
                case 4:
                    Ordenacao();
                    break;
                case 5:
                    System.out.println("Saindo do sistema");
                    break;
                    default:
                        System.out.println("opção invalida! tente novamente");
            }
        }while(opcao != 5);

        input.close();
    }
    public static void Cadastro() throws Exception {
        Scanner input = new Scanner(System.in);
        String nome;
        int tipoQuarto;
        int dias;
        double valorTotal;
        int confirmar;

        if (Contador >= hospedes.length) {
            System.out.println("Estamos lotados no momento, por favor tente novamente mais tarde!");
            System.out.println("---------------------------");
            return;
        }

        Hospede hospede = new Hospede();

        do {
            System.out.println("Digite seu nome: ");
            hospede.setNome(input.next());
            System.out.println("---------------------------");
            System.out.println("Qual quarto você gostaria de adquirir?");
            System.out.println("1- Standard");
            System.out.println("2- Luxo");
            System.out.println("3- Presidencial");

            hospede.setTipoQuarto(input.nextInt());
            System.out.println("---------------------------");
            tipoQuarto = hospede.getTipoQuarto();
        }while(tipoQuarto > 3 || tipoQuarto < 1);

        if (tipoQuarto == 1){
            System.out.println("Quantos dias você deseja?");
            System.out.println("Valor da diaria R$ 57,80");
            hospede.setDias(input.nextInt());
            dias = hospede.getDias();
            System.out.println("---------------------------");
            hospede.setValorTotal(dias * 57.80);
            valorTotal = hospede.getValorTotal();
            System.out.println("o valor total ficou : " + valorTotal);
            System.out.println("---------------------------");
        }
        else if (tipoQuarto == 2){
            System.out.println("Quantos dias você deseja?");
            System.out.println("Valor da diaria R$ 137,97");
            hospede.setDias(input.nextInt());
            dias = hospede.getDias();
            System.out.println("---------------------------");
            hospede.setValorTotal(dias * 137.97);
            valorTotal = hospede.getValorTotal();
            System.out.println("o valor total ficou : " + valorTotal);
            System.out.println("---------------------------");
        }
        else{
            System.out.println("Quantos dias você deseja?");
            System.out.println("Valor da diaria R$ 348,70");
            hospede.setDias(input.nextInt());
            dias = hospede.getDias();
            System.out.println("---------------------------");
            hospede.setValorTotal(dias * 348.70);
            valorTotal = hospede.getValorTotal();
            System.out.println("o valor total ficou : " + valorTotal);
            System.out.println("---------------------------");
        }

        do {
            System.out.println("Você confirma sua reserva?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");
            confirmar = input.nextInt();
            if (confirmar == 1){
                hospedes[Contador] = hospede;
                Contador++;
                System.out.println("Parabéns sua reserva foi realizada com sucesso!");
                System.out.println("---------------------------");
                break;
            } else if (confirmar == 2){
                System.out.println("Tudo bem, muito obrigado por utilizar nosso serviço!");
                System.out.println("---------------------------");
                break;
            }
        }while(true);
    }
    public static void Listagem(){
        if(Contador == 0){
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        for(int i = 0; i < Contador; i++){
            System.out.println("Hospede " + (i + 1) + ":");
            System.out.println(hospedes[i].getNome());
            if (hospedes[i].getTipoQuarto() == 1){
                System.out.println("Tipo do quarto: Standard");
            }
            else if (hospedes[i].getTipoQuarto() == 2){
                System.out.println("Tipo do quarto: Luxo");
            }
            else{
                System.out.println("Tipo do quarto: Presidencial");
            }
            System.out.println("Dias: " + hospedes[i].getDias());
            System.out.println("Valor total: " + hospedes[i].getValorTotal());

            System.out.println("------------------");
        }
    }
    public static void Busca(){
        Scanner input = new Scanner(System.in);
        String nome;
        boolean encontrado = false;

        System.out.println("Digite o nome do hóspede: ");
        nome = input.nextLine();

        System.out.println("---------------------------");

        for (int i = 0; i <= Contador; i++){
            if (hospedes[i].getNome().equals(nome)){
                System.out.println("Hospede " + (i+1) + ": ");
                System.out.println(hospedes[i].getNome());
                if (hospedes[i].getTipoQuarto() == 1){
                    System.out.println("Tipo do quarto: Standard");
                }
                else if (hospedes[i].getTipoQuarto() == 2){
                    System.out.println("Tipo do quarto: Luxo");
                }
                else{
                    System.out.println("Tipo do quarto: Presidencial");
                }
                System.out.println("Dias: " + hospedes[i].getDias());
                System.out.println("Valor total: " + hospedes[i].getValorTotal());
                System.out.println("---------------------------");
                encontrado = true;
                break;
            }
        }
        if (!encontrado){
            System.out.println("Nenhum hospede com esse nome foi encontrado");
        }
    }
    public static void Ordenacao(){
        for (int i = 0; i < hospedes.length - 1; i++) {
            for (int j = 0; j < hospedes.length - 1 - i; j++) {
                if (hospedes[j] == null || hospedes[j + 1] == null) {
                    continue;
                }
                if (hospedes[j].getDias() < hospedes[j + 1].getDias()) {
                    Hospede temp = hospedes[j];
                    hospedes[j] = hospedes[j + 1];
                    hospedes[j + 1] = temp;
                }
            }

        }
        Listagem();
    }
}