import javax.swing.JOptionPane;

public class Matematica {
    public static void main(String[] args) {
        int numero = 220;
        int numero2 = 12;

        // Operações matemática
        int resultado = numero + numero2;
        int resultado2 = numero - numero2;
        int resultado3 = numero * numero2;
        int resultado4 = numero / numero2;
        int resto = numero % numero2;

        // Usando o cast(forcar um tipo determinado de dado, no meu caso eu forçei a saída como double)
        double resultado5 = (double) numero / numero2;


        JOptionPane.showMessageDialog(null, resultado, "Matemática", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, resultado2, "Matemática", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, resultado3, "Matemática", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, resultado4, "Matemática", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, resultado5, "Matemática", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, resto, "Matemática", JOptionPane.INFORMATION_MESSAGE);
    }
}