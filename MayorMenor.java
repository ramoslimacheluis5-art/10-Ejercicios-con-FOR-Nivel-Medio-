public class MayorMenor {
    public static void main(String[] args) {
        int[] nums = {15, 3, 28, 7, 1};
        int mayor = nums[0], menor = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > mayor) mayor = nums[i];
            if (nums[i] < menor) menor = nums[i];
        }
        System.out.println("Mayor: " + mayor + ", Menor: " + menor);
    }
}