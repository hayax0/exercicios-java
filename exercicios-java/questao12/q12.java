import javax.swing.JOptionPane;

public class q12 {
    public static void main(String[] args) {
        double raio = Double.parseDouble(JOptionPane.showInputDialog("Digite o raio do círculo:"));
        double area = Math.PI * Math.pow(raio, 2);
        
        JOptionPane.showMessageDialog(null, String.format("A área do círculo é: %.4f", area));
    }
}