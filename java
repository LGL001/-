package ch01.sec10;

public class Calculator {
    public static void main(String[] args) {
        int x = 1;
        int y = 2;
        int result = x + y;
        System.out.println(result);
    }
}


package ch02.sec02;

public class IntegerLiteralExample {
    public static void main(String[] args) {
        int var1 = 0b1011;  // 2진수
        int var2 = 0206;    // 8진수
        int var3 = 365;     // 10진수
        int var4 = 0xB3;    // 16진수

        System.out.println("var1: " + var1);
        System.out.println("var2: " + var2);
        System.out.println("var3: " + var3);
        System.out.println("var4: " + var4);
    }
}


package ch02.sec03;

public class CharExample {
    public static void main(String[] args) {
        char c1 = 'A';       // 문자 저장
        char c2 = 65;        // 유니코드 직접 저장

        char c3 = '가';      // 문자 저장
        char c4 = 44032;     // 유니코드 직접 저장

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
    }
}


package ch02.sec03;

public class FloatDoubleExample {
    public static void main(String[] args) {
        //정밀도 확인
        float var1 = 0.1234567890123456789f;
        double var2 = 0.1234567890123456789;
        System.out.println("var1: " + var1);
        System.out.println("var2: " + var2);

        //10의 거듭제곱 리터럴
        double var3 = 3e6;
        float var4 = 3e6f;
        double var5 = 2e-3;
        System.out.println("var3: " + var3);
        System.out.println("var4: " + var4);
        System.out.println("var5: " + var5);
    }
}


package ch02.sec03;

public class BooleanExample {
    public static void main(String[] args) {
        boolean stop = true;
        if(stop) {
            System.out.println("중지합니다.");
        } else {
            System.out.println("시작합니다.");
        }

        int x = 10;
        boolean result1 = (x == 20); //변수 x의 값이 20인가?
        boolean result2 = (x != 20); //변수 x의 값이 20이 아닌가?
        System.out.println("result1: " + result1);
        System.out.println("result2: " + result2);
    }
}
