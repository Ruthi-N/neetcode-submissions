class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arrs= s.toCharArray();
        char[] arrt= t.toCharArray();
        Arrays.sort(arrs);
        Arrays.sort(arrt);
        int n;
        int m;
        n=s.length();
        m=t.length();
        if(m!=n)
        {
            return false;
        }
        for(int i=0;i<n;i++)
        {
            if(arrs[i]!=arrt[i])
            {
                return false;
            }
        }
        return true;


    }
}
