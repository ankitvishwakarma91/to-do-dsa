class Solution {
    int mod = (int) 1e9 + 7;

    public int[] NSL(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nsl = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            nsl[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return nsl;
    }

    public int[] NSR(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nsr = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            nsr[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return nsr;
    }

    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;

        long sum = 0;

        int[] nsl = NSL(arr);
        int[] nsr = NSR(arr);

        for (int i = 0; i < n; i++) {

            int left = i - nsl[i];
            int right = nsr[i] - i;

            long pr = left * right;

            long fin = pr * arr[i];

            sum = (sum + fin) % mod;
        }

        return (int) sum;
    }
}