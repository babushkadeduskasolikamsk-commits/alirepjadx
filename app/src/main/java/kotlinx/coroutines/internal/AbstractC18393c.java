package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.internal.c */
/* loaded from: classes3.dex */
public abstract class AbstractC18393c {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53598a = AtomicReferenceFieldUpdater.newUpdater(AbstractC18393c.class, Object.class, "_next$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53599b = AtomicReferenceFieldUpdater.newUpdater(AbstractC18393c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC18393c(AbstractC18393c abstractC18393c) {
        this._prev$volatile = abstractC18393c;
    }

    /* renamed from: b */
    public final void m58985b() {
        f53599b.set(this, null);
    }

    /* renamed from: d */
    public final AbstractC18393c m58986d() {
        AbstractC18393c abstractC18393cM58990h = m58990h();
        while (abstractC18393cM58990h != null && abstractC18393cM58990h.mo58991k()) {
            abstractC18393cM58990h = (AbstractC18393c) f53599b.get(abstractC18393cM58990h);
        }
        return abstractC18393cM58990h;
    }

    /* renamed from: e */
    public final AbstractC18393c m58987e() {
        AbstractC18393c abstractC18393cM58988f;
        AbstractC18393c abstractC18393cM58988f2 = m58988f();
        Intrinsics.checkNotNull(abstractC18393cM58988f2);
        while (abstractC18393cM58988f2.mo58991k() && (abstractC18393cM58988f = abstractC18393cM58988f2.m58988f()) != null) {
            abstractC18393cM58988f2 = abstractC18393cM58988f;
        }
        return abstractC18393cM58988f2;
    }

    /* renamed from: f */
    public final AbstractC18393c m58988f() {
        Object objM58989g = m58989g();
        if (objM58989g == AbstractC18391b.f53594a) {
            return null;
        }
        return (AbstractC18393c) objM58989g;
    }

    /* renamed from: g */
    public final Object m58989g() {
        return f53598a.get(this);
    }

    /* renamed from: h */
    public final AbstractC18393c m58990h() {
        return (AbstractC18393c) f53599b.get(this);
    }

    /* renamed from: k */
    public abstract boolean mo58991k();

    /* renamed from: l */
    public final boolean m58992l() {
        return m58988f() == null;
    }

    /* renamed from: m */
    public final boolean m58993m() {
        return AbstractC1425a.m5639a(f53598a, this, null, AbstractC18391b.f53594a);
    }

    /* renamed from: n */
    public final void m58994n() {
        Object obj;
        if (m58992l()) {
            return;
        }
        while (true) {
            AbstractC18393c abstractC18393cM58986d = m58986d();
            AbstractC18393c abstractC18393cM58987e = m58987e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53599b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC18393cM58987e);
            } while (!AbstractC1425a.m5639a(atomicReferenceFieldUpdater, abstractC18393cM58987e, obj, ((AbstractC18393c) obj) == null ? null : abstractC18393cM58986d));
            if (abstractC18393cM58986d != null) {
                f53598a.set(abstractC18393cM58986d, abstractC18393cM58987e);
            }
            if (!abstractC18393cM58987e.mo58991k() || abstractC18393cM58987e.m58992l()) {
                if (abstractC18393cM58986d == null || !abstractC18393cM58986d.mo58991k()) {
                    return;
                }
            }
        }
    }

    /* renamed from: o */
    public final boolean m58995o(AbstractC18393c abstractC18393c) {
        return AbstractC1425a.m5639a(f53598a, this, null, abstractC18393c);
    }
}
