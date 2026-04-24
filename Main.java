import java.util.Scanner;
import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String texto = "\n:::::SISTEMA DE Despesas:::::\n" +
                "1 - Adicionar despesa\n" +
                "2 - Listar despesa\n" +
                "3 - calcular total\n" +
                "4 - calcular total por categoria\n" +
                "5- Excluir despesa\n"+
                "0 - Sair\n";

        Scanner ler = new Scanner(System.in);
        DespesasService dService = new DespesasService();
        System.out.println(texto);
        String escolha = ler.nextLine();

        while (!escolha.equals("0")) {
            switch (escolha) {
                case "1":
                    System.out.println("\n:::::CADASTRADO DE DESPESA:::::");
                    System.out.print("\nDigite o id da despesa: ");
                    int id = ler.nextInt();
                    ler.nextLine();
                    System.out.print("\ndigite uma descrição: ");
                    String descricao = ler.nextLine();
                    System.out.print("\ndigite o valor da despesa: ");
                    String valor = ler.nextLine();
                    System.out.print("\ndigite o codigo da categoria ALIMENTACAO(1), TRANSPORTE(2), LAZER(3), SAUDE(4), EDUCACAO(5): ");
                    int tipo = ler.nextInt();
                    ler.nextLine();
                    System.out.println(dService.adicionar(id, descricao, valor, tipo));
                    break;

                case "2":
                    System.out.println("\n:::::DESPESAS CADASTRADOS:::::\n");
                    List<Despesas> despesas = dService.listar();
                    if (!despesas.isEmpty()) {
                        for (Despesas d : despesas) {
                            System.out.println(
                                    "-Id: " + d.getId()+ " descrição: " + d.getDescricao() + " valor: " + d.getValor() + " tipo: " + d.getTipo() + "\n");
                        }
                    } else {
                        System.out.println("\nNenhum usuário cadastrado\n");
                    }

                    break;

                case "3":
                    System.out.println("\n:::::CALCULO TOTAL:::::");
                    BigDecimal total = dService.gastoTotal();
                    System.out.println("Gasto total: "+total);
                    break;

                case "4":
                    System.out.println("\n:::::CALCULO POR CATEGORIA:::::");
                    System.out.print("\ndigite o codigo da categoria ALIMENTACAO(1), TRANSPORTE(2), LAZER(3), SAUDE(4), EDUCACAO(5): ");
                    int categoria = ler.nextInt();
                    ler.nextLine();
                    BigDecimal totalCategoria = dService.gastoCategoria(categoria);
                    System.out.println("Valor: "+totalCategoria);
                    break;
                
                case "5":
                    System.out.println("\n:::::EXCLUIR DESPESA:::::");
                    System.out.print("\nDigite o id da despesa: ");
                    int excluir = ler.nextInt();
                    ler.nextLine();
                    System.out.println(dService.deletar(excluir));
                    break;

                default:
                    System.out.println("\nOpção não encontrada\n");
                    break;
            }
            System.out.println(texto);
            escolha = ler.nextLine();
        }

        ler.close();
        System.out.println(":::::FIM DO PROGRAMA:::::");
    }

}