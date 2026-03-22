import javax.swing.JOptionPane;

public class q8 {
    public static void main(String[] args) {
        double cotacao = Double.parseDouble(JOptionPane.showInputDialog("Cotação do Dólar:"));
        double quantidade = Double.parseDouble(JOptionPane.showInputDialog("Quantidade de Dólares (US$):"));
        
        double real = cotacao * quantidade;
        JOptionPane.showMessageDialog(null, String.format("Valor em Reais: R$ %.2f", real));
    }
}