class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        if (triplets.length == 1) {
            return triplets[0][0] == target[0] && triplets[0][1] == target[1] && triplets[0][2] == target[2];
        }

        int i = 0;
        while (i < triplets.length && (triplets[i][0] > target[0] || triplets[i][1] > target[1] || triplets[i][2] > target[2])) {
            i++;
        }
        if (i == triplets.length) return false;
        int[] curr = triplets[i++];

        for (int j = i; j < triplets.length; j++) {
            int[] potential = triplets[j];
            if (potential[0] > target[0] || potential[1] > target[1] || potential[2] > target[2]) continue;

            curr[0] = Math.max(curr[0], potential[0]);
            curr[1] = Math.max(curr[1], potential[1]);
            curr[2] = Math.max(curr[2], potential[2]);
        }

        return curr[0] == target[0] && curr[1] == target[1] && curr[2] == target[2];
    }
}
