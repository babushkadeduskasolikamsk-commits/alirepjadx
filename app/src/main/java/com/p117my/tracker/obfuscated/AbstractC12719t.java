package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.p117my.tracker.MyTrackerConfig;
import java.io.OutputStream;

/* renamed from: com.my.tracker.obfuscated.t */
/* loaded from: classes5.dex */
public abstract class AbstractC12719t<T> {

    /* renamed from: com.my.tracker.obfuscated.t$a */
    public interface a {
        /* renamed from: a */
        String mo46252a();

        /* renamed from: a */
        void mo46259a(OutputStream outputStream);
    }

    /* renamed from: com.my.tracker.obfuscated.t$b */
    public static final class b<T> {

        /* renamed from: a */
        boolean f38355a;

        /* renamed from: b */
        T f38356b;

        /* renamed from: c */
        String f38357c;

        private b() {
        }

        /* renamed from: c */
        public static <T> b<T> m46422c() {
            return new b<>();
        }

        /* renamed from: a */
        public T m46423a() {
            return this.f38356b;
        }

        /* renamed from: b */
        public boolean m46424b() {
            return this.f38355a;
        }
    }

    /* renamed from: a */
    public static AbstractC12719t<String> m46419a(MyTrackerConfig.OkHttpClientProvider okHttpClientProvider) {
        if (okHttpClientProvider != null) {
            try {
                return new C12666g0(okHttpClientProvider);
            } catch (Throwable th2) {
                C12728v0.m46440a("HttpRequest error: error while creating OkHttpPostRequest", th2);
            }
        }
        return new C12711r();
    }

    /* renamed from: a */
    public abstract b<T> mo46050a(String str);

    /* renamed from: a */
    public static AbstractC12719t<String> m46420a(a aVar, MyTrackerConfig.OkHttpClientProvider okHttpClientProvider, boolean z11) {
        if (okHttpClientProvider != null) {
            try {
                return new C12671h0(aVar, okHttpClientProvider, z11);
            } catch (Throwable th2) {
                C12728v0.m46440a("HttpRequest error: error while creating OkHttpPostRequest", th2);
            }
        }
        return new C12715s(aVar, z11);
    }

    /* renamed from: a */
    public static boolean m46421a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }
}
