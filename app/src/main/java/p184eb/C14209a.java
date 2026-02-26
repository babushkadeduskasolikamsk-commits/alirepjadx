package p184eb;

import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.alibaba.sky.auth.user.pojo.dataobjects.TokenFailedInfo;
import com.alibaba.sky.util.AbstractC4483a;
import com.aliexpress.service.utils.AbstractC8190i;
import kotlin.Pair;
import p015ab.C0171g;
import p153db.AbstractC14003b;
import p214fb.InterfaceC14462a;
import p295ib.C15349a;

/* renamed from: eb.a */
/* loaded from: classes4.dex */
public class C14209a {

    /* renamed from: f */
    public static volatile C14209a f41990f;

    /* renamed from: a */
    public final C15349a f41991a = new C15349a();

    /* renamed from: b */
    public final byte[] f41992b = new byte[0];

    /* renamed from: c */
    public boolean f41993c = false;

    /* renamed from: d */
    public boolean f41994d = false;

    /* renamed from: e */
    public TokenFailedInfo f41995e;

    /* renamed from: eb.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f41996a;

        /* renamed from: b */
        public final /* synthetic */ String f41997b;

        /* renamed from: c */
        public final /* synthetic */ int f41998c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC14462a f41999d;

        /* renamed from: eb.a$a$a, reason: collision with other inner class name */
        public class C23708a implements InterfaceC14462a {
            public C23708a() {
            }

            @Override // p214fb.InterfaceC14462a
            /* renamed from: a */
            public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
                AbstractC8190i.m30867e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken onRefreshTokenFailed errCode: " + i11 + " errMsg: " + str, new Object[0]);
                synchronized (C14209a.this.f41992b) {
                    try {
                        C0171g.m589c().m590a().mo550d(false, AbstractC14003b.m49573a(i11, num), str);
                        C14209a.this.f41993c = false;
                        C14209a.this.f41994d = false;
                        C14209a.this.f41995e = new TokenFailedInfo(i11, str, num, str2, str3);
                        InterfaceC14462a interfaceC14462a = a.this.f41999d;
                        if (interfaceC14462a != null) {
                            interfaceC14462a.mo20202a(i11, str, num, str2, str3);
                        }
                        C14209a.this.f41992b.notifyAll();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // p214fb.InterfaceC14462a
            /* renamed from: b */
            public void mo20203b(AuthInfo authInfo) {
                AbstractC8190i.m30867e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken onRefreshTokenSuccess", new Object[0]);
                synchronized (C14209a.this.f41992b) {
                    try {
                        C0171g.m589c().m590a().mo549c(true, "SUCCESS");
                        C14209a.this.f41993c = false;
                        C14209a.this.f41994d = true;
                        InterfaceC14462a interfaceC14462a = a.this.f41999d;
                        if (interfaceC14462a != null) {
                            interfaceC14462a.mo20203b(authInfo);
                        }
                        C14209a.this.f41992b.notifyAll();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public a(String str, String str2, int i11, InterfaceC14462a interfaceC14462a) {
            this.f41996a = str;
            this.f41997b = str2;
            this.f41998c = i11;
            this.f41999d = interfaceC14462a;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC8190i.m30867e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken really start", new Object[0]);
            C14209a.this.m50264i(this.f41996a, this.f41997b, this.f41998c, new C23708a());
        }
    }

    /* renamed from: f */
    public static C14209a m50261f() {
        if (f41990f == null) {
            synchronized (C14209a.class) {
                try {
                    if (f41990f == null) {
                        f41990f = new C14209a();
                    }
                } finally {
                }
            }
        }
        return f41990f;
    }

    /* renamed from: g */
    public static boolean m50262g(AuthInfo authInfo) {
        return authInfo != null && AbstractC4483a.m18838b(authInfo.accessToken) && AbstractC4483a.m18838b(authInfo.refreshToken) && authInfo.accessTokenTimeout > 0;
    }

    /* renamed from: h */
    public final Pair m50263h(String str, String str2, int i11, InterfaceC14462a interfaceC14462a) {
        Pair pair;
        AbstractC8190i.m30867e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken", new Object[0]);
        synchronized (this.f41992b) {
            try {
                if (!this.f41993c) {
                    this.f41993c = true;
                    new Thread(new a(str, str2, i11, interfaceC14462a)).start();
                }
                while (this.f41993c) {
                    try {
                        AbstractC8190i.m30867e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken wait for another thread refresh token finished", new Object[0]);
                        this.f41992b.wait();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                AbstractC8190i.m30867e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken wait finished, refreshSuccess: " + this.f41994d, new Object[0]);
                pair = new Pair(Boolean.valueOf(this.f41994d), this.f41995e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pair;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb A[LOOP:0: B:7:0x001f->B:37:0x00fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ff A[EDGE_INSN: B:78:0x00ff->B:38:0x00ff BREAK  A[LOOP:0: B:7:0x001f->B:37:0x00fb], SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m50264i(java.lang.String r17, java.lang.String r18, int r19, p214fb.InterfaceC14462a r20) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p184eb.C14209a.m50264i(java.lang.String, java.lang.String, int, fb.a):boolean");
    }

    /* renamed from: j */
    public Pair m50265j(String str, String str2, int i11, InterfaceC14462a interfaceC14462a) {
        return m50263h(str, str2, i11, interfaceC14462a);
    }
}
