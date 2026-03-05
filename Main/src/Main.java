import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        String nomeCliente;
        String email;
        Date dataAniversario;
        int quantidade;
        String nomeProduto;
        Double precoProduto;
        SimpleDateFormat sdfAniversario = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfPedido = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

//      ===== CLIENTE =====
        System.out.println("===== CLIENTE =====");
        System.out.println("Entre com os dados do cliente: ");
        System.out.println();
        System.out.print("Nome: ");
        nomeCliente = scanner.nextLine();

        System.out.print("E-mail: ");
        email = scanner.nextLine();

        System.out.print("Data de Aniversário (dd/mm/yyyy): ");
        String dataAniversarioStr = scanner.nextLine();
        dataAniversario = sdfAniversario.parse(dataAniversarioStr);
        System.out.println();

        Cliente cliente = new Cliente(nomeCliente, email, dataAniversario);

//      ===== PEDIDO =====
        System.out.println("===== PEDIDO =====");
        System.out.print("Quantos produtos será adicionado: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        System.out.println("Entre com os dados do pedido: ");

        System.out.print("Status (PAGAMENTO_PENDENTE / PROCESSANDO / ENVIADO / ENTREGUE): ");
        String entrada = scanner.nextLine().trim().toUpperCase();
        StatusPedido status = StatusPedido.valueOf(entrada);

        Date horaPedido = new Date();
        Pedido pedido = new Pedido(horaPedido, status);

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Entre com o " + (i + 1) + "° pedido:");
            System.out.print("Nome do produto: ");
            nomeProduto = scanner.nextLine();

            System.out.print("Preço do produto: ");
            precoProduto = scanner.nextDouble();

            System.out.print("Quantidade: ");
            quantidade = scanner.nextInt();

            ItemPedido item = new ItemPedido(quantidade, precoProduto, new Produto(nomeProduto, precoProduto));
            pedido.adicionarItem(item);

            scanner.nextLine();
        }

        System.out.println();
        System.out.println("Resumo do pedido: ");
        System.out.println("Hora do pedido: " + sdfPedido.format(horaPedido));
        System.out.println("Status do pedido: " + status);
        System.out.println();
        System.out.println(cliente);
        System.out.println();
        System.out.println("Resumo dos pedidos: ");
        System.out.println(pedido);

        scanner.close();
    }
}