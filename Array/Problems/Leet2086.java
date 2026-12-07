public int minimumBuckets(String hamsters) {
    int n = hamsters.length();
    int buckets = 0;

    for (int i = 0; i < n; i++) {
        if (hamsters.charAt(i) == 'H') {
            // 1. Greedy choice: place bucket at i + 1 to also cover i + 2
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                buckets++;
                i += 2; // Skip i + 1 (bucket) and i + 2 (already fed)
            }
            // 2. Fallback: place bucket at i - 1
            else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                buckets++;
            }
            // 3. Trapped hamster: cannot be fed from either side
            else {
                return -1;
            }
        }
    }

    return buckets;
}

void main() {
    String hamsters = "H..H";
    System.out.println(minimumBuckets(hamsters));
}