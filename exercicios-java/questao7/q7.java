import javax.swing.JOptionPane;

public class q7 {
    public static void main(String[] args) {
        double c = Double.parseDouble(JOptionPane.showInputDialog("Temperatura em Celsius:"));
        double f = (9 * c + 160) / 5.0;
        JOptionPane.showMessageDialog(null, String.format("Temperatura em Fahrenheit: %.2f", f));
    }
}