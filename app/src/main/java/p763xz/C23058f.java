package p763xz;

import android.content.Context;
import b00.InterfaceC3194q;
import com.google.android.gms.common.api.AbstractC8910d;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p542r3.AbstractC20647a;

/* renamed from: xz.f */
/* loaded from: classes5.dex */
public final class C23058f extends AbstractC20647a implements InterfaceC3194q {

    /* renamed from: o */
    public final Semaphore f68438o;

    /* renamed from: p */
    public final Set f68439p;

    public C23058f(Context context, Set set) {
        super(context);
        this.f68438o = new Semaphore(0);
        this.f68439p = set;
    }

    @Override // p542r3.AbstractC20647a
    /* renamed from: F */
    public final /* bridge */ /* synthetic */ Object mo66056F() throws InterruptedException {
        Iterator it = this.f68439p.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((AbstractC8910d) it.next()).mo14822j(this)) {
                i11++;
            }
        }
        try {
            this.f68438o.tryAcquire(i11, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // b00.InterfaceC3194q
    public final void onComplete() {
        this.f68438o.release();
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: r */
    public final void mo66068r() {
        this.f68438o.drainPermits();
        m66075h();
    }
}
