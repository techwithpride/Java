/**
 * MainClass.java
 * This is the main class that demonstrates the usage of MyPackageClass from the mypackage package.
 */
import mypack.MyPackageClass;
public class MainClass {
    public static void main(String[] args) {
        MyPackageClass myPackageObject = new MyPackageClass();
        myPackageObject.displayMessage();
    }
}