//printing & reading array in 1D
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         // System.out.println("enter the number of marks to printed:");
//         // int n =sc.nextInt();
//         // System.out.println("enter the marks one by one:");
//         // int [] marks =new int[n];
//         // for(int i=0;i<n;i++){
//         //     marks[i]=sc.nextInt();
//         // }
//          int [] marks ={85,90,78};
         
//         for(int i=0;i<marks.length;i++){
//             System.out.println("marks:"+marks[i]);
//         }
//     }
// }

//searching an element
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the number of marks to printed:");
//         int n =sc.nextInt();
//         System.out.println("enter the value of k:");
//         int k = sc.nextInt();
//         System.out.println("enter the marks one by one:");
//         int [] marks =new int[n];
//         for(int i=0;i<n;i++){
//             marks[i]=sc.nextInt();
//         } 
//         int index=-1;
//         for(int i=0;i<n;i++){
//             if(marks[i]==k){
//                index=i+1;
//             }
//         }
//         if(index==-1){
//             System.out.println("invalid not found");
//         }
//         else{
//         System.out.println("index:"+index);
//         }
//     }
// }

//2d array input and output
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int r =sc.nextInt();
//         int c =sc.nextInt();
//         int [][] a=new int [r][c];
//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             a[i][j]=sc.nextInt();
//             }
//         }
//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             System.out.print(a[i][j]);
//             }
//             System.out.println();
//         }
//     }
// }

// //2d array searching an element
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int found =0;
//         int row=0;
//         int col=0;
//         int r =sc.nextInt();
//         int c =sc.nextInt();
//         int n =sc.nextInt();
//         int [][] a=new int [r][c];
//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             a[i][j]=sc.nextInt();
//             }
//         }
//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             if(a[i][j]==n){
//                   found = 1;
//                   row=i;
//                    col=j;
//                   break;
//             }
//             }
//             }
//             if(found==1){
//                   System.out.println("element found at:"+(row+1)+","+(col+1));
//             }
//             else{
//                 System.out.println("element not found");
//             }
//         }
//     }

// //find sum of elemets
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n =sc.nextInt();
//         int [] a= new int[n];
//         int sum=0;
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//             sum+=a[i];
//         }
//         System.out.println("sum:"+sum);
//     }
// }

//find max element
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);   
//         int n=sc.nextInt();
//         int [] a=new int[n];
//         // for(int i=0;i<n;i++){
//         //      int max=a[0];
//         //  int min=a[0];
//         //     a[i]=sc.nextInt();
//         //     if(a[i]>max){
//         //         max=a[i];
//         //     }
//         //     if(a[i]<min){
//         //         min=a[i];
//         //     }
//         //      System.out.println("max:"+max);
//         // System.out.println("min:"+min);
//         // }
//         a[0]=sc.nextInt();
//           int max=a[0];
//          int min=a[0];
//        for(int i=1;i<n;i++){      
//             a[i]=sc.nextInt();
//             if(a[i]>max){
//                 max=a[i];
//             }
//             if(a[i]<min){
//                 min=a[i];
//             }       
//         }
//         System.out.println("max:"+max);
//         System.out.println("min:"+min);
//     }
// }

//reverse an array
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         int n=sc.nextInt();
//         int [] a=new int[n];
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }
//         for(int i=n-1;i>=0;i--){
//             System.out.print(a[i]+" ");
//         }
//     }
// }

////count even & odd
// import java.util.*;
// public class day4 {
//     public static void main(String [] args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int a[]=new int[n];
//         int even=0;
//         int odd=0;
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//             if(a[i]%2==0){
//                 even++;
//             }
//             else{
//                 odd++;
//             }
//             }
//             System.out.println(even+" "+odd);
//         }
//     }

// //sort array in asc order
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner (System.in);
//         int n=sc.nextInt();
//         int [] a = new int [n];
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
          
//         }
//           Arrays.sort(a);
//           for(int i=0;i<n;i++){
//             System.out.print(a[i]);
//           }
//     }
// }

//find second largest number
// import java.util.*;
// public class day4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner (System.in);
//         int n=sc.nextInt();
//         int [] a = new int [n];
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }
//           Arrays.sort(a);
//           System.out.print("second kargest is:"+a[n-2]);
          
//     }
// }

// //copy one array to another
// import java.util.*;
// public class day4{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int [] a= new int[n];
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }
//           for(int i=0;i<n;i++){
//             a[2]=a[1];
//         }
//         for(int i=0;i<n;i++){
//            System.out.print(a[i]);
//         }
//     }
// }

// //matrix addition
// import java.util.*;
// public class day4{
// public static void main(String[] args){
//   Scanner sc=new Scanner(System.in);
//   int r=sc.nextInt();
//   int c=sc.nextInt();
//   int sum=0;
//   int [][] a = new int[r][c];
//   for(int i=0;i<r;i++){
//     for(int j=0;j<c;j++){
//     a[i][j]=sc.nextInt();
//   }
// }
// for(int i=0;i<r;i++){
//     for(int j=0;j<c;j++){
// sum+=a[i][j];
//     }
// }
// System.out.println("sum:"+sum);
// }
// }

// //matrix subtraction
// import java.util.*;
// public class day4{
//     public static void main(String[] args){
//         Scanner sc =new Scanner(System.in);
//         int r = sc.nextInt();
//         int c = sc.nextInt();
//         int [][] a = new int[r][c];
//         int [][] b = new int[r][c];
//         int [][] s = new int[r][c];
//           for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//              a[i][j]=sc.nextInt();
//   }
// }
//       for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//              b[i][j]=sc.nextInt();
//   }
// }
// for(int i=0;i<r;i++){
//     for(int j=0;j<c;j++){
// s[i][j]=a[i][j]-b[i][j];
//     }
// }
//       for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             System.out.print(s[i][j]+" ");
//   }
//   System.out.println();
// }
//     }
// }

// //matrix addition
// import java.util.*;
// public class day4{
//     public static void main(String[] args){
//         Scanner sc =new Scanner(System.in);
//         int r = sc.nextInt();
//         int c = sc.nextInt();
//         int [][] a = new int[r][c];
//         int [][] b = new int[r][c];
//         int [][] s = new int[r][c];
//           for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//              a[i][j]=sc.nextInt();
//   }
// }
//       for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//              b[i][j]=sc.nextInt();
//   }
// }
// for(int i=0;i<r;i++){
//     for(int j=0;j<c;j++){
// s[i][j]=a[i][j]+b[i][j];
//     }
// }
//       for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             System.out.print(s[i][j]+" ");
//   }
//   System.out.println();
// }
//     }
// }

// //matrix multiplication
// import java.util.*;
// public class day4{
//     public static void main(String[] args){
//         Scanner sc =new Scanner(System.in);
//         int r1 = sc.nextInt();
//          int r2 = sc.nextInt();
//         int c1 = sc.nextInt();
//          int c2 = sc.nextInt();
//         int [][] a = new int[r1][c1];
//         int [][] b = new int[r2][c2];
//         int [][] m = new int[r1][c2];
//         if(c1!=r2){
//             System.out.println("mul not possible");
//         }
//         else{
//           for(int i=0;i<r1;i++){
//             for(int j=0;j<c1;j++){
//              a[i][j]=sc.nextInt();
//   }
// }
//       for(int i=0;i<r2;i++){
//             for(int j=0;j<c2;j++){
//              b[i][j]=sc.nextInt();
//   }
// }
// for(int i=0;i<r1;i++){
//     for(int j=0;j<c2;j++){
//         m[i][j]=0;
//         for(int k=0;k<c1;k++){
//         m[i][j]+=a[i][k]*b[k][j];
//         }

//     }
// }
//       for(int i=0;i<r1;i++){
//             for(int j=0;j<c2;j++){
//             System.out.print(m[i][j]+" ");
//   }
//   System.out.println();
// }
//     }
// }
// }

//transpose of a matrix
// import java.util.*;
// public class day4{
//     public static void main(String[] args){
//         Scanner sc =new Scanner(System.in);
//         int r = sc.nextInt();
//         int c = sc.nextInt();
//         int [][] a = new int[r][c];
//         int [][] b = new int[r][c];
//           for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//              a[i][j]=sc.nextInt();
//   }
// }
//       for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//              b[i][j]=a[j][i];
//   }
// }
//     for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//             System.out.print(a[i][j]+" ");
//   }
//   System.out.println();
// }
//       for(int i =0;i<r;i++){
//             for(int j=0;j<c;j++){
//             System.out.print(b[i][j]+" ");
//   }
//   System.out.println();
// }
//     }
// }
