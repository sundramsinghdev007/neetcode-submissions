class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val result = mutableMapOf<String,MutableList<String>>()
        
        for(str in strs){
            val sortedStr = str.toCharArray().sorted().joinToString("")
            result.getOrPut(sortedStr){mutableListOf()}.add(str)
        }
        return result.values.toList()
    }
}
