import javax.swing.JOptionPane;

public class q3 {
    public static void main(String[] args) {
        double distancia = Double.parseDouble(JOptionPane.showInputDialog("Distância total percorrida (km):"));
        double combustivel = Double.parseDouble(JOptionPane.showInputDialog("Total de combustível gasto (litros):"));

        double consumoMedio = distancia / combustivel;
        JOptionPane.showMessageDialog(null, String.format("Consumo médio: %.2f km/l", consumoMedio));
    }
}