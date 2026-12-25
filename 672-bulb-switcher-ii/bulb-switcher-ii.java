class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);

        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (count % 2 != presses % 2)) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < n; i++) {
                int bulb = i + 1;
                boolean on = true;

                if ((mask & 1) != 0) on = !on;
                if ((mask & 2) != 0 && bulb % 2 == 0) on = !on;
                if ((mask & 4) != 0 && bulb % 2 == 1) on = !on;
                if ((mask & 8) != 0 && bulb % 3 == 1) on = !on;

                if (on) {
                    state |= (1 << i);
                }
            }

            states.add(state);
        }

        return states.size();
    }
}