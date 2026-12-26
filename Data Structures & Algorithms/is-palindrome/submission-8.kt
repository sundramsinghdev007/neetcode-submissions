class Solution {
    fun isPalindrome(s: String): Boolean {
       var l = 0
       var r = s.length - 1

       while(l< r){
           if (!s[l].isLetterOrDigit()) {
                l += 1
                continue
            }
            if (!s[r].isLetterOrDigit()) {
                r -= 1
                continue
            }
            if(s[l].lowercase() != s[r].lowercase()){
                return false
            }
            l++
            r--
       }
       return true
    }
}
