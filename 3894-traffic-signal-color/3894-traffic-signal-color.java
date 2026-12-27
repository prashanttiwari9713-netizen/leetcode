class Solution {
    public String trafficSignal(int timer) {
        String st = "";
        if(timer == 0) st = "Green";
        else if (timer==30) st = "Orange";
        else if (timer>30 && timer <=90) st = "Red";
        else st ="Invalid";

        return st;
    }
}