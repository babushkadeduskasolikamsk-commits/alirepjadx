package p615t4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.AbstractC2995m;
import kotlin.jvm.internal.Intrinsics;
import p543r4.C20652b;
import p697w4.AbstractC22656j;
import p697w4.AbstractC22657k;
import p732x4.InterfaceC22905c;

/* renamed from: t4.j */
/* loaded from: classes.dex */
public abstract class AbstractC21748j {

    /* renamed from: a */
    public static final String f64172a;

    static {
        String strM14049i = AbstractC2995m.m14049i("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"NetworkStateTracker\")");
        f64172a = strM14049i;
    }

    /* renamed from: a */
    public static final AbstractC21745g m69581a(Context context, InterfaceC22905c taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        return Build.VERSION.SDK_INT >= 24 ? new C21747i(context, taskExecutor) : new C21749k(context, taskExecutor);
    }

    /* renamed from: c */
    public static final C20652b m69583c(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z11 = false;
        boolean z12 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM69584d = m69584d(connectivityManager);
        boolean zM7053a = ConnectivityManagerCompat.m7053a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z11 = true;
        }
        return new C20652b(z12, zM69584d, zM7053a, z11);
    }

    /* renamed from: d */
    public static final boolean m69584d(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilitiesM72191a = AbstractC22656j.m72191a(connectivityManager, AbstractC22657k.m72194a(connectivityManager));
            if (networkCapabilitiesM72191a != null) {
                return AbstractC22656j.m72192b(networkCapabilitiesM72191a, 16);
            }
            return false;
        } catch (SecurityException e11) {
            AbstractC2995m.m14047e().mo14053d(f64172a, "Unable to validate active network", e11);
            return false;
        }
    }
}
