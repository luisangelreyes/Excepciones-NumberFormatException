public class CalculatorSinExcepciones {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Si tienes dudas: java CalculatorSinExcepciones operand1 operator operand2");
            System.exit(1);
        }

        if (!isNumeric(args[0])) {
            System.out.println("Repampanos!, este no es un numero valido: " + args[0]);
            System.exit(1);
        }
        if (!isNumeric(args[2])) {
            System.out.println("Recorcholis!, la entrada es incorrecta: " + args[2]);
            System.exit(1);
        }

        int operand1 = Integer.parseInt(args[0]);
        int operand2 = Integer.parseInt(args[2]);
        int result = 0;

        switch (args[1].charAt(0)) {
            case '+': result = operand1 + operand2; break;
            case '-': result = operand1 - operand2; break;
            case '.': result = operand1 * operand2; break;
            case '/': result = operand1 / operand2; break;
        }

        System.out.println(args[0] + ' ' + args[1] + ' ' + args[2] + " = " + result);
    }
    public static boolean isNumeric(String str) {
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
}