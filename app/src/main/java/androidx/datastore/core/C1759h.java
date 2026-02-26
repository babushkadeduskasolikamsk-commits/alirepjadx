package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* renamed from: androidx.datastore.core.h */
/* loaded from: classes.dex */
public final class C1759h {

    /* renamed from: a */
    public final InterfaceC18369w0 f6571a;

    public C1759h() {
        C1783y c1783y = C1783y.f6607b;
        Intrinsics.checkNotNull(c1783y, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f6571a = AbstractC18311i1.m58842a(c1783y);
    }

    /* renamed from: a */
    public final AbstractC1780v m8000a() {
        return (AbstractC1780v) this.f6571a.getValue();
    }

    /* renamed from: b */
    public final InterfaceC18294d m8001b() {
        return this.f6571a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.datastore.core.AbstractC1780v m8002c(androidx.datastore.core.AbstractC1780v r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlinx.coroutines.flow.w0 r0 = r5.f6571a
        L7:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            androidx.datastore.core.v r2 = (androidx.datastore.core.AbstractC1780v) r2
            boolean r3 = r2 instanceof androidx.datastore.core.C1777s
            if (r3 == 0) goto L14
            r3 = 1
            goto L1a
        L14:
            androidx.datastore.core.y r3 = androidx.datastore.core.C1783y.f6607b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
        L1a:
            if (r3 == 0) goto L1d
            goto L2b
        L1d:
            boolean r3 = r2 instanceof androidx.datastore.core.C1755d
            if (r3 == 0) goto L2d
            int r3 = r6.m8045a()
            int r4 = r2.m8045a()
            if (r3 <= r4) goto L31
        L2b:
            r2 = r6
            goto L31
        L2d:
            boolean r3 = r2 instanceof androidx.datastore.core.C1763l
            if (r3 == 0) goto L38
        L31:
            boolean r1 = r0.mo58754e(r1, r2)
            if (r1 == 0) goto L7
            return r2
        L38:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.C1759h.m8002c(androidx.datastore.core.v):androidx.datastore.core.v");
    }
}
