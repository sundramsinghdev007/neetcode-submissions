class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val contMap = HashMap<Int,Int>()

        for(num in nums){
            contMap[num] = contMap.getOrDefault(num,0)+1
        }

        val minHeap = PriorityQueue<Pair<Int,Int>>(compareBy { it.first} )
        for((num,fer) in contMap){
            minHeap.add(Pair(fer,num))
            if(minHeap.size>k){
                minHeap.poll()
            }
        }

        val res = IntArray(k)
        for(i in k-1 downTo 0){
            res[i] = minHeap.poll().second
        }
        return res
    }
}
