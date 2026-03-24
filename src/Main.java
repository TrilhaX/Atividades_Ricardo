import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String type;
        int num1;
        int num2;
        int conta;
        num1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite um numero: "));
        num2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite outro numero: "));
        type = JOptionPane.showInputDialog(null, "Digite o tipo de operação: ");
        switch(type){
            case "adição":
                conta = num1 + num2;
                JOptionPane.showMessageDialog(null, conta);
                break;
            case "subtração":
                conta = num1 - num2;
                JOptionPane.showMessageDialog(null, conta);
                break;
            case "multiplicação":
                conta = num1 * num2;
                JOptionPane.showMessageDialog(null, conta);
                break;
            case "divisão":
                conta = num1/num2;
                JOptionPane.showMessageDialog(null, conta);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Não existe esse tipo de calculo ainda");
        }
    }
}