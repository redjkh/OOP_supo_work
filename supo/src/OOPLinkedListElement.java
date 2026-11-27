public class OOPLinkedListElement<T> {
    private final T x;
    private OOPLinkedListElement<T> next;

    public OOPLinkedListElement(T x, OOPLinkedListElement<T> next) {
        this.x = x;
        this.next = next;
    }

    public T getX() {
        return this.x;
    }

    public OOPLinkedListElement<T> getNext() {
        return this.next;
    }

    public void setNext(OOPLinkedListElement<T> next) {
        this.next = next;
    }
}
