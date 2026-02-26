package p315j$.util.stream;

import java.util.function.Supplier;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class StreamSupport {
    public static <T> Stream<T> stream(Supplier<? extends Spliterator<T>> supplier, int i11, boolean z11) {
        Objects.requireNonNull(supplier);
        return new C17221Y1(supplier, i11 & EnumC17207V2.f50065f, z11);
    }
}
