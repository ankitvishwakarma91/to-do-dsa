class Solution {
    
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

    public long sumSubarrayMins(int[] arr) {
        int n = arr.length;

        long sum = 0;

        int[] nsl = NSL(arr);
        int[] nsr = NSR(arr);

        for (int i = 0; i < n; i++) {

            int left = i - nsl[i];
            int right = nsr[i] - i;

            long pr = left * right;

            long fin = pr * arr[i];

            sum = (sum + fin);
        }

        return  sum;
    }

    public int[] NLL(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nsl = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }
            nsl[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return nsl;
    }

    public int[] NLR(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nsr = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }
            nsr[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return nsr;
    }

    public long sumSubarrayMax(int[] arr) {
        int n = arr.length;

        long sum = 0;

        int[] nsl = NLL(arr);
        int[] nsr = NLR(arr);

        for (int i = 0; i < n; i++) {

            int left = i - nsl[i];
            int right = nsr[i] - i;

            long pr = left * right;

            long fin = pr * arr[i];

            sum = (sum + fin);
        }

        return  sum;
    }


    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        // long sum = 0;

        // for (int i = 0; i < n; i++) {
        //     int max = nums[i];
        //     int min = nums[i];
        //     for (int j = i; j < n; j++) {
        //         max = Math.max(nums[j], max);
        //         min = Math.min(nums[j], min);

        //         sum += max - min;
        //     }
        // }

        // return sum;

        long sum = sumSubarrayMax(nums) - sumSubarrayMins(nums);
        return sum;
    }
}