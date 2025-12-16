package Arrays;

class DemoArray{

    void DemoArray1(){
    int ages [] = new int [3];

    ages[0]=1;
    ages[1]=2;
    ages[2]=3;

//        System.out.println(ages[0]);
//        System.out.println(ages[1]);
//        System.out.println(ages[2]);

        for(int age: ages){
            System.out.println(age);
        }

    }

    void MultiArray(){
        int multi [][] = new int [2][3];

        multi[0][0]= 4;
        multi[0][1]= 5;
        multi[0][2]= 6;

        multi[1][0]= 7;
        multi[1][1]= 8;
        multi[1][2]= 9;

        for(int i = 0; i< multi.length; i++){
            for(int j = 0; j< multi[i].length; j++){
                System.out.println(multi[i][j]);
            }
        }
    }
}

public class Array_01 {
    public static void main(String[] args) {
        DemoArray obj = new DemoArray();
        obj.DemoArray1();
        obj.MultiArray();
    }
}
