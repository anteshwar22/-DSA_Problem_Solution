
class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character,Character>map=new HashMap<>();
        if(t.length()!=s.length()) return false;

        for(int i=0;i<s.length();i++)
        {  
            char Schar=s.charAt(i);
            char Tchar=t.charAt(i);
            
            if(map.containsKey(Schar))
            {
                if(map.get(Schar)!=Tchar)
                {
                    return false;
                }
            }
            else
            {
                if(map.containsValue(Tchar))
                {
                    return false;

                }
            }
            map.put(Schar,Tchar);

        }
        return true;
    }
}