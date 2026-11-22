

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> s = new Stack<>();              // stores INDICES, not temperatures
        int[] arr = new int[temperatures.length];      // already filled with 0 by default

        // MISSING LOGIC: no need for a separate init loop or a special push of index 0.
        // Just process every day from i = 0.
        for (int i = 0; i < temperatures.length; i++) {

            // MISSING LOGIC: keep popping while today is warmer than the day on top of the stack.
            // Each popped day has just found its "next warmer day" = today (i).
            while (!s.isEmpty() && temperatures[i] > temperatures[s.peek()]) {
                int prev = s.pop();
                arr[prev] = i - prev;                  // number of days waited
            }

            // MISSING LOGIC: push today's index; it is still waiting for a warmer day.
            s.push(i);
        }

        // Anything left in the stack never found a warmer day, so its answer stays 0.
        return arr;
    }
}