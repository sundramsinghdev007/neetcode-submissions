class Solution {

    fun encode(strs: List<String>): String {
        if (strs.isEmpty()) return ""
        val res = StringBuilder()
        for (str in strs) {
            res.append(str.length).append('#').append(str)
        }
        return res.toString()
    }

    fun decode(encoded: String): List<String> {
        val resList = mutableListOf<String>()
        var i = 0 
        while (i < encoded.length-1){
            var j= i + 1

            while(encoded[j] != '#'){
                j++
            }

            val length = encoded.substring(i, j).toInt()

            i = j + 1

             resList.add(encoded.substring(i, i + length))
              i += length

        }
        return resList
    }
}
