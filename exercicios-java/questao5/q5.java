import javax.swing.JOptionPane;

public class q5 {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Nome do aluno:");
        double nota1 = Double.parseDouble(JOptionPane.showInputDialog("Nota 1:"));
        double nota2 = Double.parseDouble(JOptionPane.showInputDialog("Nota 2:"));
        double nota3 = Double.parseDouble(JOptionPane.showInputDialog("Nota 3:"));

        double media = (nota1 + nota2 + nota3) / 3.0;
        JOptionPane.showMessageDialog(null, String.format("Aluno: %s\nMédia: %.2f", nome, media));
    }
}