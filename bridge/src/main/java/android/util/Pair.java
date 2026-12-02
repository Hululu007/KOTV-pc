package android.util;

public class Pair<F, S> {
    public final F first;
    public final S second;

    public Pair(F first, S second) {
        this.first = first;
        this.second = second;
    }

    public static <A, B> Pair<A, B> create(A a, B b) {
        return new Pair<>(a, b);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pair)) return false;
        Pair<?, ?> other = (Pair<?, ?>) o;
        return java.util.Objects.equals(first, other.first)
                && java.util.Objects.equals(second, other.second);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(first, second);
    }
}