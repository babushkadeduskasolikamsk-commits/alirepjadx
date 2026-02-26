package b00;

import a00.C0013d;
import android.app.Activity;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: b00.n2 */
/* loaded from: classes5.dex */
public final class RunnableC3185n2 implements Runnable {

    /* renamed from: a */
    public final C3177l2 f11499a;

    /* renamed from: b */
    public final /* synthetic */ AbstractDialogInterfaceOnCancelListenerC3189o2 f11500b;

    public RunnableC3185n2(AbstractDialogInterfaceOnCancelListenerC3189o2 abstractDialogInterfaceOnCancelListenerC3189o2, C3177l2 c3177l2) {
        Objects.requireNonNull(abstractDialogInterfaceOnCancelListenerC3189o2);
        this.f11500b = abstractDialogInterfaceOnCancelListenerC3189o2;
        this.f11499a = c3177l2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractDialogInterfaceOnCancelListenerC3189o2 abstractDialogInterfaceOnCancelListenerC3189o2 = this.f11500b;
        if (abstractDialogInterfaceOnCancelListenerC3189o2.f11517b) {
            C3177l2 c3177l2 = this.f11499a;
            ConnectionResult connectionResultM14756b = c3177l2.m14756b();
            if (connectionResultM14756b.m33985d0()) {
                abstractDialogInterfaceOnCancelListenerC3189o2.f11446a.startActivityForResult(GoogleApiActivity.m34004a(abstractDialogInterfaceOnCancelListenerC3189o2.m14723b(), (PendingIntent) AbstractC13910m.m49335l(connectionResultM14756b.m33988t()), c3177l2.m14755a(), false), 1);
                return;
            }
            Activity activityM14723b = abstractDialogInterfaceOnCancelListenerC3189o2.m14723b();
            int iM33986i = connectionResultM14756b.m33986i();
            C0013d c0013d = abstractDialogInterfaceOnCancelListenerC3189o2.f11520e;
            if (c0013d.mo9d(activityM14723b, iM33986i, null) != null) {
                c0013d.m20t(abstractDialogInterfaceOnCancelListenerC3189o2.m14723b(), abstractDialogInterfaceOnCancelListenerC3189o2.f11446a, connectionResultM14756b.m33986i(), 2, abstractDialogInterfaceOnCancelListenerC3189o2);
            } else if (connectionResultM14756b.m33986i() != 18) {
                abstractDialogInterfaceOnCancelListenerC3189o2.m14813s(connectionResultM14756b, c3177l2.m14755a());
            } else {
                c0013d.m24x(abstractDialogInterfaceOnCancelListenerC3189o2.m14723b().getApplicationContext(), new C3181m2(this, c0013d.m23w(abstractDialogInterfaceOnCancelListenerC3189o2.m14723b(), abstractDialogInterfaceOnCancelListenerC3189o2)));
            }
        }
    }
}
