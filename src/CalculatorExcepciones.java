public class CalculatorExcepciones {
    public static void main(String[] args) {
    if (args.length !=3){    
        System.out.println("Manual del Inexperto: Java CalculatorExcepciones operando1 operador operador2");
    System.exit(1);
    }
    int operando1 = 0;
    int operando2 = 0;
try {
    operando1 = Integer.parseInt(args[0]);
} catch (NumberFormatException e) {
    System.out.println("Chanfle!, este numero esta medio sospechoso: "+ args[0]);
    System.exit(1);
}

try {
    operando1 = Integer.parseInt(args[2]);
} catch (NumberFormatException e) {
    System.out.println("Este programa versatil tuvo una entrada poco versatil, revise!: "+ args[2]);
    System.exit(1);
}
    int result = 0;

    switch (args[1].charAt(0)) {
        case '+': result = Integer.parseInt(args[0]) +  Integer.parseInt(args[2]); 
            break;
    
        case '-': result =  Integer.parseInt(args[0]) -  Integer.parseInt(args[2]); 
            break;
        
        case '.': result =  Integer.parseInt(args[0]) *  Integer.parseInt(args[2]); 
            break;
        
        case '/': result = Integer.parseInt(args[0]) /  Integer.parseInt(args[2]);
            break;
    }
    System.out.println(args[0] + ' ' + args[1] + ' ' + args[2] + " = " + result);
    }
}

