package e90;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: e90.c */
/* loaded from: classes4.dex */
public final class C14196c {

    /* renamed from: a */
    public final String f41958a;

    /* renamed from: b */
    public final boolean f41959b;

    public /* synthetic */ C14196c(String str, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z11);
    }

    /* renamed from: a */
    public final String m50211a() {
        return this.f41958a;
    }

    /* renamed from: b */
    public final boolean m50212b() {
        return this.f41959b;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof e90.C14196c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            e90.c r5 = (e90.C14196c) r5
            java.lang.String r1 = r4.f41958a
            java.lang.String r3 = r5.f41958a
            if (r1 != 0) goto L18
            if (r3 != 0) goto L16
            r1 = 1
            goto L1f
        L16:
            r1 = 0
            goto L1f
        L18:
            if (r3 != 0) goto L1b
            goto L16
        L1b:
            boolean r1 = e90.AbstractC14194a.m50207b(r1, r3)
        L1f:
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f41959b
            boolean r5 = r5.f41959b
            if (r1 == r5) goto L29
            return r2
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e90.C14196c.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        String str = this.f41958a;
        return ((str == null ? 0 : AbstractC14194a.m50208c(str)) * 31) + AbstractC2394o.m11299a(this.f41959b);
    }

    public String toString() {
        String str = this.f41958a;
        return "YPayButtonPersonalization(cashback=" + (str == null ? "null" : AbstractC14194a.m50209d(str)) + ", hasSplit=" + this.f41959b + ")";
    }

    public C14196c(String str, boolean z11) {
        this.f41958a = str;
        this.f41959b = z11;
    }
}
