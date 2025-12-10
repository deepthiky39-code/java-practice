// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// for(int i=1;i<=n;i++){
//     System.out.println("value is:"+i);
// }

//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int i=0;
// while(i<n){
//     System.out.println("value is:"+i);
//     i++;
// }

//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int i=0;
// do{              //when we need atleast one output without fail
// System.out.println("value is:"+i);
//     i++;
// }
// while(i<n);

//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int sum=0;
// for(int i=1;i<=n;i++){
//     sum+=i;
//     System.out.println("sum is:"+sum);
// }
//  System.out.println("sum total:"+sum);
//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// for(int i=1;i<=10;i++){
    
//     System.out.println(n +"X"+i+'='+n*i);
// }
 
//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int s=sc.nextInt();
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=s;j++){
//         if(i==1||j==1||i==n||j==s){
//     System.out.print("*");
//         }
//         else{
//             System.out.print(" ");
//         }
//     }

//     System.out.println();


// }
 
//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int s=sc.nextInt();
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=s;j++){
        
//     System.out.print("*");
        
        
//     }

//     System.out.println();


// }
 
//     }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();

// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
        
//     System.out.print("*");
//         }
    
//     System.out.println();
//     }

// }
 
//     }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();

// for(int i=n;i>=1;i--){
//     for(int j=1;j<=i;j++){
//     System.out.print("*");
//         }
    
//     System.out.println();
//     }

// }
 
//     }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }


// }
 
//     }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();

// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
        
//     System.out.print(j);
        
        
//     }

//     System.out.println();
// }
// }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();

// // for(int i=n;i>=1;i--){
// //     for(int j=1;j<=i;j++){
        
// //     System.out.print(j);
        
        
// //     }

// //     System.out.println();
// // }
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i+1;j++){
        
//     System.out.print(j);
        
        
//     }

//     System.out.println();
// }
// }
// }
// import java.util.*;
// public class day3 {
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int c=1;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){    
//     System.out.print(c+" ");
//     c++;
//     }
//     System.out.println();
// }
// }
// }

// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();

// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
        
//     System.out.print(i);
        
        
//     }

//     System.out.println();
// }
// }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// // int n =sc.nextInt();

// for(int i=1;i<=100;i++){
//     if(i%2==0){
//     System.out.println("even numbers:"+i);
//     }
    
// }
// }
// }
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int rev=0;
// while(n!=0){
//     int digit =n%10;
//     rev=rev*10+digit;
//     n=n/10;
// }
// System.out.println("Reversed number: " + rev);
// }

//     }
//factorial
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int fact=1;
// for(int i=1;i<=n;i++){
//     fact=fact*i;
// }
// System.out.println(fact);
//     }
// }
//palindrome
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int rev=0;
// int c=n;
// while(n!=0){
//     int digit =n%10;
//     rev=rev*10+digit;
//     n=n/10;//bcs n value is changining here if i use n==rev then it would be 0==rev soo it's wrong
// }
// if(c==rev){
//     System.out.println("palindrome");
// }
// else{
//     System.out.println("not palindrome");

// }
//     }
// }
//fibonacci
// import java.util.*;
// public class day3 {
//     public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n =sc.nextInt();
// int a=0,b=1;
// System.out.print(a+" "+b+" ");
// for(int i=3;i<=n;i++){
//     int c=a+b;
//     System.out.print(c+" ");
//     a=b;
//     b=c;
// }
//     }
// }