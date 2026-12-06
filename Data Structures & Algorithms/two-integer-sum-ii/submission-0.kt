class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        val mp = HashMap<Int,Int>()
        for(i in numbers.indices){
            val temp = target - numbers[i]
            if(mp.containsKey(temp)){
                return intArrayOf(mp[temp]!!,i+1)
            }
            mp[numbers[i]] = i + 1
        }
        return intArrayOf()
    }
}
