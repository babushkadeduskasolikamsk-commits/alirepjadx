package p615t4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.AbstractC2995m;
import kotlin.jvm.internal.Intrinsics;
import p543r4.C20652b;
import p697w4.AbstractC22656j;
import p697w4.AbstractC22658l;
import p732x4.InterfaceC22905c;

/* renamed from: t4.i */
/* loaded from: classes.dex */
public final class C21747i extends AbstractC21745g {

    /* renamed from: f */
    public final ConnectivityManager f64169f;

    /* renamed from: g */
    public final a f64170g;

    /* renamed from: t4.i$a */
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            AbstractC2995m.m14047e().mo14050a(AbstractC21748j.f64172a, "Network capabilities changed: " + capabilities);
            C21747i c21747i = C21747i.this;
            c21747i.m69577g(AbstractC21748j.m69583c(c21747i.f64169f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            AbstractC2995m.m14047e().mo14050a(AbstractC21748j.f64172a, "Network connection lost");
            C21747i c21747i = C21747i.this;
            c21747i.m69577g(AbstractC21748j.m69583c(c21747i.f64169f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21747i(Context context, InterfaceC22905c taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = m69575d().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f64169f = (ConnectivityManager) systemService;
        this.f64170g = new a();
    }

    @Override // p615t4.AbstractC21745g
    /* renamed from: h */
    public void mo13885h() {
        try {
            AbstractC2995m.m14047e().mo14050a(AbstractC21748j.f64172a, "Registering network callback");
            AbstractC22658l.m72195a(this.f64169f, this.f64170g);
        } catch (IllegalArgumentException e11) {
            AbstractC2995m.m14047e().mo14053d(AbstractC21748j.f64172a, "Received exception while registering network callback", e11);
        } catch (SecurityException e12) {
            AbstractC2995m.m14047e().mo14053d(AbstractC21748j.f64172a, "Received exception while registering network callback", e12);
        }
    }

    @Override // p615t4.AbstractC21745g
    /* renamed from: i */
    public void mo13886i() {
        try {
            AbstractC2995m.m14047e().mo14050a(AbstractC21748j.f64172a, "Unregistering network callback");
            AbstractC22656j.m72193c(this.f64169f, this.f64170g);
        } catch (IllegalArgumentException e11) {
            AbstractC2995m.m14047e().mo14053d(AbstractC21748j.f64172a, "Received exception while unregistering network callback", e11);
        } catch (SecurityException e12) {
            AbstractC2995m.m14047e().mo14053d(AbstractC21748j.f64172a, "Received exception while unregistering network callback", e12);
        }
    }

    @Override // p615t4.AbstractC21745g
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C20652b mo69565e() {
        return AbstractC21748j.m69583c(this.f64169f);
    }
}
