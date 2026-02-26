package p808z8;

import p326j9.C17475y;

/* renamed from: z8.k */
/* loaded from: classes4.dex */
public class C23360k extends AbstractC23354e {

    /* renamed from: z8.k$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23360k.this.m73922k();
            C23360k.this.m73920i();
            AbstractC23354e.m73911m("0");
        }
    }

    @Override // p808z8.AbstractC23354e
    /* renamed from: l */
    public void mo73923l() {
        try {
            C17475y.m57107c().m57110f(new a());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
