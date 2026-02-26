package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.AbstractC18456p0;

/* loaded from: classes3.dex */
public class LockFreeLinkedListNode {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53590a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53591b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53592c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* renamed from: d */
    public final boolean m58960d(LockFreeLinkedListNode lockFreeLinkedListNode, int i11) {
        LockFreeLinkedListNode lockFreeLinkedListNodeM58969m;
        do {
            lockFreeLinkedListNodeM58969m = m58969m();
            if (lockFreeLinkedListNodeM58969m instanceof C18413m) {
                return (((C18413m) lockFreeLinkedListNodeM58969m).f53628d & i11) == 0 && lockFreeLinkedListNodeM58969m.m58960d(lockFreeLinkedListNode, i11);
            }
        } while (!lockFreeLinkedListNodeM58969m.m58961e(lockFreeLinkedListNode, this));
        return true;
    }

    /* renamed from: e */
    public final boolean m58961e(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
        f53591b.set(lockFreeLinkedListNode, this);
        f53590a.set(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!AbstractC1425a.m5639a(f53590a, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.m58966j(lockFreeLinkedListNode2);
        return true;
    }

    /* renamed from: f */
    public final boolean m58962f(LockFreeLinkedListNode lockFreeLinkedListNode) {
        f53591b.set(lockFreeLinkedListNode, this);
        f53590a.set(lockFreeLinkedListNode, this);
        while (m58967k() == this) {
            if (AbstractC1425a.m5639a(f53590a, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.m58966j(this);
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final void m58963g(int i11) {
        m58960d(new C18413m(i11), i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (androidx.concurrent.futures.AbstractC1425a.m5639a(kotlinx.coroutines.internal.LockFreeLinkedListNode.f53590a, r3, r2, ((kotlinx.coroutines.internal.C18427w) r4).f53650a) != false) goto L21;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.internal.LockFreeLinkedListNode m58964h() {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = m58958o()
            java.lang.Object r0 = r0.get(r7)
            kotlinx.coroutines.internal.LockFreeLinkedListNode r0 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = m58957n()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            goto L25
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = m58958o()
            boolean r0 = androidx.concurrent.futures.AbstractC1425a.m5639a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.mo58970q()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.C18427w
            if (r5 == 0) goto L4f
            if (r3 == 0) goto L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = m58957n()
            kotlinx.coroutines.internal.w r4 = (kotlinx.coroutines.internal.C18427w) r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = r4.f53650a
            boolean r2 = androidx.concurrent.futures.AbstractC1425a.m5639a(r5, r3, r2, r4)
            if (r2 != 0) goto L42
            goto L0
        L42:
            r2 = r3
            goto Lc
        L44:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = m58958o()
            java.lang.Object r2 = r4.get(r2)
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            goto Ld
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            r3 = r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.m58964h():kotlinx.coroutines.internal.LockFreeLinkedListNode");
    }

    /* renamed from: i */
    public final LockFreeLinkedListNode m58965i(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo58970q()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) f53591b.get(lockFreeLinkedListNode);
        }
        return lockFreeLinkedListNode;
    }

    /* renamed from: j */
    public final void m58966j(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53591b;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
            if (m58967k() != lockFreeLinkedListNode) {
                return;
            }
        } while (!AbstractC1425a.m5639a(f53591b, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (mo58970q()) {
            lockFreeLinkedListNode.m58964h();
        }
    }

    /* renamed from: k */
    public final Object m58967k() {
        return f53590a.get(this);
    }

    /* renamed from: l */
    public final LockFreeLinkedListNode m58968l() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object objM58967k = m58967k();
        C18427w c18427w = objM58967k instanceof C18427w ? (C18427w) objM58967k : null;
        if (c18427w != null && (lockFreeLinkedListNode = c18427w.f53650a) != null) {
            return lockFreeLinkedListNode;
        }
        Intrinsics.checkNotNull(objM58967k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (LockFreeLinkedListNode) objM58967k;
    }

    /* renamed from: m */
    public final LockFreeLinkedListNode m58969m() {
        LockFreeLinkedListNode lockFreeLinkedListNodeM58964h = m58964h();
        return lockFreeLinkedListNodeM58964h == null ? m58965i((LockFreeLinkedListNode) f53591b.get(this)) : lockFreeLinkedListNodeM58964h;
    }

    /* renamed from: q */
    public boolean mo58970q() {
        return m58967k() instanceof C18427w;
    }

    /* renamed from: r */
    public boolean m58971r() {
        return m58972s() == null;
    }

    /* renamed from: s */
    public final LockFreeLinkedListNode m58972s() {
        Object objM58967k;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            objM58967k = m58967k();
            if (objM58967k instanceof C18427w) {
                return ((C18427w) objM58967k).f53650a;
            }
            if (objM58967k == this) {
                return (LockFreeLinkedListNode) objM58967k;
            }
            Intrinsics.checkNotNull(objM58967k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objM58967k;
        } while (!AbstractC1425a.m5639a(f53590a, this, objM58967k, lockFreeLinkedListNode.m58973t()));
        lockFreeLinkedListNode.m58964h();
        return null;
    }

    /* renamed from: t */
    public final C18427w m58973t() {
        C18427w c18427w = (C18427w) f53592c.get(this);
        if (c18427w != null) {
            return c18427w;
        }
        C18427w c18427w2 = new C18427w(this);
        f53592c.set(this, c18427w2);
        return c18427w2;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return AbstractC18456p0.m59194a(this.receiver);
            }
        } + '@' + AbstractC18456p0.m59195b(this);
    }
}
