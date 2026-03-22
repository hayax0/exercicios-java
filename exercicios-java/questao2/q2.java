import javax.swing.JOptionPane;

public class q2 {
    public static void main(String[] args) {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número:"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número:"));

        String msg = String.format("Soma: %.2f\nSubtração: %.2f\nMultiplicação: %.2f\nDivisão: %.2f",
                (n1 + n2), (n1 - n2), (n1 * n2), (n1 / n2));
        JOptionPane.showMessageDialog(null, msg);
    }
}