

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // Bulbs are numbered 1 to 100; false = off, true = on
        boolean[] isOn = new boolean[101];
        
        // Flip the state for each bulb listed in the input
        for (int b : bulbs) {
            isOn[b] = !isOn[b];
        }
        
        // Build the result list from 1 to 100 (automatically sorted)
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                ans.add(i);
            }
        }
        
        return ans;
    }
}
