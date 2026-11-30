public class OOPArrayList implements OOPList<Integer> {

    // James: All good, but would be much better (since you are using geenrics) to have the class be OOPArrayList<T>
    // and the data array be T[] data. Then you can use it for any type, not just Integer.
    private int[] data;
    private int size;

    public OOPArrayList() {
        this.data = new int[4]; // 4 is my favourite number
        this.size = 0;
    }

    // add
    @Override
    public void addHd(Integer value) {
        if (this.size == this.data.length){
            this.doubleup();
        }
        for (int i = this.size; i > 0; i--) {
            this.data[i] = this.data[i - 1];
        }
        this.data[0] = value;
        this.size++;
    }

    @Override
    public Integer getHd() {
        return this.data[0];
    }

    @Override
    public void removeHd(){
        // James: I would argue that it would be better to create a new array ahd use system.arraycopy to copy the elements over, rather than shifting them all down one by one.
        // This is more efficient and simpler to read.
        for (int i = 0; i < this.size - 1; i++) {
            this.data[i] = this.data[i + 1];
        }
        this.size--;
    }

    @Override
    public Integer getNth(int n){
        return this.data[n];
    }

    @Override
    public int getLength(){
        return this.size;
    }

    // helper!
    private void doubleup() {
        int[] newData = new int[this.data.length * 2];
        System.arraycopy(this.data, 0, newData, 0, this.size);
        this.data = newData;
    }
}
