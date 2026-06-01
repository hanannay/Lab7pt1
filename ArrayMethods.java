import java.util.Arrays;

public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    public int count()
    {
        int count = 0;
        for(int value : myArray)
        {
            count++;
        }
        return count;
    }

    public int sum()
    {
        int sum = 0;
        for(int value : myArray)
        {
            sum += value;
        }
        return sum;
    }

    public double average()
    {
        return (double)sum() / count();
    }

    public int findMax()
    {
        int max = myArray[0];

        for(int value : myArray)
        {
            if(value > max)
            {
                max = value;
            }
        }

        return max;
    }

    public int findIndexOfMax()
    {
        int max = myArray[0];
        int index = 0;

        for(int i = 0; i < myArray.length; i++)
        {
            if(myArray[i] > max)
            {
                max = myArray[i];
                index = i;
            }
        }

        return index;
    }

    public int findLast(int key)
    {
        for(int i = myArray.length - 1; i >= 0; i--)
        {
            if(myArray[i] == key)
            {
                return i;
            }
        }

        return -1;
    }

    public int[] findAll(int key)
    {
        int count = 0;

        for(int value : myArray)
        {
            if(value == key)
            {
                count++;
            }
        }

        int[] indexes = new int[count];

        int pos = 0;

        for(int i = 0; i < myArray.length; i++)
        {
            if(myArray[i] == key)
            {
                indexes[pos] = i;
                pos++;
            }
        }

        return indexes;
    }

    public int[] getArray()
    {
        return myArray;
    }

    public int[] copyArray()
    {
        return Arrays.copyOf(myArray, myArray.length);
    }

    public int[] reverseArray(int[] inArray)
    {
        int[] reversed = new int[inArray.length];

        for(int i = 0; i < inArray.length; i++)
        {
            reversed[i] = inArray[inArray.length - 1 - i];
        }

        return reversed;
    }

    public void print(int[] inArray)
    {
        System.out.print("{");

        int i;

        for(i = 0; i < inArray.length - 1; i++)
        {
            System.out.print(inArray[i] + ", ");
        }

        if(inArray.length > 0)
        {
            System.out.print(inArray[i]);
        }

        System.out.println("}");
    }
}