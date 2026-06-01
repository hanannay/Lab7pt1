public class ArrayMethodsDemo
{
    public static void main(String[] args)
    {
        ArrayMethods a = new ArrayMethods();

        System.out.println("Count: " + a.count());
        System.out.println("Sum: " + a.sum());
        System.out.println("Average: " + a.average());
        System.out.println("Max: " + a.findMax());
        System.out.println("Index of Max: " + a.findIndexOfMax());

        System.out.println("Last index of 8: " + a.findLast(8));

        System.out.print("Find all 8s: ");
        a.print(a.findAll(8));

        System.out.print("Original Array: ");
        a.print(a.getArray());

        System.out.print("Copied Array: ");
        a.print(a.copyArray());

        System.out.print("Reversed Array: ");
        a.print(a.reverseArray(a.getArray()));
    }
}