class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) throws IllegalArgumentException, ArithmeticException {
        int finalValue = switch(operation) {
            case "+" -> operand1 + operand2;
            case "*" -> operand1 * operand2;
            case "/" -> {
                if(operand2 == 0) {
                    throw new IllegalOperationException("Division by zero is not allowed", new ArithmeticException());        
                }
                yield operand1 / operand2;
            }
            case null -> throw new IllegalArgumentException("Operation cannot be null");
            case "" -> throw new IllegalArgumentException("Operation cannot be empty");
            default -> throw new IllegalOperationException("Operation '" + operation + "' does not exist");
        };

        return operand1 + " " + operation + " " + operand2 + " = " + finalValue;
    }
}
