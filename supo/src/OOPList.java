public interface OOPList<T> {

    void addHd(T value);

    // James: All good (with minor caveat that getHd() could be elided with getNth(0).
    T getHd();

    void removeHd();

    T getNth(int n);

    int getLength();
}

