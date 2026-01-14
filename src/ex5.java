public class ex5 {
    public static void main(String[] args) {
        Parent parent = new Parent("Родитель");
        ChildOne child1 = new ChildOne("Первый потомок", 100);
        ChildTwo child2 = new ChildTwo("Второй потомок", 'A');

        System.out.println("Прямой вызов методов:");
        parent.show();
        child1.show();
        child2.show();

        System.out.println("\nПолиморфизм через переменную суперкласса:");

        Parent ref1 = child1;
        Parent ref2 = child2;

        ref1.show();
        ref2.show();
    }
}
    class Parent {
    private String text;
    public Parent(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }
    public void show() {
        System.out.println("Класс: Parent, text = " + text);
    }
}
    class ChildOne extends Parent {
    protected int number;

    public ChildOne(String text, int number) {
        super(text);
        this.number = number;
    }
    @Override
    public void show() {
        System.out.println("Класс: ChildOne, text = " + getText() + ", number = " + number);
    }
}
    class ChildTwo extends Parent {
    protected char symbol;

    public ChildTwo(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }
    @Override
    public void show() {
        System.out.println("Класс: ChildTwo, text = " + getText() + ", symbol = " + symbol);
    }
}


