package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.p117my.tracker.MyTrackerConfig;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import java.net.InetAddress;
import java.net.URL;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.x */
/* loaded from: classes5.dex */
public final class C12735x {

    /* renamed from: b */
    final String f38410b;

    /* renamed from: c */
    final MyTrackerConfig.OkHttpClientProvider f38411c;

    /* renamed from: a */
    final AtomicReference<byte[]> f38409a = new AtomicReference<>();

    /* renamed from: d */
    boolean f38412d = false;

    public C12735x(C12732w0 c12732w0) {
        this.f38410b = m46490a(c12732w0.m46481l());
        this.f38411c = c12732w0.m46480k();
    }

    /* renamed from: b */
    public void m46495b(Context context) {
    }

    /* renamed from: a */
    public static String m46490a(String str) {
        try {
            URL url = new URL(str);
            return url.getProtocol() + "://ip4." + url.getAuthority();
        } catch (Throwable th2) {
            C12728v0.m46440a("Ipv4DataProvider: error occurred while creating IPv4 url", th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46491a() {
        C12728v0.m46439a("Ipv4DataProvider: get IPv4 address");
        byte[] bArr = C12665g.f37995a;
        try {
            AbstractC12719t.b<String> bVarMo46050a = AbstractC12719t.m46419a(this.f38411c).mo46050a(this.f38410b);
            if (!bVarMo46050a.m46424b()) {
                C12728v0.m46439a("Ipv4DataProvider: unsuccessful response from server");
                synchronized (this.f38409a) {
                    this.f38409a.set(bArr);
                    this.f38409a.notify();
                }
                return;
            }
            String strM46423a = bVarMo46050a.m46423a();
            if (TextUtils.isEmpty(strM46423a)) {
                C12728v0.m46439a("Ipv4DataProvider: empty response from server");
                synchronized (this.f38409a) {
                    this.f38409a.set(bArr);
                    this.f38409a.notify();
                }
                return;
            }
            String strOptString = new JSONObject(strM46423a).optString("ip");
            if (TextUtils.isEmpty(strOptString)) {
                C12728v0.m46439a("Ipv4DataProvider: IP is empty");
                synchronized (this.f38409a) {
                    this.f38409a.set(bArr);
                    this.f38409a.notify();
                }
                return;
            }
            C12728v0.m46439a("Ipv4DataProvider: IPv4 address is received " + strOptString);
            byte[] address = InetAddress.getByName(strOptString).getAddress();
            synchronized (this.f38409a) {
                this.f38409a.set(address);
                this.f38409a.notify();
            }
        } catch (Throwable th2) {
            try {
                C12728v0.m46444b("Ipv4DataProvider: failed to get IPv4 address", th2);
                synchronized (this.f38409a) {
                    this.f38409a.set(bArr);
                    this.f38409a.notify();
                }
            } catch (Throwable th3) {
                synchronized (this.f38409a) {
                    this.f38409a.set(bArr);
                    this.f38409a.notify();
                    throw th3;
                }
            }
        }
    }

    /* renamed from: a */
    public void m46493a(Context context) {
        if (this.f38412d) {
            return;
        }
        this.f38412d = true;
        if (TextUtils.isEmpty(this.f38410b)) {
            C12728v0.m46439a("Ipv4DataProvider: no IPv4 url");
            this.f38409a.set(C12665g.f37995a);
        } else {
            C12650d.m45995b(new Runnable() { // from class: com.my.tracker.obfuscated.h3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38014a.m46491a();
                }
            });
            this.f38412d = true;
        }
    }

    /* renamed from: a */
    public void m46494a(C12696n0 c12696n0, Context context) {
        String str;
        byte[] bArr = this.f38409a.get();
        if (bArr == null) {
            try {
                C12728v0.m46439a("Ipv4DataProvider: waiting for collecting data");
                synchronized (this.f38409a) {
                    this.f38409a.wait(1000L);
                }
                C12728v0.m46439a("Ipv4DataProvider: timeout for collecting IPv4 has exceeded");
                bArr = this.f38409a.get();
            } catch (Throwable unused) {
                C12728v0.m46439a("Ipv4DataProvider: attempt to block thread retrieving IPv4 finished unsuccessfully");
            }
        }
        if (bArr == null) {
            str = "Ipv4DataProvider: data hasn't been collected yet";
        } else {
            if (bArr != C12665g.f37995a) {
                c12696n0.m46280b(bArr);
                return;
            }
            str = "Ipv4DataProvider: error occurred while collecting data";
        }
        C12728v0.m46439a(str);
    }
}
