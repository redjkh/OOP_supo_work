public class OOPLinkedList<T> implements OOPList<T>{
    private OOPLinkedListElement<T> hd;

    public OOPLinkedList() {
        this.hd = null;
    }

    // adding elements
    @Override
    public void addHd(T value) {
        this.hd = new OOPLinkedListElement<T>(value, this.hd);
    }

    // getting elements
    @Override
    public T getHd() {
        if (this.hd == null) {
            throw new IllegalStateException("empty list you joker");
        }
        return this.hd.getX();
    }

    // removing elements
    @Override
    public void removeHd() {
        if (this.hd == null) {
            throw new IllegalStateException("empty list you joker");
        }
        this.hd = this.hd.getNext();
    }

    // get nth element
    @Override
    public T getNth(int n) {
        OOPLinkedListElement<T> tmp = this.hd;
        if (tmp == null) {
            throw new IllegalStateException("empty list you joker");
        }
        while (n > 0 && tmp != null) {
            tmp = tmp.getNext();
            n--;
        }
        if (tmp == null) {
            throw new IllegalStateException("index out of bounds!");
        }
        return tmp.getX();
    }

    // get length
    @Override
    public int getLength() {
        int counter = 0;
        OOPLinkedListElement<T> tmp = this.hd;
        while (tmp != null) {
            tmp = tmp.getNext();
            counter++;
        }
        return counter;
    }

}
