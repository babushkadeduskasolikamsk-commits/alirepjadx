package coil.network;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import coil.network.InterfaceC3786c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.network.e */
/* loaded from: classes3.dex */
public final class C3788e implements InterfaceC3786c {

    /* renamed from: a */
    public final ConnectivityManager f12920a;

    /* renamed from: b */
    public final InterfaceC3786c.a f12921b;

    /* renamed from: c */
    public final a f12922c;

    /* renamed from: coil.network.e$a */
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            C3788e.this.m16343d(network, true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            C3788e.this.m16343d(network, false);
        }
    }

    public C3788e(ConnectivityManager connectivityManager, InterfaceC3786c.a aVar) {
        this.f12920a = connectivityManager;
        this.f12921b = aVar;
        a aVar2 = new a();
        this.f12922c = aVar2;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), aVar2);
    }

    @Override // coil.network.InterfaceC3786c
    /* renamed from: a */
    public boolean mo16338a() {
        for (Network network : this.f12920a.getAllNetworks()) {
            if (m16342c(network)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m16342c(Network network) {
        NetworkCapabilities networkCapabilities = this.f12920a.getNetworkCapabilities(network);
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }

    /* renamed from: d */
    public final void m16343d(Network network, boolean z11) {
        Network[] allNetworks = this.f12920a.getAllNetworks();
        int length = allNetworks.length;
        boolean z12 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Network network2 = allNetworks[i11];
            if (Intrinsics.areEqual(network2, network) ? z11 : m16342c(network2)) {
                z12 = true;
                break;
            }
            i11++;
        }
        this.f12921b.mo16339a(z12);
    }

    @Override // coil.network.InterfaceC3786c
    public void shutdown() {
        this.f12920a.unregisterNetworkCallback(this.f12922c);
    }
}
