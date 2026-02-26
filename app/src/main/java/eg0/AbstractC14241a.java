package eg0;

import android.content.Context;
import uf0.InterfaceC22225d;

/* renamed from: eg0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC14241a extends AbstractC14250j {

    /* renamed from: e */
    public final InterfaceC22225d f42066e;

    /* renamed from: f */
    public final int f42067f;

    /* renamed from: g */
    public final Runnable f42068g;

    /* renamed from: eg0.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC14241a.super.commit();
        }
    }

    public AbstractC14241a(InterfaceC22225d interfaceC22225d, Context context) {
        super(context);
        this.f42068g = new a();
        this.f42066e = interfaceC22225d;
        this.f42067f = 500;
    }

    @Override // eg0.AbstractC14250j, rg0.InterfaceC20816a
    public final synchronized void commit() {
        this.f42066e.mo52130a().removeCallbacks(this.f42068g);
        this.f42066e.mo52130a().postDelayed(this.f42068g, this.f42067f);
    }

    @Override // rg0.InterfaceC20816a
    /* renamed from: f */
    public final void mo50310f() {
        super.commit();
    }
}
