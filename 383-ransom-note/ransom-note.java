class Solution {
    public boolean canConstruct(String ran, String mag) {


        int[] count = new int[26];

        for(int i=0; i<mag.length(); i++){
            count[mag.charAt(i) - 'a']++;
        }

        for(int i=0; i<ran.length(); i++){
            if(count[ran.charAt(i) - 'a'] == 0){
                return false;
            }
            count[ran.charAt(i) - 'a']--;
        }

        return true;
    }
}