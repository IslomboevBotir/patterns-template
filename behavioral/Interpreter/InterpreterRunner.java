package behavioral.Interpreter;

public class InterpreterRunner {
    public static void main(String[] args) {
        Expression isJava = getJavaExpression();
        Expression isJavaEEDeveloper = getJavaEEExpression();
        System.out.println("Does Developer knows Java core: "+ isJava.interpret("JavaCore"));
        System.out.println("Does Developer knows Java Spring: " + isJavaEEDeveloper.interpret("Java Spring"));
    }

    public static Expression getJavaExpression() {
        Expression java = new TerminalExpression("Javad");
        Expression javaCore = new TerminalExpression("JavaCore");

        return new OrExpression(java, javaCore);
    }

    public static Expression getJavaEEExpression() {
        Expression java = new TerminalExpression("Javad");
        Expression spring = new TerminalExpression("Spring");

        return new AndExpression(java, spring);
    }
}
