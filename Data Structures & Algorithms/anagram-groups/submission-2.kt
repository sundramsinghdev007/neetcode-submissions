class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val result = HashMap<String,MutableList<String>>()
        
        for(str in strs){
            val sortedValue = str.toCharArray().sorted().joinToString("")
             result.getOrPut(sortedValue){ mutableListOf<String>() }.add(str)
        }
        return result.values.toList()
    }
}
