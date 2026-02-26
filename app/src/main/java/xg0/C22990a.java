package xg0;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.util.LruCache;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p587s0.EnumC21238a;

/* renamed from: xg0.a */
/* loaded from: classes6.dex */
public final class C22990a {

    /* renamed from: c */
    public static final C22990a f68261c = new C22990a(EnumC21238a.NONE);

    /* renamed from: d */
    public static final C22990a f68262d = new C22990a(EnumC21238a.CELLULAR);

    /* renamed from: e */
    public static final C22990a f68263e = new C22990a(EnumC21238a.ROAMING);

    /* renamed from: f */
    public static final C22990a f68264f = new C22990a(EnumC21238a.CONNECTING);

    /* renamed from: g */
    public static final LruCache f68265g = new LruCache(256);

    /* renamed from: a */
    public final EnumC21238a f68266a;

    /* renamed from: b */
    public final String f68267b;

    /* renamed from: xg0.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f68268a;

        static {
            int[] iArr = new int[EnumC21238a.values().length];
            f68268a = iArr;
            try {
                iArr[EnumC21238a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68268a[EnumC21238a.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68268a[EnumC21238a.CELLULAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68268a[EnumC21238a.ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68268a[EnumC21238a.CONNECTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C22990a(EnumC21238a enumC21238a) {
        this.f68266a = enumC21238a;
        this.f68267b = null;
    }

    /* renamed from: a */
    public static C22990a m72844a() {
        return f68261c;
    }

    /* renamed from: b */
    public static C22990a m72845b(Context context, EnumC21238a enumC21238a) {
        C22990a c22990a;
        WifiInfo connectionInfo;
        String str = "Unknown Wi-Fi network";
        int[] iArr = a.f68268a;
        int i11 = iArr[enumC21238a.ordinal()];
        if (i11 == 1) {
            return f68261c;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return f68262d;
            }
            if (i11 == 4) {
                return f68263e;
            }
            if (i11 == 5) {
                return f68264f;
            }
            AbstractC21222f.m68250c("NetworkStateDescriptor", "failed to get connection type", new IllegalArgumentException("unknown connection type"));
            return f68261c;
        }
        int i12 = iArr[EnumC21238a.WIFI.ordinal()];
        if (i12 == 1) {
            str = "No network";
        } else if (i12 != 2) {
            if (i12 == 3) {
                str = "Cellular network";
            } else if (i12 == 4) {
                str = "In roaming";
            } else if (i12 != 5) {
                AbstractC21222f.m68250c("NetworkStateDescriptor", "failed to get connection name", new IllegalArgumentException("unknown connection type"));
                str = "No network";
            } else {
                str = "Connecting";
            }
        } else if (AbstractC21229m.m68283m(context, "android.permission.ACCESS_WIFI_STATE")) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    String ssid = connectionInfo.getSSID();
                    if (!TextUtils.isEmpty(ssid)) {
                        str = ssid;
                    }
                }
            } catch (Throwable unused) {
                str = "Unknown Wi-Fi network";
            }
        } else {
            str = "Unknown Wi-Fi network";
        }
        LruCache lruCache = f68265g;
        synchronized (lruCache) {
            try {
                c22990a = (C22990a) lruCache.get(str);
                if (c22990a == null) {
                    c22990a = new C22990a(EnumC21238a.WIFI, str);
                    lruCache.put(str, c22990a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c22990a;
    }

    public final String toString() {
        return "NetworkStateDescriptor{state=" + this.f68266a + ", name='" + this.f68267b + "'}";
    }

    public C22990a(EnumC21238a enumC21238a, String str) {
        this.f68266a = enumC21238a;
        this.f68267b = str;
    }
}
