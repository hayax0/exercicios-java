import javax.swing.JOptionPane;

public class q4 {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Nome do vendedor:");
        double salarioFixo = Double.parseDouble(JOptionPane.showInputDialog("Salário fixo:"));
        double totalVendas = Double.parseDouble(JOptionPane.showInputDialog("Total de vendas em dinheiro:"));

        double comissao = totalVendas * 0.15;
        double salarioFinal = salarioFixo + comissao;

        String msg = String.format("Vendedor: %s\nSalário Fixo: R$ %.2f\nSalário Final: R$ %.2f",
                nome, salarioFixo, salarioFinal);
        JOptionPane.showMessageDialog(null, msg);
    }
}