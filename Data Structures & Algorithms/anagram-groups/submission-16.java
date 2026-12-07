class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> lookup=new HashMap<>();
        for(String str:strs){
            String key=computeKey(str);
            List<String> list=lookup.getOrDefault(key, new ArrayList<>());
            list.add(str);
            lookup.put(key, list);
        }
        return List.copyOf(lookup.values());
    }
    String computeKey(String str){
        int[] arr=new int[26];
        int len=str.length();
        for(int i=0; i<len; i++){
            arr[str.charAt(i)-'a']++;
        }
        return Arrays.toString(arr);
    }
}
