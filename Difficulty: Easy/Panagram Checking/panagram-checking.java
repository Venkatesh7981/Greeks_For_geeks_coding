class Solution {
    public static boolean checkPangram(String s) {
        // code here
        s = s.toLowerCase();

               HashSet<Character> hs = new HashSet<Character>();
               for(int i =0;i<s.length();i++){
                   char ch = s.charAt(i);
                   if(ch == ' ' || ch == ',' || ch == '.'){
                       continue;
                   }else{
                       hs.add(ch);
                   }
               }

               if(hs.size() == 26){
                   return true;
               }else{
                   return false;
               }
    }
}