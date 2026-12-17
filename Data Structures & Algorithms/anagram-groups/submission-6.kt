class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val resMap = HashMap<String,MutableList<String>>()
        
        for(str in strs){
            val sortedKey = str.toCharArray().sorted().joinToString("")
            resMap.getOrPut(sortedKey){ mutableListOf<String>()}.add(str)
        }

        return resMap.values.toList()
    }
}
