import javax.swing.JOptionPane;

public class q10 {
    public static void main(String[] args) {
        double compra = Double.parseDouble(JOptionPane.showInputDialog("Valor da compra na Mamão com Açúcar:"));
        double prestacao = compra / 5.0;
        
        JOptionPane.showMessageDialog(null, String.format("Valor da compra: R$ %.2f\n5x sem juros de: R$ %.2f", compra, prestacao));
    }
}