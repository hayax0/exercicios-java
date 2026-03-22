import javax.swing.JOptionPane;

public class q9 {
    public static void main(String[] args) {
        double deposito = Double.parseDouble(JOptionPane.showInputDialog("Valor do depósito:"));
        double rendimento = deposito * 0.0007;
        double total = deposito + rendimento;

        JOptionPane.showMessageDialog(null, String.format("Valor após um mês com rendimento: R$ %.2f", total));
    }
}