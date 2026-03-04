import com.entity.Hospede;

import java.util.Scanner;

public class Main {

    private static Hospede[] hospedes = new Hospede[50];

    private static int Contador = 0;

    public static void main(String[] args) {
        //-cadastrar reservas
        //-listar hospedes
        //-buscar reserva por nome do hospede
        //-ordenar reservas pelo número de dias(ordem decrescente)

        //Armazenamento
        //	-utilizar vetor fixo para reservas (capacidade de 10 reservas)
        //	-controlar a quantidade de reservas com um contador
        //	-caso ja tenha atingido o limite, informar que está cheio

        Menu();
    }
    public static void Menu() {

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
        }while(opcao != 0);

        input.close();
    }
    public static void Cadastro(){
        Scanner input = new Scanner(System.in);
        String nome;
        int tipoQuarto;
        int dias;
        double valorTotal;
        int confirmar;

        if (Contador >= hospedes.length) {
            System.out.println("Estamos lotados no momento, por favor tente novamente mais tarde!");

            return;
        }

        Hospede hospede = new Hospede();

        do {
            System.out.println("Digite seu nome: ");
            hospede.setNome(input.next());
            System.out.println("Qual quarto você gostaria de adquirir?");
            System.out.println("1- Standard");
            System.out.println("2- Luxo");
            System.out.println("3- Presidencial");

            hospede.setTipoQuarto(input.nextInt());
            tipoQuarto = hospede.getTipoQuarto();
        }while(tipoQuarto > 3 || tipoQuarto < 1);

        if (tipoQuarto == 1){
            System.out.println("Quantos dias você deseja?");
            System.out.println("Valor da diaria R$ 57,80");
            hospede.setDias(input.nextInt());
            dias = hospede.getDias();

            hospede.setValorTotal(dias * 57.80);
            valorTotal = hospede.getValorTotal();
            System.out.println("o valor total ficou : " + valorTotal);
        }
        else if (tipoQuarto == 2){
            System.out.println("Quantos dias você deseja?");
            System.out.println("Valor da diaria R$ 137,97");
            hospede.setDias(input.nextInt());
            dias = hospede.getDias();

            hospede.setValorTotal(dias * 137.97);
            valorTotal = hospede.getValorTotal();
            System.out.println("o valor total ficou : " + valorTotal);
        }
        else{
            System.out.println("Quantos dias você deseja?");
            System.out.println("Valor da diaria R$ 348,70");
            hospede.setDias(input.nextInt());
            dias = hospede.getDias();

            hospede.setValorTotal(dias * 348.70);
            valorTotal = hospede.getValorTotal();
            System.out.println("o valor total ficou : " + valorTotal);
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
                break;
            } else if (confirmar == 2){
                System.out.println("Tudo bem, muito obrigado por utilizar nosso serviço!");
                break;
            }
        }while(true);


    }
    public static void Listagem(){
        //Listagem
        //	-listar todos os hóspedes cadastrados, exibindo: nome, tipo do quarto, dias, valor total

        if(Contador == 0){
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        for(int i = 0; i < Contador; i++){
            System.out.println("Hospede " + (i + 1) + ":");
            System.out.println(hospedes[i].getNome());
            if (hospedes[i].getTipoQuarto() == 1){
                System.out.println("Standard");
            }
            else if (hospedes[i].getTipoQuarto() == 2){
                System.out.println("Luxo");
            }
            else{
                System.out.println("Presidencial");
            }
            System.out.println(hospedes[i].getDias());
            System.out.println(hospedes[i].getValorTotal());
        }
    }
    public static void Busca(){
        //Busca
        //	-buscar por parte do nome do hóspede(sem diferenciar maiusculas e minusculas)
    }
    public static void Ordenacao(){
        //ordenação
        //	-ordenar o vetor de reservas com base na quantidade de dias (decrescente)
    }
}