class Solution {

    public String encode(List<String> strs) {
        StringBuilder rb=new StringBuilder("");
        for(String str:strs){
            rb.append(';').append(str.length()).append(';').append(str);
        }
        return rb.toString();
    }

    public List<String> decode(String str) {
        List<String> res=new LinkedList<>();
        int cursor=0;
        int len=str.length();
        while(cursor<len){
            String substr=str.substring(cursor, len);
            int endCandidatePos=substr
            .indexOf(';', 0);
            int endLenPos=substr
            .indexOf(';', endCandidatePos+1);
            String lenStr=substr
            .substring(endCandidatePos+1, endLenPos);
            int lenCandidate=Integer.valueOf(lenStr);
            res.add(substr.substring(endLenPos+1, endLenPos+lenCandidate+1));
            cursor=cursor+endLenPos+lenCandidate+1;
        }
        return res;
    }
}
