//printing a name using function
// import java.util.*;
// public class day5 {
//     public void name(String n){
//         System.out.println("name:"+n);
//     }
//     public static void main(String[] args){
//         day5 s =new day5();
//       Scanner sc = new Scanner(System.in);
//       String n = sc.next();
//       s.name(n);
//     }
// }

// //addition 
// import java.util.*;
// public class day5 {
//     public int add(int a,int b){
//         int sum=a+b;
//         return sum;
//     }
//     public static void main(String[] args){
//         day5 s =new day5();
//       Scanner sc = new Scanner(System.in);
//       int a = sc.nextInt();
//       int b = sc.nextInt();
//       int add = s.add(a,b);
//       System.out.println("add:"+add);
//     }
// }

// //multiplication
// import java.util.*;
// public class day5 {
//     public int mul(int a,int b){
//         int pro=a*b;
//         return pro;
//     }
//     public static void main(String[] args){
//         day5 s =new day5();
//       Scanner sc = new Scanner(System.in);
//       int a = sc.nextInt();
//       int b = sc.nextInt();
//       int pro = s.mul(a,b);
//       System.out.println("mul:"+pro);
//     }
// }

// //factorial
// import java.util.*;
// public class day5 {
//     public int factorial (int n){
        
//        if(n==0||n==1){
//         return 1;
//        }
//        else{
//         int fact=1;
//         for(int i=2;i<=n;i++){
//             fact = fact*i;
            
//         }
//          return fact;
//        }
//     }
//     public static void main(String[] args){
//         day5 s =new day5();
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();
//       //int b = sc.nextInt();
//       int pro = s.factorial(n);
//       System.out.println("fact:"+pro);
//     }
// }

// //find square & cube 
// import java.util.*;
// public class day5{
//     public int cube(int n){
//         return n*n*n;
//     }
//     public int square(int n){
//         return n*n;
//     }
//     public static void main(String[] args){
//         day5 d = new day5();
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println("cube:"+d.cube(n));
//         System.out.println("square:"+d.square(n));
//     }
// }

// //check even or odd 
// import java.util.*;
// public class day5{
//     public void even_or_odd(int n){
//     if(n%2==0){
//     System.out.println("even");
//     }
//     else{
//     System.out.println("odd");
//     }
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         day5 d = new day5();
//         int n= sc.nextInt();
//         d.even_or_odd(n);
//     }
// }

// //maximum of 2 numbers
// import java.util.*;
// public class day5{
//     public void max(int a,int b){
//     int max = a;
//     if(b>a){
//         max=b;
//     }
//     System.out.println("max:"+max);
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         day5 d = new day5();
//         int a= sc.nextInt();
//         int b= sc.nextInt();
//         d.max(a,b);
//     }
// }

// //check prime number
// import java.util.*;
// public class day5{
//     public int prime (int a){
//         if(a==0||a==1){
//             return 1;
//         }
//     for(int i=2;i<a;i++){
//         if(a%i==0){
//             return 0;
//         }
//     }
//     return 1;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         day5 d = new day5();
//         int a= sc.nextInt();
//         //int b= sc.nextInt();
//         int n=d.prime(a);
//         if(n==1){
//             System.out.println("prime no");
//         }
//         else{
//             System.out.println("not prime");
//         }
//     }
// }

// //reversing a number
// import java.util.*;
// public class day5{
   
//     public int reverse(int n){
//          int rev=0;
//         while(n>0){
//         int digit=n%10;
//         rev=rev*10+digit;
//         n=n/10;}
//         return rev;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         day5 d = new day5();
//         int n= sc.nextInt();
//         System.out.println("reversed:"+d.reverse(n));
//        }
       
// }

//fibonacci
// import java.util.*;
// public class day5{
//     public int fib(int n){
//         if(n==0){
//             return 0;
//         }
//         else if(n==1){
//             return 1;
//         }
//         else{
//             return fib(n-1)+fib(n-2);
//         }
      
//     }
// public static void main(String[] args){
// Scanner sc= new Scanner(System.in);
// day5 d = new day5();
// int n =sc.nextInt();
// int res = d.fib(n);
// System.out.println(res);
// }
// }
//fib itself but full printing
import java.util.*;

public class day5 {
    public void fibSeries(int n) {
        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");
        for (int i = 2; i < n; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        day5 d = new day5();
        int n = sc.nextInt();
        d.fibSeries(n);
    }
}