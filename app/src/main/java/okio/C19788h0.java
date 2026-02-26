package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.h0 */
/* loaded from: classes3.dex */
public final class C19788h0 {

    /* renamed from: a */
    public static final C19788h0 f58466a = new C19788h0();

    /* renamed from: b */
    public static final int f58467b = 65536;

    /* renamed from: c */
    public static final C19786g0 f58468c = new C19786g0(new byte[0], 0, 0, false, false);

    /* renamed from: d */
    public static final int f58469d;

    /* renamed from: e */
    public static final AtomicReference[] f58470e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f58469d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i11 = 0; i11 < iHighestOneBit; i11++) {
            atomicReferenceArr[i11] = new AtomicReference();
        }
        f58470e = atomicReferenceArr;
    }

    /* renamed from: b */
    public static final void m63856b(C19786g0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f58461f != null || segment.f58462g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f58459d) {
            return;
        }
        AtomicReference atomicReferenceM63858a = f58466a.m63858a();
        C19786g0 c19786g0 = f58468c;
        C19786g0 c19786g02 = (C19786g0) atomicReferenceM63858a.getAndSet(c19786g0);
        if (c19786g02 == c19786g0) {
            return;
        }
        int i11 = c19786g02 != null ? c19786g02.f58458c : 0;
        if (i11 >= f58467b) {
            atomicReferenceM63858a.set(c19786g02);
            return;
        }
        segment.f58461f = c19786g02;
        segment.f58457b = 0;
        segment.f58458c = i11 + 8192;
        atomicReferenceM63858a.set(segment);
    }

    /* renamed from: c */
    public static final C19786g0 m63857c() {
        AtomicReference atomicReferenceM63858a = f58466a.m63858a();
        C19786g0 c19786g0 = f58468c;
        C19786g0 c19786g02 = (C19786g0) atomicReferenceM63858a.getAndSet(c19786g0);
        if (c19786g02 == c19786g0) {
            return new C19786g0();
        }
        if (c19786g02 == null) {
            atomicReferenceM63858a.set(null);
            return new C19786g0();
        }
        atomicReferenceM63858a.set(c19786g02.f58461f);
        c19786g02.f58461f = null;
        c19786g02.f58458c = 0;
        return c19786g02;
    }

    /* renamed from: a */
    public final AtomicReference m63858a() {
        return f58470e[(int) (Thread.currentThread().getId() & (f58469d - 1))];
    }
}
