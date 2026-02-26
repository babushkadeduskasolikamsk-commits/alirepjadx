package androidx.collection;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.collection.v */
/* loaded from: classes.dex */
public final class C1408v extends ObjectList {
    public /* synthetic */ C1408v(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 16 : i11);
    }

    /* renamed from: c */
    public final boolean m5599c(Object obj) {
        m5600d(this.f4767b + 1);
        Object[] objArr = this.f4766a;
        int i11 = this.f4767b;
        objArr[i11] = obj;
        this.f4767b = i11 + 1;
        return true;
    }

    /* renamed from: d */
    public final void m5600d(int i11) {
        Object[] objArr = this.f4766a;
        if (objArr.length < i11) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i11, (objArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4766a = objArrCopyOf;
        }
    }

    public C1408v(int i11) {
        super(i11, null);
    }
}
