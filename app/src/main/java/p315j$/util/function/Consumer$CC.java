package p315j$.util.function;

import java.util.function.Consumer;
import p315j$.util.Objects;
import p315j$.util.concurrent.C17072t;

/* renamed from: j$.util.function.Consumer$-CC, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class Consumer$CC {
    public static Consumer $default$andThen(Consumer consumer, Consumer consumer2) {
        Objects.requireNonNull(consumer2);
        return new C17072t(3, consumer, consumer2);
    }
}
