package com.p117my.tracker.obfuscated;

import android.content.Context;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerClient;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerStateListener;
import com.huawei.hms.ads.installreferrer.api.ReferrerDetails;

/* renamed from: com.my.tracker.obfuscated.v */
/* loaded from: classes.dex */
public final class C12727v {

    /* renamed from: f */
    static int f38372f = 3;

    /* renamed from: g */
    static volatile C12727v f38373g;

    /* renamed from: a */
    final C12691m f38374a;

    /* renamed from: b */
    final C12655e f38375b;

    /* renamed from: c */
    final Context f38376c;

    /* renamed from: d */
    InstallReferrerClient f38377d;

    /* renamed from: e */
    int f38378e;

    /* renamed from: com.my.tracker.obfuscated.v$a */
    /* loaded from: classes5.dex */
    public final class a implements InstallReferrerStateListener {
        public a() {
        }

        public void onInstallReferrerServiceDisconnected() {
            C12728v0.m46439a("HuaweiReferrerHandler: install referrer service is disconnected. Connection attempts: " + C12727v.this.f38378e);
            C12727v.this.m46437a(this);
        }

        public void onInstallReferrerSetupFinished(int i11) {
            if (i11 == -1) {
                C12727v.this.m46437a(this);
            } else {
                C12728v0.m46439a("HuaweiReferrerHandler: install referrer setup is finished");
                C12727v.this.m46436a(i11);
            }
        }
    }

    public C12727v(C12691m c12691m, C12655e c12655e, Context context) {
        this.f38374a = c12691m;
        this.f38375b = c12655e;
        this.f38376c = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m46435a() {
        if (C12688l0.m46097a(this.f38376c).m46130n()) {
            return;
        }
        try {
            C12728v0.m46439a("HuaweiReferrerHandler: initialize InstallReferrerClient");
            this.f38377d = InstallReferrerClient.newBuilder(this.f38376c).build();
            m46437a(new a());
        } catch (Throwable th2) {
            C12728v0.m46444b("HuaweiReferrerHandler: error occurred while initialization InstallReferrerClient", th2);
        }
    }

    /* renamed from: a */
    public void m46436a(int i11) {
        if (this.f38377d == null) {
            C12728v0.m46443b("HuaweiReferrerHandler: install referrer client is null");
            return;
        }
        try {
            if (i11 == 0) {
                C12728v0.m46439a("HuaweiReferrerHandler: retrieving install referrer");
                m46438a(this.f38377d.getInstallReferrer());
            } else {
                C12728v0.m46439a("HuaweiReferrerHandler: InstallReferrerResponse code: " + i11);
            }
        } catch (Throwable th2) {
            C12728v0.m46444b("HuaweiReferrerHandler: error occurred while retrieving install referrer", th2);
        }
        try {
            this.f38377d.endConnection();
        } catch (Throwable unused) {
        }
        this.f38377d = null;
    }

    /* renamed from: a */
    public void m46437a(InstallReferrerStateListener installReferrerStateListener) {
        if (this.f38377d == null) {
            C12728v0.m46439a("HuaweiReferrerHandler: InstallReferrerClient is null");
            return;
        }
        int i11 = this.f38378e;
        if (i11 >= f38372f) {
            C12728v0.m46439a("HuaweiReferrerHandler: max count of reconnection attempts is reached");
            try {
                this.f38377d.endConnection();
            } catch (Throwable unused) {
            }
            this.f38377d = null;
            return;
        }
        this.f38378e = i11 + 1;
        try {
            C12728v0.m46439a("HuaweiReferrerHandler: connect to referrer client");
            this.f38377d.startConnection(installReferrerStateListener);
        } catch (Throwable th2) {
            C12728v0.m46444b("HuaweiReferrerHandler: error occurred while connection InstallReferrerClient", th2);
            m46437a(installReferrerStateListener);
        }
    }

    /* renamed from: a */
    public void m46438a(ReferrerDetails referrerDetails) {
        C12688l0 c12688l0M46097a = C12688l0.m46097a(this.f38376c);
        if (c12688l0M46097a.m46130n()) {
            C12728v0.m46439a("HuaweiReferrerHandler: api referrer has been tracked");
            return;
        }
        String installReferrer = referrerDetails.getInstallReferrer();
        C12728v0.m46439a("HuaweiReferrerHandler: retrieving install referrer is completed. Referrer: " + installReferrer);
        this.f38374a.m46221b(installReferrer, AbstractC12670h.m46052b(this.f38376c), referrerDetails.getInstallBeginTimestampSeconds(), referrerDetails.getReferrerClickTimestampSeconds());
        this.f38375b.m46002a(installReferrer);
        c12688l0M46097a.m46134r();
    }

    /* renamed from: a */
    public static void m46434a(C12691m c12691m, C12655e c12655e, Context context) {
        if (f38373g != null) {
            return;
        }
        synchronized (C12727v.class) {
            try {
                if (f38373g == null) {
                    final C12727v c12727v = new C12727v(c12691m, c12655e, context);
                    C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.f3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f37994a.m46435a();
                        }
                    });
                    f38373g = c12727v;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
