package p697w4;

import android.net.ConnectivityManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w4.l */
/* loaded from: classes.dex */
public abstract class AbstractC22658l {
    /* renamed from: a */
    public static final void m72195a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        Intrinsics.checkNotNullParameter(networkCallback, "networkCallback");
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
