class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> qR = new ArrayDeque<>();
        Queue<Integer> qD = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R')
                qR.offer(i);
            else 
                qD.offer(i);
        }

        while (!qR.isEmpty() && !qD.isEmpty()) {
            int idxR = qR.poll();
            int idxD = qD.poll();

            if (idxR < idxD)
                qR.offer(idxR + n);
            else
                qD.offer(idxD + n);
        }

        return qR.isEmpty() ? "Dire" : "Radiant";
    }
}