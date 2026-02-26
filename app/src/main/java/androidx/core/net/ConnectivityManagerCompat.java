package androidx.core.net;

import android.net.ConnectivityManager;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class ConnectivityManagerCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface RestrictBackgroundStatus {
    }

    /* renamed from: androidx.core.net.ConnectivityManagerCompat$a */
    public static class C1581a {
        /* renamed from: a */
        public static boolean m7054a(ConnectivityManager connectivityManager) {
            return connectivityManager.isActiveNetworkMetered();
        }
    }

    /* renamed from: a */
    public static boolean m7053a(ConnectivityManager connectivityManager) {
        return C1581a.m7054a(connectivityManager);
    }
}
