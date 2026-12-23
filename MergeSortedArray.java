public class MergeSortedArray {
    public static void main(String[]args) {
        int[] num1 = {2, 4, 5, 0, 0, 0, 0, 0, 0}; 
        int m = 3;
        int n = 6;
        int i = m-1;
        int[] num2 = {1, 2, 6, 7, 8, 9};
        int j = n-1;
        int k = num1.length-1;
        mergeArray(num1, i, num2, j, k);
        for(int x=0; x<num1.length; x++) {
            System.out.println("[ "+num1[x]+" ]");

        }
        
    }

    public static void mergeArray(int[] num1, int i, int[] num2, int j, int k) {
        while(i>=0 && j>=0) {
            System.out.println("i=" + i + ", j=" + j + ", k=" + k);
            if(num1[i] > num2[j]) {
                num1[k] = num1[i];
                i--;
            } else {
                num1[k] = num2[j];
                j--;
            }
            k--;
        }

        while(j>=0) {
            num1[k] = num2[j];
            j--;
            k--;
        }

    }
    
}
