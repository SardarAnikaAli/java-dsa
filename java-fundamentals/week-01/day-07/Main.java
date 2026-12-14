
public class Main
{
    static int calculateSum(int[] numbers)
    {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++)
        {
            sum += numbers[i];
        }
        return sum;
    }

    static int findMaximum(int[] numbers)
    {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++)
        {
            if (numbers[i] > max)
            {
                max = numbers[i];
            }
        }
        return max;
    }

    public static void main(String[] args)
    {

        int[] numbers = {12, 45, 7, 89, 34};
        System.out.println("Array elements:");

        for (int number : numbers) {

            System.out.println(number);
        }

        int sum = calculateSum(numbers);
        int maximum = findMaximum(numbers);

        System.out.println("Sum: " + sum);
        System.out.println("Maximum: " + maximum);
    }
}
