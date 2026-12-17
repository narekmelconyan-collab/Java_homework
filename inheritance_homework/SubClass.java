package inheritance_homework;

/** SubClass inherits from SuperClass and hides its message field. */
public class SubClass extends SuperClass {
    /** Message declared in the subclass. */
    private String message = "Hello SubClass class";

    /** Prints the message field declared in SuperClass. */
    public void showSuperClassMessage() {
        System.out.println(super.message);
    }

    /** Prints the message field declared in SubClass. */
    public void showSubClassMessage() {
        System.out.println(this.message);
    }
}
