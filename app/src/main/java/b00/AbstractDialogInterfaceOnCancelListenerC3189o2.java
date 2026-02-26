package b00;

import a00.C0013d;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;
import y00.HandlerC23096i;

/* renamed from: b00.o2 */
/* loaded from: classes.dex */
public abstract class AbstractDialogInterfaceOnCancelListenerC3189o2 extends AbstractC3162i implements DialogInterface.OnCancelListener {

    /* renamed from: b */
    public volatile boolean f11517b;

    /* renamed from: c */
    public final AtomicReference f11518c;

    /* renamed from: d */
    public final Handler f11519d;

    /* renamed from: e */
    public final C0013d f11520e;

    public AbstractDialogInterfaceOnCancelListenerC3189o2(InterfaceC3166j interfaceC3166j, C0013d c0013d) {
        super(interfaceC3166j);
        this.f11518c = new AtomicReference(null);
        this.f11519d = new HandlerC23096i(Looper.getMainLooper());
        this.f11520e = c0013d;
    }

    /* renamed from: n */
    public static final int m14808n(C3177l2 c3177l2) {
        if (c3177l2 == null) {
            return -1;
        }
        return c3177l2.m14755a();
    }

    @Override // b00.AbstractC3162i
    /* renamed from: e */
    public final void mo14724e(int i11, int i12, Intent intent) {
        C3177l2 c3177l2 = (C3177l2) this.f11518c.get();
        if (i11 != 1) {
            if (i11 == 2) {
                int iMo12i = this.f11520e.mo12i(m14723b());
                if (iMo12i == 0) {
                    m14812r();
                    return;
                } else {
                    if (c3177l2 == null) {
                        return;
                    }
                    if (c3177l2.m14756b().m33986i() == 18 && iMo12i == 18) {
                        return;
                    }
                }
            }
        } else if (i12 == -1) {
            m14812r();
            return;
        } else if (i12 == 0) {
            if (c3177l2 != null) {
                m14813s(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c3177l2.m14756b().toString()), m14808n(c3177l2));
                return;
            }
            return;
        }
        if (c3177l2 != null) {
            m14813s(c3177l2.m14756b(), c3177l2.m14755a());
        }
    }

    @Override // b00.AbstractC3162i
    /* renamed from: f */
    public final void mo14725f(Bundle bundle) {
        super.mo14725f(bundle);
        if (bundle != null) {
            this.f11518c.set(bundle.getBoolean("resolving_error", false) ? new C3177l2(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // b00.AbstractC3162i
    /* renamed from: i */
    public final void mo14728i(Bundle bundle) {
        super.mo14728i(bundle);
        C3177l2 c3177l2 = (C3177l2) this.f11518c.get();
        if (c3177l2 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c3177l2.m14755a());
        bundle.putInt("failed_status", c3177l2.m14756b().m33986i());
        bundle.putParcelable("failed_resolution", c3177l2.m14756b().m33988t());
    }

    @Override // b00.AbstractC3162i
    /* renamed from: j */
    public void mo14729j() {
        super.mo14729j();
        this.f11517b = true;
    }

    @Override // b00.AbstractC3162i
    /* renamed from: k */
    public void mo14730k() {
        super.mo14730k();
        this.f11517b = false;
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void m14812r() {
        this.f11518c.set(null);
        mo14745p();
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void m14813s(ConnectionResult connectionResult, int i11) {
        this.f11518c.set(null);
        mo14744o(connectionResult, i11);
    }

    /* renamed from: o */
    public abstract void mo14744o(ConnectionResult connectionResult, int i11);

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m14813s(new ConnectionResult(13, null), m14808n((C3177l2) this.f11518c.get()));
    }

    /* renamed from: p */
    public abstract void mo14745p();

    /* renamed from: q */
    public final void m14811q(ConnectionResult connectionResult, int i11) {
        C3177l2 c3177l2 = new C3177l2(connectionResult, i11);
        if (AbstractC3269r.m14909a(this.f11518c, null, c3177l2)) {
            this.f11519d.post(new RunnableC3185n2(this, c3177l2));
        }
    }
}
