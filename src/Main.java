package src;
import java.util.Scanner;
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
            System.out.println("3 - Visualizar o resumo de membros,empresitmos e reservas...");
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
                        System.out.println("opção em desenvolvimento, escolha outra opção:");
                        break;
                    
                    case 0:
                        System.out.println("Saindo do sistema.......");
                        break;
                    default:
                        System.out.println("Essa opção ainda não existe,escolha outra opção");
                        break;
                        
                }



        }
    }
}