class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap < Character , Integer > res = new HashMap<>();
        HashMap < Character , Integer > ans = new HashMap<>();

        if ( s.length() != t.length() )
        {
            return false;
        }

        for ( int i = 0 ; i < s.length() ; i++ )
        {
            char c1 = s.charAt(i);
            res.put(c1,res.getOrDefault(c1,0)+1);
        }

        for ( int i = 0 ; i < t.length() ; i++ )
        {
            char c2 = t.charAt(i);
            ans.put(c2,ans.getOrDefault(c2,0)+1);
        }

        if ( res.equals(ans))
        {
            return true ;
        }
        else
        {
            return false;
        }
    }
}
