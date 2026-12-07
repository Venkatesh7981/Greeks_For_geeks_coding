class Solution {
    String removeDuplicates(String s) {
        
LinkedHashSet<Character> hs = new LinkedHashSet<>();
  for(int i =0;i<s.length();i++){
      hs.add(s.charAt(i));
  }
          String str ="";
 for(char ch :hs){
     str += ch;
 }
 return str;

    }
}
