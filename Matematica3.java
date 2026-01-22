import javax.swing.JOptionPane;

public class Matematica3 {
    public static void main(String[] args) {
        // Precedência de sinais: * e / maior prioridade
        // + e - menor prioriadade
        int resultado = 2 * ((5 + 3) * 4 - 8); // Se quiser priorizar um cálculo é só deixar-lo entre parentêses

    JOptionPane.showMessageDialog(null, resultado); 
    }
}
