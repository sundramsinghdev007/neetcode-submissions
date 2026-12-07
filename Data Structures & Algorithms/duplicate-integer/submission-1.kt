class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val res = HashSet<Int>()
        for(num in nums){
            if(res.contains(num)) return true
            res.add(num)
        }
        return false
    }
}
