
/**
 * @author ljx
 * @version 1.0.0
 * @create 2025/6/30 下午2:07
 */
public class 多个重复两次数据找一个不重复的数据 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10};
        for (int i = 1; i < arr.length; i++) {
            System.out.println(Integer.toBinaryString(arr[0]));
            System.out.println(Integer.toBinaryString(arr[i]));
            arr[0] = arr[0] ^ arr[i];
            System.out.println(Integer.toBinaryString(arr[0]));
            System.out.println("----------");
        }
        System.out.println(arr[0]);
    }
}
