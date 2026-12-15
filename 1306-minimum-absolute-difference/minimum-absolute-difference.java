class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(arr);
        int minDiff = Integer.MAX_VALUE;

        for(int i = 0; i<arr.length -1; i++){
            minDiff = Math.min(arr[i+1] - arr[i], minDiff);
        }

        for(int i = 0; i<arr.length - 1;i++){
            if(arr[i+1] - arr[i] == minDiff){
                List<Integer> temp = new ArrayList<>();
                temp.add(arr[i]);
                temp.add(arr[i+1]);
                list.add(temp);
            }
        }

        return list;
    }
}