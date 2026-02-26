package coil.network;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.core.content.ContextCompat;
import coil.network.InterfaceC3786c;
import coil.util.AbstractC3820d;
import coil.util.AbstractC3823g;
import coil.util.InterfaceC3834r;

/* renamed from: coil.network.d */
/* loaded from: classes3.dex */
public abstract class AbstractC3787d {
    /* renamed from: a */
    public static final InterfaceC3786c m16340a(Context context, InterfaceC3786c.a aVar, InterfaceC3834r interfaceC3834r) {
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.m6908l(context, ConnectivityManager.class);
        if (connectivityManager == null || !AbstractC3820d.m16518e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (interfaceC3834r != null && interfaceC3834r.m16569b() <= 5) {
                interfaceC3834r.m16568a("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return new C3785b();
        }
        try {
            return new C3788e(connectivityManager, aVar);
        } catch (Exception e11) {
            if (interfaceC3834r != null) {
                AbstractC3823g.m16522a(interfaceC3834r, "NetworkObserver", new RuntimeException("Failed to register network observer.", e11));
            }
            return new C3785b();
        }
    }
}
