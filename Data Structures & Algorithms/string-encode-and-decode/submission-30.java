class Solution {

    public String encode(List<String> strs) {
        StringBuilder rb=new StringBuilder("");
        for(String str:strs){
            rb.append(str.length()).append(';').append(str);
        }
        return rb.toString();
    }

    public List<String> decode(String str) {
        List<String> res=new LinkedList<>();
        int cursor=0;
        int len=str.length();
        while(cursor<len){
           int endLenPos=str
            .indexOf(';', cursor);
            String lenStr=str
            .substring(cursor, endLenPos);
            int lenCandidate=Integer.valueOf(lenStr);
            res.add(str.substring(endLenPos+1, endLenPos+lenCandidate+1));
            cursor=endLenPos+lenCandidate+1;
        }
        return res;
    }
}
