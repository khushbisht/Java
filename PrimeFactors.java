import java.util.*;
public class PrimeFactors
{
    void distinctPrimeFactors(int n)

    {

        System.out.print("N = "+n+" Factor = "); int temp = n;

        int count=0; //count distinct prime factors 
        int sumPrime=0 ; //to store sum of prime factors

        int sumDisPrime=0 ; //to store sum of Distinct prime factors 
        for(int i=2; temp > 1; i++)

        {

            int repPrime = 0; //var to check if prime factor is repeating 
            for( ; temp % i ==0 ; repPrime++, temp /= i){

                sumPrime += i; System.out.print(i+", ");

            }

            if(repPrime >= 1) //If prime factor has repeated

            {

                count++; sumDisPrime += i;

            }

        }

        System.out.println("\nSum of Prime factors= "+sumPrime); 
        System.out.println("Sum of Distinct Prime factors= "+sumDisPrime); 
        System.out.println("Count of distinct of Prime factors= "+count);
    }
}
