import javax.swing.JOptionPane;

public class SwitchCase{

    public static void main (String[]args){

    String operador = JOptionPane.showInputDialog(null, "Digite a operação: " );
    int num1 = 10, num = 5;
    int resultado;

    switch(operador){

        case "+": 
        resultado = num1 + num;
        JOptionPane.showMessageDialog(null, "soma " + resultado);
        break;

        case "-":
        resultado = num1 - num;
        JOptionPane.showMessageDialog(null, "Subtração " + resultado);
        break;

        case "*":
        resultado = num1 * num;
        JOptionPane.showMessageDialog(null, "Multiplicação " + resultado);
        break;

        case "/":
        if(num != 0){
        resultado = num1 / num;
        JOptionPane.showMessageDialog(null, "Divisão " + resultado);
        } else {
            System.out.println("Erro Divisão por 0");
        }
        break;        
        default:
            System.out.println("Operador invalido");
        
    }
    }
}