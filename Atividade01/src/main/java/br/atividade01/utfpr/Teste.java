package br.atividade01.utfpr;


import br.atividade01.utfpr.entity.Carro;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;
        Carro carro0 = new Carro();
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();
        Carro carro3 = new Carro();
        Carro carro4 = new Carro();
        List<Carro> carros = new ArrayList<>();

        // Atribuindo valores diretamente pelo código

        carro0.setCor("Branco");
        carro0.setMarca("Volkswagen");
        carro0.setModelo("Polo Hatch");
        carro0.getMotor().setPotencia(150);
        carro0.getMotor().setQtdPist(4);
        carro0.setPlaca("ABC1A23");
        carro0.setQtdRodas(4);
        carro0.setVelocMax(200);
        carros.add(carro0);

        carro1.setCor("Vermelho");
        carro1.setMarca("Chevrolet");
        carro1.setModelo("Tracker SUV compacto");
        carro1.getMotor().setPotencia(116);
        carro1.getMotor().setQtdPist(3);
        carro1.setPlaca("ABC2B34");
        carro1.setQtdRodas(4);
        carro1.setVelocMax(180);
        carros.add(carro1);

        carro2.setCor("Cinza");
        carro2.setMarca("Fiat");
        carro2.setModelo("Ducato Van");
        carro2.getMotor().setPotencia(127);
        carro2.getMotor().setQtdPist(4);
        carro2.setPlaca("ABC3C45");
        carro2.setQtdRodas(4);
        carro2.setVelocMax(150);
        carros.add(carro2);

        carro3.setCor("Preto");
        carro3.setMarca("Renault");
        carro3.setModelo("Duster SUV compacto");
        carro3.getMotor().setPotencia(170);
        carro3.getMotor().setQtdPist(4);
        carro3.setPlaca("ABC4D56");
        carro3.setQtdRodas(4);
        carro3.setVelocMax(190);
        carros.add(carro3);

        carro4.setCor("Azul");
        carro4.setMarca("Mercedes");
        carro4.setModelo("Sprinter Van");
        carro4.getMotor().setPotencia(190);
        carro4.getMotor().setQtdPist(6);
        carro4.setPlaca("ABC5E67");
        carro4.setQtdRodas(4);
        carro4.setVelocMax(170);
        carros.add(carro4);

        // Atribuindo n valores e armazenando-os em um ArrayList através de um loop com menu

        do {
            System.out.println("*-----------------------*");
            System.out.println("|           Menu        |");
            System.out.println("| 1 - Cadastrar veiculo |");
            System.out.println("| 2 -       Sair        |");
            System.out.println("*-----------------------*");
            op = sc.nextInt();

            switch (op){
                case 1:
                    Carro carro = new Carro();

                    System.out.println("Digite a Marca do veiculo: ");
                    carro.setMarca(sc.next());

                    System.out.println("Digite a Cor do veiculo: ");
                    carro.setCor(sc.next());

                    System.out.println("Digite o Modelo do veiculo: ");
                    carro.setModelo(sc.next());

                    System.out.println("Digite a Potencia do veiculo: ");
                    carro.getMotor().setPotencia(sc.nextInt());

                    System.out.println("Digite os Pistoes do veiculo: ");
                    carro.getMotor().setQtdPist(sc.nextInt());

                    System.out.println("Digite a Placa do veiculo: ");
                    carro.setPlaca(sc.next());

                    System.out.println("Digite o Numero de Rodas do veiculo: ");
                    carro.setQtdRodas(sc.nextInt());

                    System.out.println("Digite a Velocidade Maxima do veiculo: ");
                    carro.setVelocMax(sc.nextFloat());

                    carros.add(carro);

                    break;

                case 2:
                    System.out.println("Saindo....");
                    break;

                default:
                    System.out.println("Opção inválida!");
          }
        } while (op != 2 );

        // Impressão dos dados atribuídos diretamente no código e no loop (a partir da 6ª posição do ArrayList)

        for (int i = 0; i < carros.size(); i++) {
            System.out.println("*-------------------------*");
            System.out.println("| Carro: 0" + (i+1));
            System.out.println("| Marca: " + carros.get(i).getMarca());
            System.out.println("| Cor: " + carros.get(i).getCor());
            System.out.println("| Modelo: " + carros.get(i).getModelo());
            System.out.println("| potencia: " + carros.get(i).getMotor().getPotencia());
            System.out.println("| pistoes: " + carros.get(i).getMotor().getQtdPist());
            System.out.println("| placa: " + carros.get(i).getPlaca());
            System.out.println("| rodas: " + carros.get(i).getQtdRodas());
            System.out.println("| velocmax: " + carros.get(i).getVelocMax());
        }
        System.out.println("*-------------------------*");
    }
}