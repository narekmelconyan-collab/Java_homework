package inheritance_homework;

/** Child inherits from Parent and overrides showMessage(). */
public class Child extends Parent {
    /** Prints the message from the Child class. */
    @Override
    public void showMessage() {
        System.out.println("Hello Child class");
    }

    /** Prints the message by calling the Parent implementation with super. */
    public void showParentMessage() {
        super.showMessage();
    }
}
