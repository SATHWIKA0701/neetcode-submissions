class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans="";
        String first=strs[0];
        if(strs.length==1)
        return first;
        for(int i=0;i<first.length();i++)
        {
            for(int j=0;j<strs.length;j++)
            {
              if(i<strs[j].length() && first.charAt(i)==strs[j].charAt(i))
              {
                continue;
              }
              else
              {
                return first.substring(0,i);
              }  
            }
        }
        return first;
    }
}