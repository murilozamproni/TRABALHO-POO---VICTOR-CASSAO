package Application;

import Entities.Aluguel;
import Entities.CadastroCliente;
import Entities.CadastroFrota;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class progam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<CadastroCliente> clientes = new ArrayList<>();
        List<CadastroFrota> frota = new ArrayList<>();
        List<Aluguel> alugueisAtivos = new ArrayList<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int opcao = 0;

        while (opcao != 7) {
            System.out.println("\n--- SISTEMA DE LOCADORA ---");
            System.out.println("1 - CADASTRAR CLIENTE");
            System.out.println("2 - CADASTRAR FROTA");
            System.out.println("3 - VERIFICAR FROTA DISPONÍVEL");
            System.out.println("4 - REALIZAR ALUGUEL");
            System.out.println("5 - FINALIZAR ALUGUEL");
            System.out.println("6 - HISTÓRICO DO CLIENTE");
            System.out.println("7 - SAIR");
            System.out.print("ESCOLHA UMA OPÇÃO: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Data de Nascimento (dd/MM/yyyy): ");
                    String dataNasc = sc.nextLine();
                    System.out.print("Celular: ");
                    String celular = sc.nextLine();
                    clientes.add(new CadastroCliente(nome, cpf, dataNasc, celular));
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Valor da Diária: ");
                    double valorDiaria = sc.nextDouble();
                    System.out.print("É carro premium? (true/false): ");
                    boolean premium = sc.nextBoolean();
                    frota.add(new CadastroFrota(marca, modelo, ano, placa, false, valorDiaria, premium));
                    System.out.println("Veículo cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.println("\n--- VEÍCULOS DISPONÍVEIS ---");
                    for (CadastroFrota f : frota) {
                        if (!f.getAlugado()) {
                            System.out.println(f);
                        }
                    }
                    break;

                case 4:
                    System.out.print("CPF do Cliente: ");
                    String cpfBusca = sc.nextLine();
                    CadastroCliente clienteEncontrado = null;
                    for (CadastroCliente c : clientes) {
                        if (c.getCpf().equals(cpfBusca)) {
                            clienteEncontrado = c;
                            break;
                        }
                    }

                    if (clienteEncontrado == null) {
                        System.out.println("Cliente não encontrado.");
                        break;
                    }

                    System.out.print("Placa do Veículo: ");
                    String placaBusca = sc.nextLine();
                    CadastroFrota veiculoEncontrado = null;
                    for (CadastroFrota f : frota) {
                        if (f.getPlaca().equals(placaBusca) && !f.getAlugado()) {
                            veiculoEncontrado = f;
                            break;
                        }
                    }

                    if (veiculoEncontrado == null) {
                        System.out.println("Veículo não encontrado ou já está alugado.");
                        break;
                    }

                    System.out.print("Data de Início (dd/MM/yyyy): ");
                    LocalDate dataInicio = LocalDate.parse(sc.nextLine(), fmt);
                    System.out.print("Data de Término Previsto (dd/MM/yyyy): ");
                    LocalDate dataPrevista = LocalDate.parse(sc.nextLine(), fmt);

                    Aluguel novoAluguel = new Aluguel(veiculoEncontrado, clienteEncontrado, dataInicio, dataPrevista);
                    alugueisAtivos.add(novoAluguel);
                    clienteEncontrado.adicionarHistorico(novoAluguel);
                    System.out.println("Aluguel realizado com sucesso!");
                    break;

                case 5:
                    System.out.print("Placa do Veículo para devolução: ");
                    String placaDevolucao = sc.nextLine();
                    Aluguel aluguelFinalizar = null;

                    for (Aluguel a : alugueisAtivos) {
                        if (a.getCarro().getPlaca().equals(placaDevolucao) && a.getCarro().getAlugado()) {
                            aluguelFinalizar = a;
                            break;
                        }
                    }

                    if (aluguelFinalizar == null) {
                        System.out.println("Nenhum aluguel ativo encontrado para esta placa.");
                        break;
                    }

                    System.out.print("Data de Término Real (dd/MM/yyyy): ");
                    LocalDate dataReal = LocalDate.parse(sc.nextLine(), fmt);
                    System.out.print("Desconto em reais (R$): ");
                    double desconto = sc.nextDouble();

                    aluguelFinalizar.finalizarAluguel(dataReal, desconto);
                    System.out.println("Aluguel finalizado!");
                    System.out.println(aluguelFinalizar);
                    break;

                case 6:
                    System.out.print("CPF do Cliente: ");
                    String cpfHist = sc.nextLine();
                    for (CadastroCliente c : clientes) {
                        if (c.getCpf().equals(cpfHist)) {
                            System.out.println("\nHistórico de " + c.getNome() + ":");
                            for (Aluguel a : c.getHistorico()) {
                                System.out.println(a);
                            }
                        }
                    }
                    break;
            }
        }
        sc.close();
    }
}