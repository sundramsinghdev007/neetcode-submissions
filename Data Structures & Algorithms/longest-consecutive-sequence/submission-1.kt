class Solution {
    fun longestConsecutive(nums: IntArray): Int {  //[2,20,4,10,3,4,5]
        val mp = HashMap<Int,Int>()
        var res = 0
        for(num in nums){
            if(mp[num] == null){
                val left = mp[num - 1] ?: 0 //mp[2-1]?:0 = 0 ; 0, 0, 0  
                val right = mp[num + 1] ?: 0 //mp[2+1]?:0 = 0 , 0, 0, 0
                val sum = left + right + 1 //0+0 = 1 , 2, 3, 4
                mp[num] = sum
                mp[num - left] = sum
                mp[num + right] = sum
                res = maxOf(res, sum)
            }
        }
        return res
    }
}
