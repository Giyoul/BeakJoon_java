import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    private class MineralGroup implements Comparable<MineralGroup>{
        int diamondCount;
        int ironCount;
        int stoneCount;
        
        public MineralGroup(int diamondCount, int ironCount, int stoneCount) {
            this.diamondCount = diamondCount;
            this.ironCount = ironCount;
            this.stoneCount = stoneCount;
        }
        
        @Override
        public int compareTo(MineralGroup o) {
            if(this.diamondCount != o.diamondCount) return o.diamondCount - this.diamondCount;
            if(this.ironCount != o.ironCount) return o.ironCount - this.ironCount;
            return o.stoneCount - this.stoneCount;
        }
    }
    
    public int solution(int[] picks, String[] minerals) {
        Queue<MineralGroup> pq = new PriorityQueue<>();
        int totalPicks = picks[0] + picks[1] + picks[2];
        int limit = Math.min(totalPicks * 5, minerals.length);
        
        // 5개씩 그룹으로 끊고, dia 가장 많은거 -> iron 많은거 -> 돌 많은거 순으로 pq에 넣어.
        for(int group = 0; group < limit; group+=5) {
            int diamondCount = 0, ironCount = 0, stoneCount = 0;
            for(int index = group; index < Math.min(minerals.length, group + 5); index++) {
                if(minerals[index].equals("diamond")) diamondCount++;
                if(minerals[index].equals("iron")) ironCount++;
                if(minerals[index].equals("stone")) stoneCount++;
            }
            
            pq.add(new MineralGroup(diamondCount, ironCount, stoneCount));
        }
        
        // 앞에부터 다이아 -> 철 -> 돌곡을 쓰도록 해서 비용 계산.
        int answer = 0;
        while(!pq.isEmpty()) {
            MineralGroup currentMineralGroup = pq.poll();
            if (picks[0] > 0) {          // 다이아 곡괭이
                picks[0]--;
                answer += currentMineralGroup.diamondCount + currentMineralGroup.ironCount + currentMineralGroup.stoneCount;
            } else if (picks[1] > 0) {   // 철 곡괭이
                picks[1]--;
                answer += currentMineralGroup.diamondCount * 5 + currentMineralGroup.ironCount + currentMineralGroup.stoneCount;
            } else if (picks[2] > 0) {   // 돌 곡괭이
                picks[2]--;
                answer += currentMineralGroup.diamondCount * 25 + currentMineralGroup.ironCount * 5 + currentMineralGroup.stoneCount;
            } else break;
        }
        
        return answer;
    }
}