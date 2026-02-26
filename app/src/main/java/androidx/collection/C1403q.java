package androidx.collection;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.collection.q */
/* loaded from: classes.dex */
public final class C1403q extends AbstractC1391h {
    public /* synthetic */ C1403q(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 16 : i11);
    }

    /* renamed from: e */
    public final boolean m5573e(int i11) {
        m5574f(this.f4811b + 1);
        int[] iArr = this.f4810a;
        int i12 = this.f4811b;
        iArr[i12] = i11;
        this.f4811b = i12 + 1;
        return true;
    }

    /* renamed from: f */
    public final void m5574f(int i11) {
        int[] iArr = this.f4810a;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i11, (iArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f4810a = iArrCopyOf;
        }
    }

    public C1403q(int i11) {
        super(i11, null);
    }
}
