class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int left = 1;
        int right = piles[piles.length - 1];

        while (left <= right) {
            int mid = (right + left) / 2;
            boolean success = canEat(piles, h, mid);

            if (success) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private boolean canEat(int[] piles, int h, int k) {
        int index = piles.length - 1;
        double hours = (double) h;
        double divisor = (double) k;


        while (index >= 0 && hours > 0) {
            double currPile = piles[index];
            double hoursTaken = Math.ceil(currPile / divisor);
            hours -= hoursTaken;
            index--;
        }

        return index < 0 && hours >= 0;
    }
}
