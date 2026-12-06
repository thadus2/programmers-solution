class Solution {
    public int[] solution(int[] sequence, int k) {
        int n = sequence.length;
        int start = n - 1;
        int end = n - 1;
        int minLen = 1000001;
        int sum = sequence[start];
        int[] arr = {};

        while (start >= 0) {
            if (end - start > minLen) break;

            if (sum == k) {
                arr = new int[] {start, end};
                minLen = end - start;
            }

            if (sum >= k) {
                //if (start == end) start--;

                sum -= sequence[end];
                end--;
            } else if (sum < k) {
                start--;
                if (start < 0) break;

                sum += sequence[start];
            }
        }

        return arr;
    }
}
