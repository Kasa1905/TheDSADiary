class Solution {
    public int minSwapsCouples(int[] row) {
        return answer(row);
    }

    public int answer(int[] row){
        int n = row.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0 ;i<n ;i++){
            map.put(row[i], i);
        }

        int swap =0;

        for(int i=0 ;i<n-1 ;i+=2){
            int person = row[i];
            int partner = row[i] ^ 1;

            if(row[i+1] == partner){
                continue;
            }

            int partner_idx = map.get(partner);
            map.put(partner, i+1);
            map.put(row[i+1], partner_idx);
            int temp = row[partner_idx];
            row[partner_idx] = row[i+1];
            row[i+1] = temp;
            swap++;
        }

        return swap;
    }
}