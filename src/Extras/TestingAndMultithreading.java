package Extras;
//multithreading and other use cases
class BruteForceWorker implements Runnable {
    private final int[] nums;
    private final int startI;
    private final int endI;

    // Each thread stores its own local maximums to avoid race conditions
    public int localMaxSum = Integer.MIN_VALUE;
    public int localStartIndex = 0;
    public int localEndIndex = 0;

    public BruteForceWorker(int[] nums, int startI, int endI) {
        this.nums = nums;
        this.startI = startI;
        this.endI = endI;
    }

    @Override
    public void run() {
        // Your exact Method 2 logic, but scoped down to this thread's workload
        for (int i = startI; i < endI; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum > localMaxSum) {
                    localMaxSum = sum;
                    localStartIndex = i;
                    localEndIndex = j;
                }
            }
        }
    }
}

public class TestingAndMultithreading {
    //Method 1: Naive Brute force
    public static int BruteMaxSubArray(int[] nums) {
        int maxStartIndex = 0,maxEndIndex = 0,maxSum = Integer.MIN_VALUE;
        //outer loop: starting index for subarray
        for (int i = 0; i < nums.length ; i++) {

            //inner loop: ending index for subarray
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                //calculates the sum
                for (int k = i; k <= j; k++) {
                    sum+=nums[k];
                }
                //if sum is bigger than current max update it
                if(sum>maxSum){
                    maxSum=sum;
                    maxStartIndex=i;
                    maxEndIndex=j;
                }

            }
        }
//        System.out.println(maxStartIndex+" "+maxEndIndex);
        return maxSum;
    }

    //Method 2: Optimised Brute Force
    public static int BetterBruteMaxSubArray(int[] nums) {
        int maxStartIndex = 0,maxEndIndex = 0,maxSum = Integer.MIN_VALUE;
        int sum =0;
        //outer loop: starting index for subarray
        for (int i = 0; i < nums.length ; i++) {

            //inner loop: ending index for subarray
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                //if sum is bigger than current max update it
                if(sum>maxSum){
                    maxSum=sum;
                    maxStartIndex=i;
                    maxEndIndex=j;
                }
            }
            sum =0;
        }
//        System.out.println(maxStartIndex+" "+maxEndIndex);
        return maxSum;

    }

    public static int ThreadedBetterBruteMaxSubArray(int[] nums) throws InterruptedException {
        int numThreads = 20; // Using 4 standard threads
        Thread[] threads = new Thread[numThreads];
        BruteForceWorker[] workers = new BruteForceWorker[numThreads];

        int chunkSize = nums.length / numThreads;

        // 1. Divide up the work and start the threads
        for (int i = 0; i < numThreads; i++) {
            int startI = i * chunkSize;
            // Ensure the last thread goes all the way to the end of the array
            int endI = (i == numThreads - 1) ? nums.length : (startI + chunkSize);

            workers[i] = new BruteForceWorker(nums, startI, endI);
            threads[i] = new Thread(workers[i]);
            threads[i].start(); // Starts execution in parallel
        }

        // 2. Wait for all threads to finish their execution
        int globalMaxSum = Integer.MIN_VALUE;
        int globalStart = 0;
        int globalEnd = 0;

        for (int i = 0; i < numThreads; i++) {
            threads[i].join(); // Pauses the main thread until threads[i] dies

            // 3. Combine results to find the overall maximum
            if (workers[i].localMaxSum > globalMaxSum) {
                globalMaxSum = workers[i].localMaxSum;
                globalStart = workers[i].localStartIndex;
                globalEnd = workers[i].localEndIndex;
            }
        }

        // System.out.println("Threaded Brute Indices: " + globalStart + " " + globalEnd);
        return globalMaxSum;
    }

    //Method 3: Kadane's Algorithm Linear time
    public static int KadaneMaxSubArray(int[] nums) {
        int global_max =Integer.MIN_VALUE;
        int global_start =0;
        int global_end =0;

        int running_total =0;
        int startIndex =0;

        for (int i = 0; i < nums.length; i++) {

            running_total+=nums[i]; // adds the current score to running total

            //if current total is surpassing global max we update it
            if(running_total>global_max){
                global_max = running_total;
                global_start = startIndex;
                global_end = i;
            }

            //ditch past values if running total is -ve
            if(running_total < 0 ){
                //we restart the subarray so its starting index changes
                startIndex = i+1;
                //even if the next number is -ve , it would be better than adding it running total that is already -ve
                running_total = 0;
            }
        }
//        System.out.println(global_start+" "+global_end);
        return global_max;
    }



    public static void main(String[] args){
        // 100,000 elements is perfect to show the massive gap between O(N^2) and O(N)
        int size = 100000;
        int[] arr = new int[size];

        // Fill the array with random numbers between -100 and 100
        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 201) - 100;
        }

        System.out.println("==================================================");
        System.out.println("   STARTING PERFORMANCE BENCHMARK (" + size + " ELEMENTS)");
        System.out.println("==================================================\n");

        // -----------------------------------------------------------------
        // METHOD 1: Naive Brute Force O(N^3)
        // -----------------------------------------------------------------
        // SAFEGUARD: 100k elements on O(N^3) takes hours. We skip it if size > 2000.
        if (size <= 2000) {
            long startTime = System.nanoTime();
            int result = BruteMaxSubArray(arr);
            long endTime = System.nanoTime();
            double duration = (endTime - startTime) / 1_000_000.0;
            System.out.println(String.format("1. Naive Brute O(N^3)   | Result: %-8d | Time: %.2f ms", result, duration));
        } else {
            System.out.println("1. Naive Brute O(N^3)   | SKIPPED (Array too large, would take hours!)");
        }

        // -----------------------------------------------------------------
        // METHOD 2: Optimised Brute Force O(N^2)
        // -----------------------------------------------------------------
        long startTimeBetter = System.nanoTime();
        int resultBetter = BetterBruteMaxSubArray(arr);
        long endTimeBetter = System.nanoTime();
        double durationBetter = (endTimeBetter - startTimeBetter) / 1_000_000.0;
        System.out.println(String.format("2. Better Brute O(N^2)  | Result: %-8d | Time: %.2f ms", resultBetter, durationBetter));

        // -----------------------------------------------------------------
        // METHOD 3: Kadane's Algorithm O(N)
        // -----------------------------------------------------------------
        long startTimeKadane = System.nanoTime();
        int resultKadane = KadaneMaxSubArray(arr);
        long endTimeKadane = System.nanoTime();
        double durationKadane = (endTimeKadane - startTimeKadane) / 1_000_000.0;
        System.out.println(String.format("3. Kadane's O(N)        | Result: %-8d | Time: %.2f ms", resultKadane, durationKadane));

        // -----------------------------------------------------------------
        // METHOD 4: Multi-Threaded Optimised Brute Force O(N^2)
        // -----------------------------------------------------------------
        try {
            long startTimeThreaded = System.nanoTime();
            int resultThreaded = ThreadedBetterBruteMaxSubArray(arr);
            long endTimeThreaded = System.nanoTime();
            double durationThreaded = (endTimeThreaded - startTimeThreaded) / 1_000_000.0;
            System.out.println(String.format("4. Threaded Brute O(N^2)| Result: %-8d | Time: %.2f ms", resultThreaded, durationThreaded));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("\n==================================================");

    }
}
