public class ex4 {
        public static void main(String[] args) {
            ClassA objA = new ClassA('X');
            objA.display();
            ClassA copyA = new ClassA(objA);
            copyA.display();
            System.out.println();

            ClassB objB = new ClassB('Y', "Java");
            objB.display();
            ClassB copyB = new ClassB(objB);
            copyB.display();
            System.out.println();

            ClassC objC = new ClassC('Z', "Programming", 2025);
            objC.display();
            ClassC copyC = new ClassC(objC);
            copyC.display();
        }
    }
class ClassA {
    public char charField;
    public ClassA(char charField) {
        this.charField = charField;
    }
    public ClassA(ClassA other) {
        this.charField = other.charField;
    }
    public void display() {
        System.out.println("ClassA: charField = " + charField);
    }
}
class ClassB extends ClassA {
    public String textField;
    public ClassB(char charField, String textField) {
        super(charField);
        this.textField = textField;
    }
    public ClassB(ClassB other) {
        super(other);
        this.textField = other.textField;
    }
    @Override
    public void display() {
        System.out.println("ClassB: charField = " + charField + ", textField = " + textField);
    }
}
class ClassC extends ClassB {
    public int intField;
    public ClassC(char charField, String textField, int intField) {
        super(charField, textField);
        this.intField = intField;
    }
    public ClassC(ClassC other) {
        super(other);
        this.intField = other.intField;
    }
    @Override
    public void display() {
        System.out.println("ClassC: charField = " + charField + ", textField = " + textField + ", intField = " + intField);
    }
}


