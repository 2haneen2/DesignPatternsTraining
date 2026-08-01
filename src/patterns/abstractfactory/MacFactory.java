package patterns.abstractfactory;

public class MacFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }

    private static class MacButton implements Button {

        @Override
        public void render() {
            System.out.println("Rendering Mac button");
        }
    }

    private static class MacCheckbox implements Checkbox {

        @Override
        public void render() {
            System.out.println("Rendering Mac checkbox");
        }
    }
}