/*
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
*/

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int prevBucket = -2;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {

                if (prevBucket == i - 1) {
                    continue;
                }

                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    prevBucket = i + 1;
                }
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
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