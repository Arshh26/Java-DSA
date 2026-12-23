public class PlusOne {
    public static void main(String[] args) {
        int[] nums = {9,9,9,9};
        int[] result = addOne(nums);
        for(int x=0; x<=result.length-1; x++) {
            System.out.print("["+result[x]+"]");
        }
    }

    public static int[] addOne(int[] nums) {
        for(int i=nums.length-1; i>=0; i--) {
            if(nums[i] < 9) {
                nums[i]++;
                return nums;
            } else {
                nums[i] = 0;
            }
        }
        int[] temp = new int[nums.length + 1];
        temp[0] = 1;
        return temp;
    }
}