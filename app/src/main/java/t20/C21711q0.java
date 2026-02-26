package t20;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.splitinstall.internal.AbstractC11215y0;
import com.google.android.play.core.splitinstall.internal.C11166a1;
import com.google.android.play.core.splitinstall.zzo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: t20.q0 */
/* loaded from: classes.dex */
public final class C21711q0 extends AbstractC11215y0 {

    /* renamed from: j */
    public static C21711q0 f64108j;

    /* renamed from: g */
    public final Handler f64109g;

    /* renamed from: h */
    public final InterfaceC21679a0 f64110h;

    /* renamed from: i */
    public final Set f64111i;

    public C21711q0(Context context, InterfaceC21679a0 interfaceC21679a0) {
        super(new C11166a1("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.f64109g = new Handler(Looper.getMainLooper());
        this.f64111i = new LinkedHashSet();
        this.f64110h = interfaceC21679a0;
    }

    /* renamed from: g */
    public static synchronized C21711q0 m69511g(Context context) {
        try {
            if (f64108j == null) {
                f64108j = new C21711q0(context, zzo.INSTANCE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f64108j;
    }

    @Override // com.google.android.play.core.splitinstall.internal.AbstractC11215y0
    /* renamed from: a */
    public final void mo40524a(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        AbstractC21682c abstractC21682cM69477l = AbstractC21682c.m69477l(bundleExtra);
        this.f34898a.m40445a("ListenerRegistryBroadcastReceiver.onReceive: %s", abstractC21682cM69477l);
        InterfaceC21681b0 interfaceC21681b0Zza = this.f64110h.zza();
        if (abstractC21682cM69477l.mo69484g() != 3 || interfaceC21681b0Zza == null) {
            m69513i(abstractC21682cM69477l);
        } else {
            interfaceC21681b0Zza.mo40463a(abstractC21682cM69477l.mo69488k(), new C21707o0(this, abstractC21682cM69477l, intent, context));
        }
    }

    /* renamed from: i */
    public final synchronized void m69513i(AbstractC21682c abstractC21682c) {
        try {
            Iterator it = new LinkedHashSet(this.f64111i).iterator();
            while (it.hasNext()) {
                ((InterfaceC21684d) it.next()).mo16903a(abstractC21682c);
            }
            super.m40527d(abstractC21682c);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
