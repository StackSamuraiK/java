package ClassAndObject;
import java.util.*;

class Algebra {

    int a , b;
    Algebra(int x, int y){
        System.out.println("Hello from Constructor");
        a= x;
        b= y;
    }

//    int add (int a , int b){
//        return  a+b;
//    }

    int add(){
        return a+b;
    }

    int sub(){
        return a-b;
    }

    int mul(){
        return a*b;
    }
}


public class Methods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x & y");
        int x = sc.nextInt();
        int y = sc.nextInt();
        Algebra obj = new Algebra(x,y);

        System.out.println(obj.add());
        System.out.println(obj.sub());
        System.out.println(obj.mul());

        System.out.println("Enter a & b");
        int a = sc.nextInt();
        int b = sc.nextInt();

        Algebra obj2 = new Algebra(a,b);

        System.out.println(obj2.add());
        System.out.println(obj2.sub());
        System.out.println(obj2.mul());
    }
}
