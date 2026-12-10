class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val resultMap = HashMap<String,MutableList<String>>()

        for(str in strs){
            val sortedValue = str.toCharArray().sorted().joinToString("")
            resultMap.getOrPut(sortedValue){ mutableListOf<String>()}.add(str)
        }
        return resultMap.values.toList()
    }
}
