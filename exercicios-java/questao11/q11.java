import javax.swing.JOptionPane;

public class q11 {
    public static void main(String[] args) {
        double custo = Double.parseDouble(JOptionPane.showInputDialog("Preço de custo do produto:"));
        double percentual = Double
                .parseDouble(JOptionPane.showInputDialog("Percentual de acréscimo (ex: 20 para 20%):"));

        double venda = custo + (custo * (percentual / 100));
        JOptionPane.showMessageDialog(null, String.format("Valor de venda: R$ %.2f", venda));
    }
}