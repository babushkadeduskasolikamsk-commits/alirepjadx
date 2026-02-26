package androidx.paging;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: androidx.paging.f0 */
/* loaded from: classes3.dex */
public final class C2356f0 {

    /* renamed from: g */
    public static final a f8504g = new a(null);

    /* renamed from: a */
    public final int f8505a;

    /* renamed from: b */
    public final int f8506b;

    /* renamed from: c */
    public final boolean f8507c;

    /* renamed from: d */
    public final int f8508d;

    /* renamed from: e */
    public final int f8509e;

    /* renamed from: f */
    public final int f8510f;

    /* renamed from: androidx.paging.f0$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C2356f0(int i11, int i12, boolean z11, int i13, int i14, int i15) {
        this.f8505a = i11;
        this.f8506b = i12;
        this.f8507c = z11;
        this.f8508d = i13;
        this.f8509e = i14;
        this.f8510f = i15;
        if (!z11 && i12 == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
        if (i14 == Integer.MAX_VALUE || i14 >= (i12 * 2) + i11) {
            if (!(i15 == Integer.MIN_VALUE || i15 > 0)) {
                throw new IllegalArgumentException("jumpThreshold must be positive to enable jumps or COUNT_UNDEFINED to disable jumping.");
            }
            return;
        }
        throw new IllegalArgumentException("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=" + i11 + ", prefetchDist=" + i12 + ", maxSize=" + i14);
    }

    public /* synthetic */ C2356f0(int i11, int i12, boolean z11, int i13, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i16 & 2) != 0 ? i11 : i12, (i16 & 4) != 0 ? true : z11, (i16 & 8) != 0 ? i11 * 3 : i13, (i16 & 16) != 0 ? Integer.MAX_VALUE : i14, (i16 & 32) != 0 ? Integer.MIN_VALUE : i15);
    }
}
