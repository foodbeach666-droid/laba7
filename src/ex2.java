public class ex2 {
        public static void main(String[] args) {
            SuperClass superObj = new SuperClass("Привет");
            System.out.println("Суперкласс: " + superObj.getTextField());
            System.out.println("Длина строки: " + superObj.getTextLength());

            SubClass subObj = new SubClass(42, "Мир");
            System.out.println("\nПодкласс (изначально): " + subObj);

            subObj.setValues();
            System.out.println("После setValues(): " + subObj);

            subObj.setValues("Новый текст");
            System.out.println("После setValues(String): " + subObj);

            subObj.setValues(100);
            System.out.println("После setValues(int): " + subObj);

            subObj.setValues("Финальный текст", 999);
            System.out.println("После setValues(String, int): " + subObj);
        }
    }
    class SuperClass {
        private String textField;
        public SuperClass(String text) {
            this.textField = text;
        }
        public void setTextField(String text) {
            this.textField = text;
        }
        public int getTextLength() {
            return textField != null ? textField.length() : 0;
        }
        public String getTextField() {
            return textField;
        }
    }
    class SubClass extends SuperClass {
        public int numberField;
        public SubClass(int number, String text) {
            super(text);
            this.numberField = number;
        }
        public void setValues() {
            super.setTextField("default");
            this.numberField = 0;
        }
        public void setValues(String text) {
            super.setTextField(text);
        }
        public void setValues(int number) {
            this.numberField = number;
        }
        public void setValues(String text, int number) {
            super.setTextField(text);
            this.numberField = number;
        }
        @Override
        public String toString() {
            return "SubClass{" +
                    "textField='" + getTextField() + "'" +
                    ", numberField=" + numberField +
                    ", textLength=" + getTextLength() +
                    "}";
        }
    }

