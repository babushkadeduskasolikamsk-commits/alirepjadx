package ag0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import androidx.core.content.ContextCompat;
import hh0.AbstractC15131a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p212f9.C14456a;

/* renamed from: ag0.h */
/* loaded from: classes6.dex */
public abstract class AbstractC0224h {

    /* renamed from: a */
    public static ConnectivityManager f552a;

    /* renamed from: b */
    public static final Set f553b = Collections.synchronizedSet(new HashSet());

    /* renamed from: c */
    public static final AtomicReference f554c = new AtomicReference(null);

    /* renamed from: d */
    public static final AtomicBoolean f555d = new AtomicBoolean(false);

    /* renamed from: e */
    public static final a f556e = new a();

    /* renamed from: ag0.h$a */
    public static final class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            AbstractC0224h.m721a().set(network);
            AbstractC15131a.m52853b("ConnectivityHelper", "Network available " + network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
            AbstractC15131a.m52853b("ConnectivityHelper", "Receive onLinkPropertiesChanged");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            super.onLost(network);
            AbstractC15131a.m52853b("ConnectivityHelper", "Network lost " + network);
            AbstractC0224h.m721a().set(null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
            super.onUnavailable();
            AbstractC0224h.m721a().set(null);
            AbstractC15131a.m52853b("ConnectivityHelper", "Network unavailable");
        }
    }

    /* renamed from: a */
    public static final AtomicReference m721a() {
        return f554c;
    }

    /* renamed from: b */
    public static final void m722b(Context context, String str) {
        SubscriptionManager subscriptionManagerM50893a;
        int defaultDataSubscriptionId;
        SubscriptionInfo activeSubscriptionInfo;
        try {
            Set set = f553b;
            synchronized (set) {
                try {
                    if (set.contains(str)) {
                        return;
                    }
                    set.add(str);
                    AtomicBoolean atomicBoolean = f555d;
                    if (atomicBoolean.get()) {
                        return;
                    }
                    f552a = (ConnectivityManager) context.getSystemService("connectivity");
                    NetworkRequest.Builder builder = new NetworkRequest.Builder();
                    builder.addCapability(12);
                    builder.addTransportType(0);
                    if (Build.VERSION.SDK_INT >= 30 && ContextCompat.m6897a(context, "android.permission.READ_PHONE_STATE") == 0 && (subscriptionManagerM50893a = C14456a.m50893a(context.getSystemService("telephony_subscription_service"))) != null && (defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId()) != -1 && (activeSubscriptionInfo = subscriptionManagerM50893a.getActiveSubscriptionInfo(defaultDataSubscriptionId)) != null) {
                        AbstractC0223g.m720a();
                        builder.setNetworkSpecifier(AbstractC0222f.m719a().setSubscriptionId(activeSubscriptionInfo.getSubscriptionId()).build());
                    }
                    NetworkRequest networkRequestBuild = builder.build();
                    ConnectivityManager connectivityManager = f552a;
                    if (connectivityManager != null) {
                        connectivityManager.requestNetwork(networkRequestBuild, f556e);
                        atomicBoolean.set(true);
                        AbstractC15131a.m52853b("ConnectivityHelper", "Network listener registered");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            AbstractC15131a.m52860i("ConnectivityHelper", th3, "Failed to register network listener.", new Object[0]);
        }
    }

    /* renamed from: c */
    public static final void m723c(String str) {
        ConnectivityManager connectivityManager;
        Set set = f553b;
        synchronized (set) {
            try {
                set.remove(str);
                if (set.isEmpty() && (connectivityManager = f552a) != null) {
                    connectivityManager.unregisterNetworkCallback(f556e);
                    f555d.set(false);
                    f554c.set(null);
                    AbstractC15131a.m52853b("ConnectivityHelper", "Network listener has been removed");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
