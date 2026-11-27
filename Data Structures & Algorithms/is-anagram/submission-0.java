class Solution {
    public boolean isAnagram(String s, String t) {
    HashMap<Character,Integer>sap=new HashMap<>();
    
    for(char ch:s.toCharArray()){
        sap.put(ch,sap.getOrDefault(ch,0)+1);
    }
    for(char ph:t.toCharArray()){
        sap.put(ph,sap.getOrDefault(ph,0)-1);
        if (sap.get(ph) == 0) {
                sap.remove(ph);
            }
    }
    return sap.isEmpty();
    }
}
