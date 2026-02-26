package ua0;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;

/* renamed from: ua0.d0 */
/* loaded from: classes3.dex */
public final class C22092d0 {

    /* renamed from: e */
    public static final a f65672e = new a(null);

    /* renamed from: f */
    public static final long[] f65673f = new long[0];

    /* renamed from: a */
    public final InterfaceC21492f f65674a;

    /* renamed from: b */
    public final Function2 f65675b;

    /* renamed from: c */
    public long f65676c;

    /* renamed from: d */
    public final long[] f65677d;

    /* renamed from: ua0.d0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C22092d0(InterfaceC21492f descriptor, Function2 readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.f65674a = descriptor;
        this.f65675b = readIfAbsent;
        int iMo68982d = descriptor.mo68982d();
        if (iMo68982d <= 64) {
            this.f65676c = iMo68982d != 64 ? (-1) << iMo68982d : 0L;
            this.f65677d = f65673f;
        } else {
            this.f65676c = 0L;
            this.f65677d = m70463e(iMo68982d);
        }
    }

    /* renamed from: a */
    public final void m70459a(int i11) {
        if (i11 < 64) {
            this.f65676c |= 1 << i11;
        } else {
            m70460b(i11);
        }
    }

    /* renamed from: b */
    public final void m70460b(int i11) {
        int i12 = (i11 >>> 6) - 1;
        long[] jArr = this.f65677d;
        jArr[i12] = jArr[i12] | (1 << (i11 & 63));
    }

    /* renamed from: c */
    public final int m70461c() {
        int length = this.f65677d.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            int i13 = i12 * 64;
            long j11 = this.f65677d[i11];
            while (j11 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j11);
                j11 |= 1 << iNumberOfTrailingZeros;
                int i14 = iNumberOfTrailingZeros + i13;
                if (((Boolean) this.f65675b.invoke(this.f65674a, Integer.valueOf(i14))).booleanValue()) {
                    this.f65677d[i11] = j11;
                    return i14;
                }
            }
            this.f65677d[i11] = j11;
            i11 = i12;
        }
        return -1;
    }

    /* renamed from: d */
    public final int m70462d() {
        int iNumberOfTrailingZeros;
        int iMo68982d = this.f65674a.mo68982d();
        do {
            long j11 = this.f65676c;
            if (j11 == -1) {
                if (iMo68982d > 64) {
                    return m70461c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j11);
            this.f65676c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f65675b.invoke(this.f65674a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }

    /* renamed from: e */
    public final long[] m70463e(int i11) {
        long[] jArr = new long[(i11 - 1) >>> 6];
        if ((i11 & 63) != 0) {
            jArr[ArraysKt.getLastIndex(jArr)] = (-1) << i11;
        }
        return jArr;
    }
}
