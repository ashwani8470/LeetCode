
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {

                if (i > 0 && arr[i - 1] == 'a') {
                    continue;
                }

                if (i < n - 1 && arr[i + 1] == '.') {
                    arr[i + 1] = 'a';
                    count++;
                }
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'a';
                    count++;
                }
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
