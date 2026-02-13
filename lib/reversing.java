
public class reversing {

    public static void main(String[] args) {
        //code fr rversing an array
        int A[] = {3, 4, 5, 6, 7, 8, 9};
        int b[] = new int[7];
        int j = 0;
        int c[] = new int[7];
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + ",");
        }
        System.out.println("");
        for (int i = A.length - 1; i >= 0; i--) {
            b[j++] = A[i];
        }
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + ",");
        }
        System.out.println("");
        for (int i = 0; i< b.length ; i++) {

            c[i] = b[i];
        }
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + ",");
        }
        System.out.println("");

    }
}
