class Solution {

    fun encode(strs: List<String>): String {
        val encodedStr = StringBuilder()
        for(str in strs){
            encodedStr.append(str.length).append("#").append(str)
        }
        return encodedStr.toString();
    }

    fun decode(str: String): List<String> {
        val decodedStr = mutableListOf<String>()

        var i = 0 
        while(i < str.length - 1){
            var j = i + 1

            while(str[j] != '#'){
                j++
            }

            val lenght = str.substring(i,j).toInt()

            i = j + 1

            decodedStr.add(str.substring(i, i + lenght))

            i+=lenght

        }

        return decodedStr
    }
}
