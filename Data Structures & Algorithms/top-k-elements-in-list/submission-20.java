class Solution {
    record Element(
        int val,
        int freq
    ){}
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Element> freqs=new HashMap<>();
        int len=nums.length;
        for(int i=0; i<len; i++){
            Element element=freqs.getOrDefault(
                    nums[i],
                    new Element(nums[i],0)
                );
            int freq=element.freq+1;
            freqs.put(
                nums[i],
                new Element(
                    nums[i],
                    freq
                )
            );
        }
        PriorityQueue<Element> pq=new PriorityQueue<>(
            Comparator.comparingInt(Element::freq).reversed()
        );
        for(Map.Entry<Integer, Element> entry:freqs.entrySet()){
            pq.offer(entry.getValue());
        }
        int[] res=new int[k];
        for(int i=0; i<k; i++){
            res[i]=pq.poll().val;
        }
        return res;
    }
}
