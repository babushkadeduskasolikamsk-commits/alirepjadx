package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* renamed from: com.my.tracker.obfuscated.q */
/* loaded from: classes.dex */
public final class C12707q {

    /* renamed from: f */
    static int f38301f = 3;

    /* renamed from: g */
    static volatile C12707q f38302g;

    /* renamed from: a */
    final C12691m f38303a;

    /* renamed from: b */
    final C12655e f38304b;

    /* renamed from: c */
    final Context f38305c;

    /* renamed from: d */
    InstallReferrerClient f38306d;

    /* renamed from: e */
    int f38307e;

    /* renamed from: com.my.tracker.obfuscated.q$a */
    public final class a implements InstallReferrerStateListener {
        public a() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            C12728v0.m46439a("ReferrerHandler: install referrer service is disconnected. Connection attempts: " + C12707q.this.f38307e);
            C12707q.this.m46379a(this);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i11) {
            C12728v0.m46439a("ReferrerHandler: install referrer setup is finished");
            if (i11 == -1) {
                C12707q.this.m46379a(this);
            } else {
                C12707q.this.m46378a(i11);
            }
        }
    }

    public C12707q(C12691m c12691m, C12655e c12655e, Context context) {
        this.f38303a = c12691m;
        this.f38304b = c12655e;
        this.f38305c = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m46375c() {
        try {
            C12728v0.m46439a("ReferrerHandler: initialize InstallReferrerClient");
            this.f38306d = InstallReferrerClient.newBuilder(this.f38305c).build();
            m46379a(new a());
        } catch (Throwable th2) {
            C12728v0.m46444b("ReferrerHandler: error occurred while initialization InstallReferrerClient", th2);
        }
    }

    /* renamed from: a */
    public void m46377a() {
        if (C12688l0.m46097a(this.f38305c).m46129m()) {
            return;
        }
        C12650d.m45996c(new Runnable() { // from class: com.my.tracker.obfuscated.v2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38382a.m46375c();
            }
        });
    }

    /* renamed from: b */
    public void m46382b() {
        C12688l0 c12688l0M46097a = C12688l0.m46097a(this.f38305c);
        if (c12688l0M46097a.m46132p()) {
            return;
        }
        String strM46125k = c12688l0M46097a.m46125k();
        if (TextUtils.isEmpty(strM46125k)) {
            return;
        }
        m46381a(strM46125k, (Runnable) null);
    }

    /* renamed from: a */
    public void m46378a(int i11) {
        if (this.f38306d == null) {
            C12728v0.m46443b("ReferrerHandler: install referrer client is null");
            return;
        }
        try {
            if (i11 == 0) {
                C12728v0.m46439a("ReferrerHandler: retrieving install referrer");
                final ReferrerDetails installReferrer = this.f38306d.getInstallReferrer();
                C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.x2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38417a.m46373b(installReferrer);
                    }
                });
            } else {
                C12728v0.m46439a("ReferrerHandler: InstallReferrerResponse code: " + i11);
            }
        } catch (Throwable th2) {
            C12728v0.m46444b("ReferrerHandler: error occurred while retrieving install referrer", th2);
        }
        try {
            this.f38306d.endConnection();
        } catch (Throwable unused) {
        }
        this.f38306d = null;
    }

    /* renamed from: a */
    public void m46379a(InstallReferrerStateListener installReferrerStateListener) {
        InstallReferrerClient installReferrerClient = this.f38306d;
        if (installReferrerClient == null) {
            C12728v0.m46439a("ReferrerHandler: InstallReferrerClient is null");
            return;
        }
        int i11 = this.f38307e;
        if (i11 >= f38301f) {
            try {
                installReferrerClient.endConnection();
            } catch (Throwable unused) {
            }
            this.f38306d = null;
            return;
        }
        this.f38307e = i11 + 1;
        try {
            C12728v0.m46439a("ReferrerHandler: connect to referrer client");
            this.f38306d.startConnection(installReferrerStateListener);
        } catch (Throwable th2) {
            C12728v0.m46444b("ReferrerHandler: error occurred while connection InstallReferrerClient", th2);
            m46379a(installReferrerStateListener);
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m46373b(ReferrerDetails referrerDetails) {
        C12688l0 c12688l0M46097a = C12688l0.m46097a(this.f38305c);
        if (c12688l0M46097a.m46129m()) {
            C12728v0.m46439a("ReferrerHandler: api referrer has been tracked");
            return;
        }
        String installReferrer = referrerDetails.getInstallReferrer();
        C12728v0.m46439a("ReferrerHandler: retrieving install referrer is completed. Referrer: " + installReferrer);
        this.f38303a.m46210a(installReferrer, AbstractC12670h.m46052b(this.f38305c), referrerDetails.getInstallBeginTimestampSeconds(), referrerDetails.getReferrerClickTimestampSeconds());
        this.f38304b.m46002a(installReferrer);
        c12688l0M46097a.m46133q();
    }

    /* renamed from: a */
    public static void m46369a(C12691m c12691m, C12655e c12655e, Context context) {
        if (f38302g != null) {
            return;
        }
        synchronized (C12707q.class) {
            try {
                if (f38302g == null) {
                    final C12707q c12707q = new C12707q(c12691m, c12655e, context);
                    C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.w2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C12707q.m46370a(this.f38408a);
                        }
                    });
                    f38302g = c12707q;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m46370a(C12707q c12707q) {
        c12707q.m46382b();
        c12707q.m46377a();
    }

    /* renamed from: a */
    public static void m46372a(String str, Context context, Runnable runnable) {
        C12707q c12707q = f38302g;
        if (c12707q != null) {
            c12707q.m46381a(str, runnable);
            return;
        }
        C12688l0 c12688l0M46097a = C12688l0.m46097a(context);
        if (!c12688l0M46097a.m46132p()) {
            c12688l0M46097a.m46128l(str);
        }
        runnable.run();
    }

    /* renamed from: a */
    public void m46381a(String str, Runnable runnable) {
        C12688l0 c12688l0M46097a = C12688l0.m46097a(this.f38305c);
        if (c12688l0M46097a.m46132p()) {
            C12728v0.m46439a("ReferrerHandler: referrer has been tracked");
            return;
        }
        this.f38303a.m46211a(str, AbstractC12670h.m46052b(this.f38305c), runnable);
        this.f38304b.m46002a(str);
        c12688l0M46097a.m46136t();
    }
}
