package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.t1 */
/* loaded from: classes5.dex */
public abstract class AbstractC9081t1 extends AbstractC9095w0 {

    /* renamed from: a */
    public final AbstractC9086u1 f28741a;

    /* renamed from: b */
    public AbstractC9086u1 f28742b;

    /* renamed from: c */
    public boolean f28743c = false;

    public AbstractC9081t1(AbstractC9086u1 abstractC9086u1) {
        this.f28741a = abstractC9086u1;
        this.f28742b = (AbstractC9086u1) abstractC9086u1.mo34579j(4, null, null);
    }

    /* renamed from: l */
    public static final void m34565l(AbstractC9086u1 abstractC9086u1, AbstractC9086u1 abstractC9086u12) {
        C9107y2.m34605a().m34606b(abstractC9086u1.getClass()).mo34394f(abstractC9086u1, abstractC9086u12);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9067q2
    /* renamed from: a */
    public final /* synthetic */ InterfaceC9062p2 mo34493a() {
        return this.f28741a;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9095w0
    /* renamed from: c */
    public final /* synthetic */ AbstractC9095w0 mo34566c(AbstractC9100x0 abstractC9100x0) {
        m34568f((AbstractC9086u1) abstractC9100x0);
        return this;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC9081t1 clone() {
        AbstractC9081t1 abstractC9081t1 = (AbstractC9081t1) this.f28741a.mo34579j(5, null, null);
        abstractC9081t1.m34568f(mo34472g());
        return abstractC9081t1;
    }

    /* renamed from: f */
    public final AbstractC9081t1 m34568f(AbstractC9086u1 abstractC9086u1) {
        if (this.f28743c) {
            m34570j();
            this.f28743c = false;
        }
        m34565l(this.f28742b, abstractC9086u1);
        return this;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9057o2
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC9086u1 mo34472g() {
        if (this.f28743c) {
            return this.f28742b;
        }
        AbstractC9086u1 abstractC9086u1 = this.f28742b;
        C9107y2.m34605a().m34606b(abstractC9086u1.getClass()).mo34389a(abstractC9086u1);
        this.f28743c = true;
        return this.f28742b;
    }

    /* renamed from: j */
    public void m34570j() {
        AbstractC9086u1 abstractC9086u1 = (AbstractC9086u1) this.f28742b.mo34579j(4, null, null);
        m34565l(abstractC9086u1, this.f28742b);
        this.f28742b = abstractC9086u1;
    }
}
