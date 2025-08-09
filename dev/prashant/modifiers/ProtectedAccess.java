package dev.prashant.modifiers;

public class ProtectedAccess extends ProtectedImplementation{
    public static void main(String[] args) {
        ProtectedAccess a1= new ProtectedAccess();                  // valid
        ProtectedImplementation a2= new ProtectedAccess();          // valid
        a1.m1();
        a2.m1();
    }
}
