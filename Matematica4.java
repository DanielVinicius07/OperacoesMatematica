import javax.swing.JOptionPane;

public class Matematica4 {
    public static void main(String[] args) {
        int numeroA = 5; 
        int numeroB = 2;

        int resultado = Math.abs(numeroA); // Número absoluto, inverte o sinal se é posivito vira negativo e vice-versa.
        int resultado2 = (int) Math.pow(numeroA, numeroB);// A função pow é usada para potenciação, utilizei o cast pra forçar a saída em inteiro tendo em vista que o pow retorna um double
        int resultado3 = (int)Math.sqrt(numeroB); // Calcula a raiz quadrada, utilizei o cast de novo
        double resultado4 = Math.ceil(10.4); // Arrendoda o número pra cima
        double resultado5 = Math.floor(10.4); // Arrendoda o número pra baixo 
        double resultado6 = Math.min(numeroA, numeroB);
        double resultado7 = Math.max(numeroA, numeroB);
        

        JOptionPane.showMessageDialog(null, resultado);
        
        JOptionPane.showMessageDialog(null, resultado2);
        
        JOptionPane.showMessageDialog(null, resultado3);

        JOptionPane.showMessageDialog(null, resultado4);

        JOptionPane.showMessageDialog(null, resultado5);

        JOptionPane.showMessageDialog(null, resultado6);
        
        JOptionPane.showMessageDialog(null, resultado7);
    }
}
