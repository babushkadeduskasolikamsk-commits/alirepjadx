package p315j$.util;

import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class Optional<T> {

    /* renamed from: b */
    public static final Optional f49731b = new Optional();

    /* renamed from: a */
    public final Object f49732a;

    public Optional() {
        this.f49732a = null;
    }

    public Optional(Object obj) {
        this.f49732a = Objects.requireNonNull(obj);
    }

    public static <T> Optional<T> ofNullable(T t11) {
        if (t11 != null) {
            return new Optional<>(t11);
        }
        return f49731b;
    }

    public T get() {
        T t11 = (T) this.f49732a;
        if (t11 != null) {
            return t11;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean isPresent() {
        return this.f49732a != null;
    }

    public T orElse(T t11) {
        T t12 = (T) this.f49732a;
        return t12 != null ? t12 : t11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Optional) {
            return Objects.equals(this.f49732a, ((Optional) obj).f49732a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f49732a);
    }

    public final String toString() {
        Object obj = this.f49732a;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }
}
