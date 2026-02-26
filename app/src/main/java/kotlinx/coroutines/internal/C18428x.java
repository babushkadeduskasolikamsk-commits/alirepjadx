package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlinx.coroutines.internal.x */
/* loaded from: classes3.dex */
public final class C18428x {

    @NotNull
    private volatile AtomicReferenceArray<Object> array;

    public C18428x(int i11) {
        this.array = new AtomicReferenceArray<>(i11);
    }

    /* renamed from: a */
    public final int m59105a() {
        return this.array.length();
    }

    /* renamed from: b */
    public final Object m59106b(int i11) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i11 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i11);
        }
        return null;
    }

    /* renamed from: c */
    public final void m59107c(int i11, Object obj) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i11 < length) {
            atomicReferenceArray.set(i11, obj);
            return;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(RangesKt.coerceAtLeast(i11 + 1, length * 2));
        for (int i12 = 0; i12 < length; i12++) {
            atomicReferenceArray2.set(i12, atomicReferenceArray.get(i12));
        }
        atomicReferenceArray2.set(i11, obj);
        this.array = atomicReferenceArray2;
    }
}
