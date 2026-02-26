package vn;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.user.data.models.ReloginConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p015ab.C0170f;
import p361kb.AbstractC17718a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import vn.C22564i;

/* renamed from: vn.i */
/* loaded from: classes.dex */
public final class C22564i {

    /* renamed from: d */
    public static final a f67105d = new a(null);

    /* renamed from: e */
    public static volatile C22564i f67106e;

    /* renamed from: a */
    public final Context f67107a;

    /* renamed from: b */
    public final Lazy f67108b;

    /* renamed from: c */
    public final Lazy f67109c;

    /* renamed from: vn.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final void m71943d(Context context) throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-8);
            C22564i.f67105d.m71944b(context);
            C0170f.f416g.m586b();
        }

        /* renamed from: b */
        public final C22564i m71944b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C22564i.f67106e == null) {
                synchronized (C22564i.class) {
                    try {
                        if (C22564i.f67106e == null) {
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            C22564i.f67106e = new C22564i(applicationContext, null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            C22564i c22564i = C22564i.f67106e;
            if (c22564i != null) {
                return c22564i;
            }
            throw new IllegalStateException("UserCacheManager is not initialized");
        }

        /* renamed from: c */
        public final void m71945c(final Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Thread thread = new Thread(new Runnable() { // from class: vn.h
                @Override // java.lang.Runnable
                public final void run() throws SecurityException, IllegalArgumentException {
                    C22564i.a.m71943d(appContext);
                }
            });
            thread.setName("thread_ucm");
            thread.setPriority(10);
            thread.start();
        }

        public a() {
        }
    }

    public /* synthetic */ C22564i(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* renamed from: i */
    public static final void m71930i(Context context) {
        f67105d.m71945c(context);
    }

    /* renamed from: l */
    public static final AtomicReference m71931l(C22564i c22564i) {
        return new AtomicReference(c22564i.m71937j());
    }

    /* renamed from: m */
    public static final AtomicReference m71932m(C22564i c22564i) {
        return new AtomicReference(c22564i.m71938k());
    }

    /* renamed from: p */
    public static final Unit m71933p(C22564i c22564i, ReloginConfig reloginConfig, AbstractC20524f.b bVar) {
        c22564i.m71941q(reloginConfig);
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public final LoginInfo m71934f(List list) {
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Long longOrNull4;
        LoginInfo loginInfo = null;
        try {
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C22557b c22557b = (C22557b) it.next();
                map.put(c22557b.m71916e(), c22557b.m71917i());
            }
            LoginInfo loginInfo2 = new LoginInfo(null, 0L, null, 0L, null, null, null, null, 0L, null, 0L, null, null, null, null, null, false, null, null, false, 1048575, null);
            try {
                loginInfo2.accessToken = AbstractC17718a.m57688b(this.f67107a, (String) map.get("accessToken"));
                String str = (String) map.get("accessTokenTimeOut");
                loginInfo2.accessTokenTimeout = (str == null || (longOrNull4 = StringsKt.toLongOrNull(str)) == null) ? 0L : longOrNull4.longValue();
                loginInfo2.refreshToken = AbstractC17718a.m57688b(this.f67107a, (String) map.get("refreshToken"));
                String str2 = (String) map.get("authorizedTimeLocal");
                loginInfo2.authorizedTimeLocal = (str2 == null || (longOrNull3 = StringsKt.toLongOrNull(str2)) == null) ? 0L : longOrNull3.longValue();
                loginInfo2.loginId = (String) map.get("loginId");
                loginInfo2.firstName = (String) map.get("firstName");
                loginInfo2.lastName = (String) map.get("lastName");
                loginInfo2.email = (String) map.get("email");
                String str3 = (String) map.get("memberSeq");
                loginInfo2.memberSeq = (str3 == null || (longOrNull2 = StringsKt.toLongOrNull(str3)) == null) ? 0L : longOrNull2.longValue();
                loginInfo2.isAdmin = (String) map.get("isAdmin");
                String str4 = (String) map.get("companyId");
                loginInfo2.companyId = (str4 == null || (longOrNull = StringsKt.toLongOrNull(str4)) == null) ? 0L : longOrNull.longValue();
                loginInfo2.adminSeq = (String) map.get("adminSeq");
                loginInfo2.gender = (String) map.get("gender");
                loginInfo2.portraitUrl = (String) map.get("portraitUrl");
                loginInfo2.aliId = (String) map.get("aliId");
                String str5 = (String) map.get("accountId");
                loginInfo2.accountId = str5;
                if (TextUtils.isEmpty(str5)) {
                    long j11 = loginInfo2.memberSeq;
                    if (j11 != 0) {
                        loginInfo2.accountId = String.valueOf(j11);
                    }
                }
                String str6 = (String) map.get("guestAccount");
                loginInfo2.guestAccount = str6 != null ? Boolean.parseBoolean(str6) : false;
                loginInfo2.phoneCountryCode = (String) map.get("phoneCountryCode");
                loginInfo2.phoneNumber = (String) map.get("phoneNumber");
                loginInfo2.isJv = Boolean.parseBoolean((String) map.get("isJv"));
                return loginInfo2;
            } catch (Exception e11) {
                e = e11;
                loginInfo = loginInfo2;
                Log.e("UserCacheManager", "buildLoginInfo", e);
                return loginInfo;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: g */
    public final AtomicReference m71935g() {
        return (AtomicReference) this.f67108b.getValue();
    }

    /* renamed from: h */
    public final AtomicReference m71936h() {
        return (AtomicReference) this.f67109c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.alibaba.sky.auth.user.pojo.LoginInfo m71937j() throws java.lang.Throwable {
        /*
            r6 = this;
            r0 = 0
            android.content.Context r1 = r6.f67107a     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1e
            java.lang.String r2 = "account"
            vn.c r1 = vn.C22556a.m71912a(r1, r2)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1e
            java.util.ArrayList r2 = r1.mo71919b()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            com.alibaba.sky.auth.user.pojo.LoginInfo r0 = r6.m71934f(r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            r1.close()
            return r0
        L15:
            r0 = move-exception
            goto L2d
        L17:
            r2 = move-exception
            goto L20
        L19:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L2d
        L1e:
            r2 = move-exception
            r1 = r0
        L20:
            java.lang.String r3 = "UserCacheManager"
            java.lang.String r4 = "loadLoginInfoToMemFromDb"
            android.util.Log.e(r3, r4, r2)     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L2c
            r1.close()
        L2c:
            return r0
        L2d:
            if (r1 == 0) goto L32
            r1.close()
        L32:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.C22564i.m71937j():com.alibaba.sky.auth.user.pojo.LoginInfo");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.aliexpress.aer.user.data.models.ReloginConfig m71938k() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.C22564i.m71938k():com.aliexpress.aer.user.data.models.ReloginConfig");
    }

    /* renamed from: n */
    public final void m71939n() {
        synchronized (this) {
            InterfaceC22558c interfaceC22558cM71912a = null;
            try {
                try {
                    interfaceC22558cM71912a = C22556a.m71912a(this.f67107a, "account");
                    interfaceC22558cM71912a.remove("accessToken");
                    interfaceC22558cM71912a.remove("accessTokenTimeOut");
                    interfaceC22558cM71912a.remove("refreshToken");
                    interfaceC22558cM71912a.remove("refreshTokenTimeout");
                    interfaceC22558cM71912a.remove("authorizedTimeLocal");
                    interfaceC22558cM71912a.remove("accountId");
                    interfaceC22558cM71912a.remove("loginId");
                    interfaceC22558cM71912a.remove("firstName");
                    interfaceC22558cM71912a.remove("lastName");
                    interfaceC22558cM71912a.remove("email");
                    interfaceC22558cM71912a.remove("memberSeq");
                    interfaceC22558cM71912a.remove("isAdmin");
                    interfaceC22558cM71912a.remove("companyId");
                    interfaceC22558cM71912a.remove("adminSeq");
                    interfaceC22558cM71912a.remove("gender");
                    interfaceC22558cM71912a.remove("portraitUrl");
                    interfaceC22558cM71912a.remove("aliId");
                    interfaceC22558cM71912a.remove("guestAccount");
                    interfaceC22558cM71912a.remove("phoneCountryCode");
                    interfaceC22558cM71912a.remove("phoneNumber");
                } catch (Exception e11) {
                    Log.e("UserCacheManager", "removeUserLoginInfoFromDb", e11);
                    if (interfaceC22558cM71912a != null) {
                    }
                }
                interfaceC22558cM71912a.close();
            } catch (Throwable th2) {
                if (interfaceC22558cM71912a != null) {
                    interfaceC22558cM71912a.close();
                }
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public final void m71940o(final ReloginConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m71936h().set(config);
        AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: vn.e
            @Override // p532qu.AbstractC20524f.a
            /* renamed from: a */
            public final Object mo552a(AbstractC20524f.b bVar) {
                return C22564i.m71933p(this.f67100a, config, bVar);
            }
        });
    }

    /* renamed from: q */
    public final void m71941q(ReloginConfig reloginConfig) {
        InterfaceC22558c interfaceC22558cM71912a = null;
        try {
            try {
                interfaceC22558cM71912a = C22556a.m71912a(this.f67107a, "relogin");
                interfaceC22558cM71912a.mo71918a("relogin_loginType", String.valueOf(reloginConfig.getLoginType()));
                interfaceC22558cM71912a.mo71918a("relogin_firstName", reloginConfig.getFirstName());
                interfaceC22558cM71912a.mo71918a("relogin_accountName", reloginConfig.getAccountName());
                interfaceC22558cM71912a.mo71918a("relogin_portraitUrl", reloginConfig.getPortraitUrl());
                interfaceC22558cM71912a.mo71918a("relogin_countryNum", reloginConfig.getCountryNum());
                interfaceC22558cM71912a.mo71918a("relogin_snsType", reloginConfig.getSnsType());
                interfaceC22558cM71912a.close();
            } catch (Exception e11) {
                Log.e("UserCacheManager", "saveReloginConfigToDB", e11);
                if (interfaceC22558cM71912a != null) {
                    interfaceC22558cM71912a.close();
                }
            }
        } catch (Throwable th2) {
            if (interfaceC22558cM71912a != null) {
                interfaceC22558cM71912a.close();
            }
            throw th2;
        }
    }

    public C22564i(Context context) {
        this.f67107a = context;
        this.f67108b = LazyKt.lazy(new Function0() { // from class: vn.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22564i.m71931l(this.f67102a);
            }
        });
        this.f67109c = LazyKt.lazy(new Function0() { // from class: vn.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22564i.m71932m(this.f67103a);
            }
        });
    }
}
