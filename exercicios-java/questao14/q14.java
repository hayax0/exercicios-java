import javax.swing.JOptionPane;

public class q14 {
    public static void main(String[] args) {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número:"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número:"));
        
        if (n1 < n2) {
            JOptionPane.showMessageDialog(null, "O menor número é: " + n1);
        } else {
            JOptionPane.showMessageDialog(null, "O menor número é: " + n2);
        }
    }
}