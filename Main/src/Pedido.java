import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Pedido {

    private Date data;
    private StatusPedido status;
    private List<ItemPedido> items = new ArrayList<>();
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Pedido() {}

    public Pedido(Date data, StatusPedido status) {
        this.data = data;
        this.status = status;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public List<ItemPedido> getItems() {
        return items;
    }

    public void adicionarItem(ItemPedido item) {
        items.add(item);
    }

    public void removerItem(ItemPedido item) {
        items.remove(item);
    }

    public Double total() {
        double soma = 0.0;
        for (ItemPedido c : items) {
            soma += c.subTotal();
        }
        return soma;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Data do pedido: ").append(sdf.format(data)).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("Item: \n");

        for (ItemPedido c : items) {
            sb.append(c.getProduto().getNome());
            sb.append(", R$ ");
            sb.append(String.format("%.2f", c.getPreco()));
            sb.append(", Quantidade: ");
            sb.append(c.getQuantidade());
            sb.append(", Subtotal: R$ ");
            sb.append(String.format("%.2f", c.subTotal()));
            sb.append("\n");
        }

        sb.append("Total: R$ ").append(String.format("%.2f", total()));

        return sb.toString();
    }
}
