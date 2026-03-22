import javax.swing.JOptionPane;

public class q6 {
    public static void main(String[] args) {
        String valA = JOptionPane.showInputDialog("Digite o valor de A:");
        String valB = JOptionPane.showInputDialog("Digite o valor de B:");

        String aux = valA;
        valA = valB;
        valB = aux;

        JOptionPane.showMessageDialog(null, "Valores trocados:\nA: " + valA + "\nB: " + valB);
    }
}
