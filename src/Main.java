import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        System.out.println("hello");


//        Test yoxlama = new Test();
//        yoxlama.tested();
//
//        yoxlama.hesab();

//        double a = 20.5;
//        int b = 12;
//
//        System.out.println((a+b));


//        int a = 7;
//        int b= 3;
//
//        a /=b;

//        boolean a = true;
//        boolean b = false;
//
//
//        System.out.println(a&&b);
//
//        System.out.println(a||b);

//        System.out.println(a != b);

//        misal();
//        misal2();

//        String a = "salam";
//        String b = "necesen";
//        System.out.println(a + " " +  b);
//        System.out.println("a" + 5 + 6);

        Scanner input = new Scanner(System.in);
//        System.out.println("first num");
//        int a = input.nextInt();
//        System.out.println("second2 num");
//        int b = input.nextInt();

//        if(a > b){
//            System.out.println("a b den boyukdur");
//        }else if(b > a){
//            System.out.println("b a dan boyukdur");
//        }else {
//            System.out.println("beraberdiler");
//        }
//        String c = a > b ? "true" : "false";

//        switch (a){
//            case 10 :
//                System.out.println("cavab 10 dur");break;
//
//            case 15:
//                System.out.println("15 dir"); break;
//
//            default:
//                System.out.println("azdir yas");
//
//        }


//        System.out.println("biribci reqem");
//        int a = input.nextInt();
//        System.out.println("ikinci reqem");
//        int b = input.nextInt();
//
//        input.nextLine();
//
//        System.out.println("operator");
//        String c = input.nextLine();
//
//
//        switch (c){
//            case "+":
//                System.out.println(a+b);break;
//            case "-":
//                System.out.println(a-b);break;
//            case "/"  :
//                System.out.println(a/b);break;
//            case "*" :
//                System.out.println(a*b);break;
//
//            default:
//                System.out.println("isare duz deyil");
//        }

//        int a = 10;
//
//        while( a > 0){
//            System.out.println(a);
//            --a;
//
//        }

//        int times = 0;
//
//        for(int counter= 0 ; counter<10 ; counter++){
//            System.out.println("*");
//
//            for (int counter2 = 0; counter2 < times; counter2++){
//                System.out.print("*");
//
//            }
//            times += 1;
//
//        }

//        int bolme = 2;
//
//        System.out.println("birinci eded ");
//        int num1 = input.nextInt();
//        System.out.println("ikinci  eded ");
//        int num2 = input.nextInt();
//
//        if(num1%num2 == 0 && num1>num2 ){
//            System.out.println("EBOB " + num1);
//        }else if(num2%num1 == 0 && num2>num1 ){
//            System.out.println("EKOB " + num2);
//        }else {
//            int quantity = 0;
//            int say = 0;
//            int[] vuruq = new int[quantity];
//            while (num1 >1){
//                if(num1%bolme == 0){
//                    int qiymet = num1/bolme;
//                    ++quantity;
//                    vuruq[say]= qiymet;
//
//                }else {
//                    bolme++;
//                }
//            }
//            for (int arr : vuruq){
//                System.out.println(arr);
//            }
//        }



//        int[] myArray = new int[4];
//
//        System.out.println(myArray[0]);

//        int[] arr = {2,1,3};
//
//        System.out.println(arr.toString());
//
//        int index = Arrays.binarySearch(arr,  2);
//
//        System.out.println();
//        System.out.println();


//        test(5);
//
//
//        boolean check = greeting(1);
//
//
//        cavab(check);

        Test tes = new Test();

        tes.check = true;
        tes.name = "nomre 1";

        tes.misal("misallar");

    }


//    public static void test(int age) {
//        System.out.println(age);
//    }
//
//    public static boolean greeting(int kod){
//        if (kod == 1){
//            return true;
//        }else {
//            return false;
//        }
//    }
//
//    public static void cavab(boolean ch){
//        System.out.println(ch);
//    }
//



//    public static void misal(){
//        System.out.println("misal");
//        misal2();
//
//    }
//
//    public static void misal2(){
//        System.out.println("misal2");
//    }







}