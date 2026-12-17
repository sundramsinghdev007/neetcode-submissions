class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val indices = HashMap<Int,Int>()

        for((i, v) in nums.withIndex()){
            indices[v] = i
        }

        for((i, v) in nums.withIndex()){
            val diff = target - v
            if(indices.containsKey(diff) && indices[diff] != i){
                return intArrayOf(i, indices[diff]!!)
            }
        }

        return intArrayOf()

    }
}
