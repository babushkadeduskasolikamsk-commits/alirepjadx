package n20;

import i10.C15270j;

/* renamed from: n20.t */
/* loaded from: classes5.dex */
public final class C19362t extends AbstractRunnableC19359q {

    /* renamed from: b */
    public final /* synthetic */ C15270j f56765b;

    /* renamed from: c */
    public final /* synthetic */ AbstractRunnableC19359q f56766c;

    /* renamed from: d */
    public final /* synthetic */ C19342a0 f56767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19362t(C19342a0 c19342a0, C15270j c15270j, C15270j c15270j2, AbstractRunnableC19359q abstractRunnableC19359q) {
        super(c15270j);
        this.f56767d = c19342a0;
        this.f56765b = c15270j2;
        this.f56766c = abstractRunnableC19359q;
    }

    @Override // n20.AbstractRunnableC19359q
    /* renamed from: a */
    public final void mo40406a() {
        synchronized (this.f56767d.f56737f) {
            try {
                C19342a0.m62071n(this.f56767d, this.f56765b);
                if (this.f56767d.f56742k.getAndIncrement() > 0) {
                    this.f56767d.f56733b.m62098c("Already connected to the service.", new Object[0]);
                }
                C19342a0.m62073p(this.f56767d, this.f56766c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
