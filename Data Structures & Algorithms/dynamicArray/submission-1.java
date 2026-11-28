class DynamicArray {
    private int[] arr;
    private int end;

    public DynamicArray(int capacity) {
        arr = new int[capacity];
        end = -1;
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    // while calling the pushback method:
    // 	if arr is already full first call the resize method then add the new element
    public void pushback(int n) {
        if (getSize() == arr.length) {
            resize();
        }
        arr[++end] = n;
    }

    public int popback() {
        return arr[end--];
    }

    private void resize() {
        int len = arr.length;
        arr = Arrays.copyOf(arr, len * 2);
    }

    public int getSize() {
        return end + 1;
    }

    public int getCapacity() {
        return arr.length;
    }
}
