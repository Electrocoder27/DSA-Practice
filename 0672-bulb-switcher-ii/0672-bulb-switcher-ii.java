class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<String> seen = new HashSet<>();

              
        for (int mask = 0; mask < 16; mask++) {
            int cnt = Integer.bitCount(mask); // how many buttons pressed in this combination

            // Only consider if the parity works with 'presses'
            if (cnt % 2 == presses % 2 && cnt <= presses) {
                int[] bulbs = new int[n];
                Arrays.fill(bulbs, 1); // initially all ON

                // Apply each button if it's pressed in this mask
                if ((mask & 1) != 0) { // Button 1: flip all
                    for (int i = 0; i < n; i++) bulbs[i] ^= 1;
                }
                if ((mask & 2) != 0) { // Button 2: flip evens
                    for (int i = 1; i < n; i += 2) bulbs[i] ^= 1;
                }
                if ((mask & 4) != 0) { // Button 3: flip odds
                    for (int i = 0; i < n; i += 2) bulbs[i] ^= 1;
                }
                if ((mask & 8) != 0) { // Button 4: flip (3k+1)
                    for (int i = 0; i < n; i += 3) bulbs[i] ^= 1;
                }

                // Convert state to string and add to set
                StringBuilder sb = new StringBuilder();
                for (int b : bulbs) sb.append(b);
                seen.add(sb.toString());
            }
        }

        return seen.size();
    }
}