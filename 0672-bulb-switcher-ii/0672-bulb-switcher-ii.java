class Solution {
    public int flipLights(int b, int presses) {
        b = Math.min(b, 3);

        if (presses == 0) return 1;
        if (b == 1) return 2;
        if (b == 2) return presses == 1 ? 3 : 4;
        if (presses == 1) return 4;

        return presses == 2 ? 7 : 8;
    }
}