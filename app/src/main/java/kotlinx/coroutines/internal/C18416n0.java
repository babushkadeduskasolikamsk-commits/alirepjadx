package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.internal.n0 */
/* loaded from: classes3.dex */
public class C18416n0 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53629b = AtomicIntegerFieldUpdater.newUpdater(C18416n0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a */
    public InterfaceC18418o0[] f53630a;

    /* renamed from: a */
    public final void m59058a(InterfaceC18418o0 interfaceC18418o0) {
        interfaceC18418o0.mo58935b(this);
        InterfaceC18418o0[] interfaceC18418o0ArrM59063g = m59063g();
        int iM59060c = m59060c();
        m59067k(iM59060c + 1);
        interfaceC18418o0ArrM59063g[iM59060c] = interfaceC18418o0;
        interfaceC18418o0.setIndex(iM59060c);
        m59069m(iM59060c);
    }

    /* renamed from: b */
    public final InterfaceC18418o0 m59059b() {
        InterfaceC18418o0[] interfaceC18418o0Arr = this.f53630a;
        if (interfaceC18418o0Arr != null) {
            return interfaceC18418o0Arr[0];
        }
        return null;
    }

    /* renamed from: c */
    public final int m59060c() {
        return f53629b.get(this);
    }

    /* renamed from: e */
    public final boolean m59061e() {
        return m59060c() == 0;
    }

    /* renamed from: f */
    public final InterfaceC18418o0 m59062f() {
        InterfaceC18418o0 interfaceC18418o0M59059b;
        synchronized (this) {
            interfaceC18418o0M59059b = m59059b();
        }
        return interfaceC18418o0M59059b;
    }

    /* renamed from: g */
    public final InterfaceC18418o0[] m59063g() {
        InterfaceC18418o0[] interfaceC18418o0Arr = this.f53630a;
        if (interfaceC18418o0Arr == null) {
            InterfaceC18418o0[] interfaceC18418o0Arr2 = new InterfaceC18418o0[4];
            this.f53630a = interfaceC18418o0Arr2;
            return interfaceC18418o0Arr2;
        }
        if (m59060c() < interfaceC18418o0Arr.length) {
            return interfaceC18418o0Arr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC18418o0Arr, m59060c() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        InterfaceC18418o0[] interfaceC18418o0Arr3 = (InterfaceC18418o0[]) objArrCopyOf;
        this.f53630a = interfaceC18418o0Arr3;
        return interfaceC18418o0Arr3;
    }

    /* renamed from: h */
    public final boolean m59064h(InterfaceC18418o0 interfaceC18418o0) {
        boolean z11;
        synchronized (this) {
            if (interfaceC18418o0.mo58936e() == null) {
                z11 = false;
            } else {
                m59065i(interfaceC18418o0.getIndex());
                z11 = true;
            }
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.internal.InterfaceC18418o0 m59065i(int r6) {
        /*
            r5 = this;
            kotlinx.coroutines.internal.o0[] r0 = r5.f53630a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r5.m59060c()
            r2 = -1
            int r1 = r1 + r2
            r5.m59067k(r1)
            int r1 = r5.m59060c()
            if (r6 >= r1) goto L3d
            int r1 = r5.m59060c()
            r5.m59070n(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.m59070n(r6, r1)
            r5.m59069m(r1)
            goto L3d
        L3a:
            r5.m59068l(r6)
        L3d:
            int r6 = r5.m59060c()
            r6 = r0[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1 = 0
            r6.mo58935b(r1)
            r6.setIndex(r2)
            int r2 = r5.m59060c()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.C18416n0.m59065i(int):kotlinx.coroutines.internal.o0");
    }

    /* renamed from: j */
    public final InterfaceC18418o0 m59066j() {
        InterfaceC18418o0 interfaceC18418o0M59065i;
        synchronized (this) {
            interfaceC18418o0M59065i = m59060c() > 0 ? m59065i(0) : null;
        }
        return interfaceC18418o0M59065i;
    }

    /* renamed from: k */
    public final void m59067k(int i11) {
        f53629b.set(this, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m59068l(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.m59060c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            kotlinx.coroutines.internal.o0[] r2 = r5.f53630a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r0 = r0 + 2
            int r3 = r5.m59060c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.m59070n(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.C18416n0.m59068l(int):void");
    }

    /* renamed from: m */
    public final void m59069m(int i11) {
        while (i11 > 0) {
            InterfaceC18418o0[] interfaceC18418o0Arr = this.f53630a;
            Intrinsics.checkNotNull(interfaceC18418o0Arr);
            int i12 = (i11 - 1) / 2;
            InterfaceC18418o0 interfaceC18418o0 = interfaceC18418o0Arr[i12];
            Intrinsics.checkNotNull(interfaceC18418o0);
            InterfaceC18418o0 interfaceC18418o02 = interfaceC18418o0Arr[i11];
            Intrinsics.checkNotNull(interfaceC18418o02);
            if (((Comparable) interfaceC18418o0).compareTo(interfaceC18418o02) <= 0) {
                return;
            }
            m59070n(i11, i12);
            i11 = i12;
        }
    }

    /* renamed from: n */
    public final void m59070n(int i11, int i12) {
        InterfaceC18418o0[] interfaceC18418o0Arr = this.f53630a;
        Intrinsics.checkNotNull(interfaceC18418o0Arr);
        InterfaceC18418o0 interfaceC18418o0 = interfaceC18418o0Arr[i12];
        Intrinsics.checkNotNull(interfaceC18418o0);
        InterfaceC18418o0 interfaceC18418o02 = interfaceC18418o0Arr[i11];
        Intrinsics.checkNotNull(interfaceC18418o02);
        interfaceC18418o0Arr[i11] = interfaceC18418o0;
        interfaceC18418o0Arr[i12] = interfaceC18418o02;
        interfaceC18418o0.setIndex(i11);
        interfaceC18418o02.setIndex(i12);
    }
}
