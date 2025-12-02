public class Q4 {
    public static void main(String[] args) {
        int x = 5;
        System.out.println(x++);
        System.out.println(++x);

        int z = 3;
        int y = z++ + ++z + z--;
        System.out.println("z = " + z + ", y = " + y);
    }
}