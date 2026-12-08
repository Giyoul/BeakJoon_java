class Solution {
    public int solution(int[][] signals) {
        int answer = -1;
        int signalSize = signals.length;
        int limit = 1;
        
        // 모든 신호등의 최소 공배수 구하기. => limit
        for(int signalIndex = 0; signalIndex < signalSize; signalIndex++) {
            limit = lcm(limit, signals[signalIndex][0] + signals[signalIndex][1] + signals[signalIndex][2]);
        }
        
        // limit까지 반복하며 해당 노란불일때 나머지가 다 노란불인지 확인하기.
        for(int time = 0; time < limit; time++) {
            boolean allYellow = true;
            for(int signalIndex = 0; signalIndex < signalSize; signalIndex++) {
                int signalTime = time % (signals[signalIndex][0] + signals[signalIndex][1] + signals[signalIndex][2]);
                if (signalTime < signals[signalIndex][0] || signalTime >= signals[signalIndex][0] + signals[signalIndex][1]) {
                    allYellow = false;
                    break;
                }
            }
            if(allYellow) {
                return time + 1;
            }
        }
        
        return -1;
    }
    
    // 최소 공배수
    private int lcm(int num1, int num2) {
        return (num1 / gcd(num1, num2)) * num2;
    }
        
    // 최대 공약수
    private int gcd(int num1, int num2) {
        while(num2 != 0) {
            int left = num1 % num2;
            num1 = num2;
            num2 = left;
        }
        return num1;
    }
}