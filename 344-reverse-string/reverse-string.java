class Solution {
    public void reverseString(char[] s) {
        char temp =' ';
        int i = 0 , j = s.length-1;
        while(i<j){
            temp = s[j];
            s[j] = s[i];
            s[i] = temp;
            i++;
            j--; 
        }
    }
}