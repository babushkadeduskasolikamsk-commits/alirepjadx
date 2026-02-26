package p697w4;

import android.net.ConnectivityManager;
import android.net.Network;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w4.k */
/* loaded from: classes.dex */
public abstract class AbstractC22657k {
    /* renamed from: a */
    public static final Network m72194a(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
