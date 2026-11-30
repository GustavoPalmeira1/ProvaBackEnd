package aplicativos;

import java.io.IOException;
import java.util.Scanner;
import classes.Pessoa;
import classes.Piloto;
import classes.Aeronave;

public class AppPilotos {
    public static void main(String[] args) throws InterruptedException, IOException {
        final int MAX_ELEMENTOS = 10;
        int opcao, qtdCadastrados = 0;
        Pessoa[] pilotos = new Pessoa[MAX_ELEMENTOS];
        Scanner in = new Scanner(System.in);

        do {
            System.out.println("\n****\nMENU\n****\n");
            System.out.println("1 - Cadastrar piloto");
            System.out.println("2 - Listar pilotos cadastrados");
            System.out.println("3 - Localizar piloto pelo CPF");
            System.out.println("4 - Cadastrar aeronave");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = in.nextInt();
            in.nextLine(); // Tira o ENTER que ficou na entrada na instrução anterior

            if (opcao == 1) {
                // Se não tem mais espaço no vetor, saio do cadastro
                if (qtdCadastrados == MAX_ELEMENTOS) {
                    System.out.println("\nNão há espaço para cadastrar novos pilotos.");
                    voltarMenu(in);
                    continue;
                } else {
                    System.out.println("\nCadastro de piloto");

                    System.out.println("Digite o nome do piloto: ");
                    String nome = in.nextLine();
                    System.out.println("Digite o CPF do piloto (formato: 000.000.000-00): ");
                    String cpf = in.nextLine();
                    if (!cpf.matches("\\d{3}[.]{1}\\d{3}[.]{1}\\d{3}[-]{1}\\d{2}")) {
                        System.out.println("CPF inválido. Cadastro cancelado.");
                        voltarMenu(in);
                        continue;
                    }
                    System.out.println("Digite o número da veja do piloto: ");
                    String veja = in.nextLine();
                    pilotos[qtdCadastrados] = new Piloto(nome, cpf, veja);
                    qtdCadastrados++;
                }

                // Cadastre seu piloto aqui

                System.out.println("\nPiloto cadastrado com sucesso.");
                voltarMenu(in);
            } else if (opcao == 2) {
                // Se não tem ninguém cadastrado no vetor, caio fora
                if (qtdCadastrados == 0) {
                    System.out.println("\nNão há pilotos cadastrados para exibir.");
                    voltarMenu(in);
                    continue;
                } else {
                    System.out.println("\nPilotos cadastrados:");

                    for (Pessoa piloto : pilotos) {
                        if (piloto instanceof Piloto) {
                            Piloto p = (Piloto) piloto;
                            p.exibirDados();
                        }
                    }
                }

                // Exiba os pilotos aqui

                voltarMenu(in);
            } else if (opcao == 3) {

                boolean encontrado = false;
                Pessoa pilotoEncontrado = null;

                if (qtdCadastrados == 0) {
                    System.out.println("\nSem pilotos, não há como localizar pelo CPF");
                    voltarMenu(in);
                    continue;
                } else {
                    do {
                        System.out.println("\nDigite o CPF do piloto a ser localizado (formato: 000.000.000-00): ");
                        String cpfBusca = in.nextLine();

                        for (Pessoa piloto : pilotos) {
                            if (piloto != null && piloto.procurarCpf(cpfBusca)) {
                                encontrado = true;
                                
                                pilotoEncontrado = piloto;
                                continue;
                            }
                        }

                        if(encontrado){
                            System.out.println("Piloto encontrado com sucesso.");
                            System.out.println("Nome: " + pilotoEncontrado.getNome());
                            System.out.println("CPF: " + pilotoEncontrado.getCpf());
                            System.out.println("Veja: " + ((Piloto) pilotoEncontrado).getVeja());
                        }else{
                            System.out.println("Piloto não encontrado.");
                        }

                        System.out.println("Digite ENTER para voltar");
                        in.nextLine();


                    } while (!encontrado);
                }

            } else if (opcao == 4) {
                // Se não tem ninguém cadastrado no vetor, caio fora
                if (qtdCadastrados == 0) {
                    System.out.println("\nSem pilotos, não há como cadastrar uma aeronave");
                    voltarMenu(in);
                    continue;
                }else{
                    System.out.println("\nCadastro de aeronave");
                    System.out.println("Digite o modelo da aeronave: ");
                    String modelo = in.nextLine();
                    System.out.println("Digite o número de série da aeronave: ");
                    String numeroSerie = in.nextLine();
                    System.out.println("Digite o CPF do piloto que irá pilotar a aeronave (formato: 000.000.000-00): ");
                    String cpfBusca = in.nextLine();
                    for (Pessoa piloto : pilotos) {
                        if (piloto != null &&  piloto.procurarCpf(cpfBusca)) {
                            Aeronave aeronave = new Aeronave();
                            aeronave.setModelo(modelo);
                            aeronave.setNumeroSerie(numeroSerie);
                            ((Piloto) piloto).cadastrarAeronave(aeronave);
                        }
                    }
                }
                // Solicite ao usuário o piloto
                // Crie a aeronave vinculando-a ao piloto
                System.out.println("\nAeronave cadastrada com sucesso.");
                voltarMenu(in);
            } else if (opcao != 0) {
                System.out.println("\nOpção inválida!");
            }
        } while (opcao != 0);

        System.out.println("Fim do programa!");

        in.close();
    }

    private static void voltarMenu(Scanner in) throws InterruptedException, IOException {
        System.out.println("\nPressione ENTER para voltar ao menu.");
        in.nextLine();

        // Limpa toda a tela, deixando novamente apenas o menu
        if (System.getProperty("os.name").contains("Windows"))
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        else
            System.out.print("\033[H\033[2J");

        System.out.flush();
    }
}