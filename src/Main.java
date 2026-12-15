import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Main{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        Bibliotecario bibliotecario = new Bibliotecario("Tia beth", "BB-00");
        List<Membro> membros= new ArrayList<>();
        membros.add(new Aluno("Luiz Filipe", "AL-01", true, "Engenharia de software"));
        membros.add(new Professor("Orlando", "PF-01",true, "Projeto de Bloco"));
        membros.add(new Funcionario("Zé", "FC-01", true, "Secretaria"));
       
        Livro livro = new Livro("Programaçao", "Esteve", "978-0132350884");
        new Exemplar("E01", "bom", true, livro);
        new Exemplar("E02", "excelente", true, livro);
        List<Emprestimo> emprestimos = new ArrayList<>();
        List<Reserva> reservas = new ArrayList<>();

        int opcao = 10000;
        while (opcao!=0){

            System.out.println("=======================================");
            System.out.println("Bem vindo ao meu Sistema de Gestão de Biblioteca");

            System.out.println("\n1 - Consultar Disponibilidade do Livro");
            System.out.println("2 - Realizar Emprestimo");
            System.out.println("3 - Registrar uma devolução");
            System.out.println("4 - Registrar Reserva de um livro");
            System.out.println("0 - SAIR DO PROGRAMA");
            System.out.println("");
            

            try{
                opcao = Integer.parseInt(scanner.nextLine().trim());
                switch(opcao){
                    case 1:
                        System.out.println(livro);
                        System.out.println("Exemplar disponivel: " + livro.possuiExemplarDisponivel());
                        

                        for(Exemplar exemplar : livro.getExemplares()){
                            System.out.println("Exemplar: " + exemplar);
                        }
                        break;

                    case 2:
                        System.out.println("Quem esta pegando o livro emprestado? (0-Aluno/1-Professor/2-Funcionario): ");
                        int indiceMembro = Integer.parseInt(scanner.nextLine().trim());
                        if (indiceMembro < 0 || indiceMembro >= membros.size()) {
                            throw new IllegalArgumentException("Membro invalido! Escolha 0,1,2");
                        }

                        Membro membroEmprestimo = membros.get(indiceMembro);
                        Exemplar exemplarLivre = livro.buscarExemplarDisponivel();
                        
                        if(exemplarLivre == null){
                            throw new IllegalArgumentException("Nenhum exemplar disponivel para emprestimo");
                        }

                        Emprestimo novoEmprestimo = bibliotecario.realizarEmprestimo(membroEmprestimo, exemplarLivre);
                        emprestimos.add(novoEmprestimo);
                        System.out.println("Emprestimo verificado e realizado");
                        System.out.println(novoEmprestimo);

                        break;
                    case 3:
                        if(emprestimos.isEmpty()){
                            System.out.println("Sem emprestimos registrados ainda");
                            break;
                        }

                        Emprestimo ultimo = emprestimos.get(emprestimos.size() - 1);
                        if(!ultimo.isAtivo()){
                            System.out.println("esse emprestimo ja foi devolvido");
                            break;
                        }
                        System.out.print("Dias de atraso (0 se devolveu no prazo):");
                        
                        
                        int diasAtraso = Integer.parseInt(scanner.nextLine().trim());
                        LocalDate dataDev = diasAtraso > 0 ? ultimo.getDataPrevistaDevolucao().plusDays(diasAtraso): LocalDate.now();

                        Multa multa = bibliotecario.realizarDevolucao(ultimo, dataDev);
                        System.out.println("Devolução registrada em " + dataDev + ".");
                        if (multa != null) {
                            System.out.println(" multa: " + multa);
                        } else {
                            System.out.println("Devolução no prazo: sem multa");
                        }
                        break;

                    case 4:
                        Membro membroReserva = membros.get(0);

                        Reserva reserva = bibliotecario.registrarReserva(membroReserva, livro);
                        reservas.add(reserva);

                        System.out.println("Reserva foi registrada com sucesso");
                        System.out.println("Reserva " + reserva);
                        break;


                    case 0:
                        System.out.println("Saindo do sistema.......");
                        break;
                    default:
                        System.out.println("Essa opção ainda não existe,escolha outra opção");
                        break;
                        
                }
            }catch (NumberFormatException e) {
                System.out.println("Erro: digite um numero valido");
            }
            catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Alugma coisa deu errado!!!" + e.getMessage());
            }
        }
            scanner.close();
    }
}