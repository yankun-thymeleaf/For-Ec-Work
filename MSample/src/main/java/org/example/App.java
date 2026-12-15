package org.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        System.out.println( "Hello World!" );

        String name = getName();
        System.out.println(name);

        if(name != null && !name.isEmpty()) {
            System.out.println(name.length());
        } else {
            System.out.println("Name is empty");
        }
    }

    public static String getName() {
        return "Hello World!";
    }
}
