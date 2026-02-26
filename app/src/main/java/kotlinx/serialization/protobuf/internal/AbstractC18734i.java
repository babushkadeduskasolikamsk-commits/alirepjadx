package kotlinx.serialization.protobuf.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* renamed from: kotlinx.serialization.protobuf.internal.i */
/* loaded from: classes3.dex */
public abstract class AbstractC18734i {

    /* renamed from: a */
    public long[] f54309a = new long[8];

    /* renamed from: b */
    public int f54310b = -1;

    /* renamed from: J */
    public final void m60350J() {
        long[] jArr = this.f54309a;
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length * 2);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        this.f54309a = jArrCopyOf;
    }

    /* renamed from: K */
    public final long m60351K() {
        int i11 = this.f54310b;
        if (i11 == -1) {
            return 19500L;
        }
        return this.f54309a[i11];
    }

    /* renamed from: L */
    public final long m60352L() {
        int i11 = this.f54310b;
        if (i11 < 0) {
            throw new SerializationException("No tag in stack for requested element");
        }
        long[] jArr = this.f54309a;
        this.f54310b = i11 - 1;
        return jArr[i11];
    }

    /* renamed from: M */
    public final long m60353M() {
        int i11 = this.f54310b;
        if (i11 == -1) {
            return 19500L;
        }
        long[] jArr = this.f54309a;
        this.f54310b = i11 - 1;
        return jArr[i11];
    }

    /* renamed from: N */
    public final void m60354N(long j11) {
        if (j11 == 19500) {
            return;
        }
        int i11 = this.f54310b + 1;
        this.f54310b = i11;
        if (i11 >= this.f54309a.length) {
            m60350J();
        }
        this.f54309a[i11] = j11;
    }
}
