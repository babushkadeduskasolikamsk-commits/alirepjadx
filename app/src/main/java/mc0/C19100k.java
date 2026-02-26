package mc0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mc0.k */
/* loaded from: classes3.dex */
public final class C19100k {

    /* renamed from: c */
    public static final a f55799c = new a(null);

    /* renamed from: a */
    public int f55800a;

    /* renamed from: b */
    public final int[] f55801b = new int[10];

    /* renamed from: mc0.k$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: a */
    public final int m61425a(int i11) {
        return this.f55801b[i11];
    }

    /* renamed from: b */
    public final int m61426b() {
        if ((this.f55800a & 2) != 0) {
            return this.f55801b[1];
        }
        return -1;
    }

    /* renamed from: c */
    public final int m61427c() {
        if ((this.f55800a & 128) != 0) {
            return this.f55801b[7];
        }
        return 65535;
    }

    /* renamed from: d */
    public final int m61428d() {
        if ((this.f55800a & 16) != 0) {
            return this.f55801b[4];
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: e */
    public final int m61429e(int i11) {
        return (this.f55800a & 32) != 0 ? this.f55801b[5] : i11;
    }

    /* renamed from: f */
    public final boolean m61430f(int i11) {
        return ((1 << i11) & this.f55800a) != 0;
    }

    /* renamed from: g */
    public final void m61431g(C19100k other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int i11 = 0; i11 < 10; i11++) {
            if (other.m61430f(i11)) {
                m61432h(i11, other.m61425a(i11));
            }
        }
    }

    /* renamed from: h */
    public final C19100k m61432h(int i11, int i12) {
        if (i11 >= 0) {
            int[] iArr = this.f55801b;
            if (i11 < iArr.length) {
                this.f55800a = (1 << i11) | this.f55800a;
                iArr[i11] = i12;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final int m61433i() {
        return Integer.bitCount(this.f55800a);
    }
}
