public class ex3 {
        public static void main(String[] args) {
            FirstClass obj1 = new FirstClass(10);
            System.out.println(obj1);

            SecondClass obj2 = new SecondClass(20, 'A');
            System.out.println(obj2);
            obj2.setValue(25, 'B');
            System.out.println(obj2);

            ThirdClass obj3 = new ThirdClass(30, 'C', "Hello");
            System.out.println(obj3);
            obj3.setValue(35, 'D', "World");
            System.out.println(obj3);
        }
    }
    class FirstClass {
        public int intField;
        public FirstClass(int intField) {
            this.intField = intField;
        }
        public void setValue(int intField) {
            this.intField = intField;
        }
        @Override
        public String toString() {
            return "FirstClass: intField = " + intField;
        }
    }
    class SecondClass extends FirstClass {
        public char charField;
        public SecondClass(int intField, char charField) {
            super(intField);
            this.charField = charField;
        }
        public void setValue(int intField, char charField) {
            setValue(intField);
            this.charField = charField;
        }
        @Override
        public String toString() {
            return "SecondClass: intField = " + intField + ", charField = " + charField;
        }
    }
    class ThirdClass extends SecondClass {
        public String textField;
        public ThirdClass(int intField, char charField, String textField) {
            super(intField, charField);
            this.textField = textField;
        }
        public void setValue(int intField, char charField, String textField) {
            setValue(intField, charField);
            this.textField = textField;
        }
        @Override
        public String toString() {
            return "ThirdClass: intField = " + intField + ", charField = " + charField + ", textField = " + textField;
        }
    }


