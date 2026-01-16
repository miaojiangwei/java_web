import java.util.logging.Logger;

public class Test {


    public static void main(String[] args) {


        Integer a = 1;


        System.out.println(a.toString());
        System.out.println(a.toString() instanceof String);

        String name ="123";
        System.out.println(name.length());
        System.out.println("类型："+String.valueOf(name).getClass());
        System.out.println(name instanceof String);
        System.out.println(name.getClass());
        System.out.println(name.getClass().equals(String.class));

    }
}
