
class Solution {
    public boolean hasMatch(String s, String p) {
        int idx = p.indexOf('*');

        String prefix = p.substring(0, idx);
        String suffix = p.substring(idx + 1);

        int first = s.indexOf(prefix);

        if (first == -1) {
            return false;
        }

        int second = s.indexOf(suffix, first + prefix.length());

        return second != -1;
    }
}
