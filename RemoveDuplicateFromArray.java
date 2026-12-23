public class RemoveDuplicateFromArray {
    public static void main(String[]args) {
        int[] array={1,1,1,2,2,2,3,3,3};
        int result = removeDuplicate(array);
        System.out.print(result);
    }

    public static int removeDuplicate(int[] arr) {
        int i=0;
        for(int j=i+1; j<arr.length; j++) {
            if(arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }
        return i+1;
    }
}