package p015ab;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.aliexpress.aer.user.data.models.ReloginConfig;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.AbstractC8186e;
import com.aliexpress.service.utils.AbstractC8192k;
import com.google.firebase.analytics.FirebaseAnalytics;
import gb.AbstractC14807a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p015ab.C0170f;
import p153db.AbstractC14003b;
import p264hb.C15091a;
import p328jb.C17480a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p546r7.AbstractC20679a;
import vn.C22556a;
import vn.C22564i;
import vn.InterfaceC22558c;

/* renamed from: ab.f */
/* loaded from: classes.dex */
public final class C0170f {

    /* renamed from: g */
    public static final a f416g = new a(null);

    /* renamed from: h */
    public static volatile C0170f f417h;

    /* renamed from: a */
    public final Context f418a;

    /* renamed from: b */
    public LoginInfo f419b;

    /* renamed from: c */
    public AuthInfo f420c;

    /* renamed from: d */
    public final C17480a f421d;

    /* renamed from: e */
    public final C15091a f422e;

    /* renamed from: f */
    public boolean f423f;

    /* renamed from: ab.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final void m584d(Context context) {
            try {
                C0170f.f416g.m586b();
                C22564i.f67105d.m71944b(context);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        /* renamed from: e */
        public static final void m585e(Context context) throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-8);
            m584d(context);
        }

        /* renamed from: b */
        public final C0170f m586b() {
            if (C0170f.f417h == null) {
                synchronized (C0170f.class) {
                    try {
                        if (C0170f.f417h == null) {
                            Context contextM30717b = AbstractC8160a.m30717b();
                            Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
                            C0170f.f417h = new C0170f(contextM30717b, null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            C0170f c0170f = C0170f.f417h;
            if (c0170f != null) {
                return c0170f;
            }
            throw new IllegalStateException("SkyAuthCenter is not initialized");
        }

        /* renamed from: c */
        public final void m587c(final Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            if (AbstractC8192k.m30876c(appContext)) {
                m584d(appContext);
                return;
            }
            Thread thread = new Thread(new Runnable() { // from class: ab.e
                @Override // java.lang.Runnable
                public final void run() throws SecurityException, IllegalArgumentException {
                    C0170f.a.m585e(appContext);
                }
            });
            thread.setName("thread_sac");
            thread.setPriority(10);
            thread.start();
        }

        public a() {
        }
    }

    /* renamed from: ab.f$b */
    /* loaded from: classes4.dex */
    public static final class b implements AbstractC20524f.a {
        public b() {
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Void mo552a(AbstractC20524f.b bVar) {
            C22564i.f67105d.m71944b(C0170f.this.m566f()).m71939n();
            AbstractC8186e.m30854a();
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC14807a.f43793a, 106)));
            return null;
        }
    }

    public /* synthetic */ C0170f(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* renamed from: g */
    public static final C0170f m557g() {
        return f416g.m586b();
    }

    /* renamed from: k */
    public static final void m558k(Context context) {
        f416g.m587c(context);
    }

    /* renamed from: r */
    public static final Unit m559r(C0170f c0170f, SafeAuthLoginInfo safeAuthLoginInfo, AbstractC20524f.b bVar) {
        c0170f.m576s(safeAuthLoginInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: z */
    public static final Unit m560z(C0170f c0170f, UserInfo userInfo, AbstractC20524f.b bVar) {
        c0170f.m561A(userInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: A */
    public final void m561A(UserInfo userInfo) {
        synchronized (this) {
            InterfaceC22558c interfaceC22558cM71912a = null;
            try {
                try {
                    interfaceC22558cM71912a = C22556a.m71912a(this.f418a, "account");
                    interfaceC22558cM71912a.mo71918a("loginId", userInfo.getLoginId());
                    interfaceC22558cM71912a.mo71918a("firstName", userInfo.getFirstName());
                    interfaceC22558cM71912a.mo71918a("lastName", userInfo.getLastName());
                    interfaceC22558cM71912a.mo71918a("email", userInfo.getEmail());
                    interfaceC22558cM71912a.mo71918a("memberSeq", String.valueOf(userInfo.getMemberSeq()));
                    interfaceC22558cM71912a.mo71918a("isAdmin", String.valueOf(userInfo.isAdmin()));
                    interfaceC22558cM71912a.mo71918a("companyId", String.valueOf(userInfo.getCompanyId()));
                    interfaceC22558cM71912a.mo71918a("adminSeq", userInfo.getAdminSeq());
                    interfaceC22558cM71912a.mo71918a("gender", userInfo.getGender());
                    interfaceC22558cM71912a.mo71918a("portraitUrl", userInfo.getPortraitUrl());
                    interfaceC22558cM71912a.mo71918a("guestAccount", String.valueOf(userInfo.getGuestAccount()));
                    interfaceC22558cM71912a.mo71918a("phoneCountryCode", userInfo.getPhoneCountryCode());
                    interfaceC22558cM71912a.mo71918a("phoneNumber", userInfo.getPhoneNumber());
                    interfaceC22558cM71912a.mo71918a("isJv", String.valueOf(userInfo.isJv()));
                } catch (Exception e11) {
                    Log.e("SkyAuthCenter", "saveUserProfileInfoToDb", e11);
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

    /* renamed from: B */
    public final void m562B(boolean z11) {
        this.f423f = z11;
    }

    /* renamed from: C */
    public final boolean m563C(String str) {
        return Intrinsics.areEqual("instagram", str) || Intrinsics.areEqual("tiktok", str);
    }

    /* renamed from: D */
    public final void m564D(String str) {
        GdmNetConfig.m16970X(AbstractC8160a.m30717b(), AbstractC8160a.m30718c(), AbstractC8160a.m30716a(), str);
    }

    /* renamed from: e */
    public String m565e() {
        String str;
        LoginInfo loginInfo = this.f419b;
        return (loginInfo == null || (str = loginInfo.accessToken) == null) ? "" : str;
    }

    /* renamed from: f */
    public final Context m566f() {
        return this.f418a;
    }

    /* renamed from: h */
    public LoginInfo m567h() throws SkyNeedLoginException {
        LoginInfo loginInfo = this.f419b;
        if (loginInfo == null) {
            throw new SkyNeedLoginException("Not logged in, please sign in first.");
        }
        String str = loginInfo.accountId;
        if (str == null) {
            str = "";
        }
        loginInfo.accountId = str;
        return loginInfo;
    }

    /* renamed from: i */
    public ReloginConfig m568i() {
        return (ReloginConfig) C22564i.f67105d.m71944b(this.f418a).m71936h().get();
    }

    /* renamed from: j */
    public final void m569j() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl((LoginInfo) C22564i.f67105d.m71944b(this.f418a).m71935g().get());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            Log.e("SkyAuthCenter", "initAccount", thM74320exceptionOrNullimpl);
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        LoginInfo loginInfo = (LoginInfo) objM74317constructorimpl;
        if (loginInfo != null) {
            String str = loginInfo.accessToken;
            if (str == null && loginInfo.refreshToken == null) {
                return;
            }
            this.f419b = loginInfo;
            this.f420c = new AuthInfo(str, loginInfo.accessTokenTimeout, loginInfo.refreshToken, loginInfo.authorizedTimeLocal, null, null, 48, null);
            String str2 = loginInfo.accessToken;
            if (str2 != null) {
                AbstractC8160a.m30721f(str2);
            }
            String str3 = loginInfo.accountId;
            if (str3 != null) {
                AbstractC8160a.m30719d(str3);
            }
            m564D(loginInfo.aliId);
        }
    }

    /* renamed from: l */
    public boolean m570l() {
        return this.f419b != null;
    }

    /* renamed from: m */
    public final boolean m571m(AuthInfo authInfo) {
        String str;
        String str2 = authInfo.accessToken;
        return str2 != null && (StringsKt.isBlank(str2) ^ true) && (str = authInfo.refreshToken) != null && (StringsKt.isBlank(str) ^ true) && authInfo.accessTokenTimeout > 0;
    }

    /* renamed from: n */
    public final void m572n() {
        synchronized (this) {
            LoginInfo loginInfo = this.f419b;
            if (loginInfo != null) {
                this.f421d.m57124b(loginInfo);
                m573o();
                EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC14807a.f43793a, 102)));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* renamed from: o */
    public final void m573o() {
        this.f420c = null;
        this.f419b = null;
        AbstractC8160a.m30721f(null);
        AbstractC8160a.m30719d(null);
        m564D(null);
        AbstractC20523e.m65574b().m65568c(new b());
    }

    /* renamed from: p */
    public void m574p(Integer num, String str, String detailMessage) {
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        synchronized (this) {
            try {
                LoginInfo loginInfo = this.f419b;
                if (loginInfo != null) {
                    FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(AbstractC8160a.m30717b());
                    Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                    if (loginInfo.guestAccount) {
                        this.f421d.m57123a(num, str, detailMessage, firebaseAnalytics);
                    } else {
                        this.f421d.m57125c(num, str, detailMessage, firebaseAnalytics);
                    }
                    m573o();
                    EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC14807a.f43793a, 103)));
                    C0171g.m589c().m590a().mo548b(AbstractC14003b.m49573a(0, num));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public void m575q(final SafeAuthLoginInfo safeAuthLoginInfo) {
        Intrinsics.checkNotNullParameter(safeAuthLoginInfo, "safeAuthLoginInfo");
        synchronized (this) {
            safeAuthLoginInfo.setAuthorizedTimeLocal(System.currentTimeMillis());
            this.f420c = new AuthInfo(safeAuthLoginInfo.getAccessToken(), safeAuthLoginInfo.getAccessTokenTimeout(), safeAuthLoginInfo.getRefreshToken(), safeAuthLoginInfo.getAuthorizedTimeLocal(), safeAuthLoginInfo.getAliId(), safeAuthLoginInfo.getAccountId());
            AbstractC8160a.m30721f(safeAuthLoginInfo.getAccessToken());
            AbstractC8160a.m30719d(safeAuthLoginInfo.getAccountId());
            m564D(safeAuthLoginInfo.getAliId());
            AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: ab.d
                @Override // p532qu.AbstractC20524f.a
                /* renamed from: a */
                public final Object mo552a(AbstractC20524f.b bVar) {
                    return C0170f.m559r(this.f413a, safeAuthLoginInfo, bVar);
                }
            });
        }
    }

    /* renamed from: s */
    public final void m576s(SafeAuthLoginInfo safeAuthLoginInfo) {
        synchronized (this) {
            InterfaceC22558c interfaceC22558cM71912a = null;
            try {
                try {
                    interfaceC22558cM71912a = C22556a.m71912a(this.f418a, "account");
                    interfaceC22558cM71912a.mo71918a("accessToken", this.f422e.m52685d(safeAuthLoginInfo.getAccessToken()));
                    interfaceC22558cM71912a.mo71918a("accessTokenTimeOut", String.valueOf(safeAuthLoginInfo.getAccessTokenTimeout()));
                    interfaceC22558cM71912a.mo71918a("refreshToken", this.f422e.m52685d(safeAuthLoginInfo.getRefreshToken()));
                    interfaceC22558cM71912a.mo71918a("refreshTokenTimeout", String.valueOf(safeAuthLoginInfo.getRefreshTokenTimeout()));
                    interfaceC22558cM71912a.mo71918a("authorizedTimeLocal", String.valueOf(safeAuthLoginInfo.getAuthorizedTimeLocal()));
                    interfaceC22558cM71912a.mo71918a("aliId", safeAuthLoginInfo.getAliId());
                    interfaceC22558cM71912a.mo71918a("accountId", safeAuthLoginInfo.getAccountId());
                } catch (Exception e11) {
                    Log.e("SkyAuthCenter", "saveAuthLoginInfoToDb", e11);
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

    /* renamed from: t */
    public boolean m577t(AuthInfo refreshTokenInfo) {
        boolean z11;
        Intrinsics.checkNotNullParameter(refreshTokenInfo, "refreshTokenInfo");
        synchronized (this) {
            try {
                refreshTokenInfo.authorizedTimeLocal = System.currentTimeMillis();
                if (m578u(refreshTokenInfo)) {
                    AbstractC8160a.m30721f(refreshTokenInfo.accessToken);
                    this.f420c = new AuthInfo(refreshTokenInfo.accessToken, refreshTokenInfo.accessTokenTimeout, refreshTokenInfo.refreshToken, refreshTokenInfo.authorizedTimeLocal, null, null, 48, null);
                    LoginInfo loginInfo = this.f419b;
                    if (loginInfo != null) {
                        loginInfo.accessToken = refreshTokenInfo.accessToken;
                        loginInfo.accessTokenTimeout = refreshTokenInfo.accessTokenTimeout;
                        loginInfo.refreshToken = refreshTokenInfo.refreshToken;
                        loginInfo.authorizedTimeLocal = refreshTokenInfo.authorizedTimeLocal;
                        loginInfo.aliId = refreshTokenInfo.aliId;
                        AbstractC8160a.m30719d(refreshTokenInfo.accountId);
                    }
                    m564D(refreshTokenInfo.aliId);
                    z11 = true;
                } else {
                    z11 = false;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0171g.m589c().m590a().mo547a(z11);
        return z11;
    }

    /* renamed from: u */
    public final boolean m578u(AuthInfo authInfo) {
        try {
            if (!m571m(authInfo)) {
                return false;
            }
            InterfaceC22558c interfaceC22558cM71912a = null;
            try {
                interfaceC22558cM71912a = C22556a.m71912a(this.f418a, "account");
                interfaceC22558cM71912a.mo71918a("accessToken", this.f422e.m52685d(authInfo.accessToken));
                interfaceC22558cM71912a.mo71918a("accessTokenTimeOut", String.valueOf(authInfo.accessTokenTimeout));
                interfaceC22558cM71912a.mo71918a("refreshToken", this.f422e.m52685d(authInfo.refreshToken));
                interfaceC22558cM71912a.mo71918a("authorizedTimeLocal", String.valueOf(authInfo.authorizedTimeLocal));
                interfaceC22558cM71912a.mo71918a("aliId", authInfo.aliId);
                interfaceC22558cM71912a.close();
                return true;
            } catch (Throwable th2) {
                if (interfaceC22558cM71912a != null) {
                    interfaceC22558cM71912a.close();
                }
                throw th2;
            }
        } catch (Exception e11) {
            Log.e("SkyAuthCenter", "saveRefreshTokenInfoToDb", e11);
            return false;
        }
    }

    /* renamed from: v */
    public void m579v(ReloginConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C22564i.f67105d.m71944b(this.f418a).m71940o(config);
    }

    /* renamed from: w */
    public void m580w(String str, SnsLoginInfo snsLoginInfo) {
        Intrinsics.checkNotNullParameter(snsLoginInfo, "snsLoginInfo");
        synchronized (this) {
            try {
                SnsLoginInfo.AuthInfo authInfo = snsLoginInfo.authInfo;
                this.f420c = new AuthInfo(authInfo.accessToken, authInfo.accessTokenTimeOut, authInfo.refreshToken, System.currentTimeMillis(), null, String.valueOf(snsLoginInfo.userInfo.memberSeq), 16, null);
                LoginInfo loginInfo = new LoginInfo(null, 0L, null, 0L, null, null, null, null, 0L, null, 0L, null, null, null, null, null, false, null, null, false, 1048575, null);
                SnsLoginInfo.AuthInfo authInfo2 = snsLoginInfo.authInfo;
                loginInfo.accessToken = authInfo2.accessToken;
                loginInfo.accessTokenTimeout = authInfo2.accessTokenTimeOut;
                loginInfo.refreshToken = authInfo2.refreshToken;
                loginInfo.authorizedTimeLocal = authInfo2.authorizedTimeLocal;
                SnsLoginInfo.UserInfo userInfo = snsLoginInfo.userInfo;
                loginInfo.aliId = userInfo.aliId;
                loginInfo.loginId = userInfo.loginId;
                loginInfo.firstName = userInfo.firstName;
                loginInfo.lastName = userInfo.lastName;
                loginInfo.email = userInfo.email;
                long j11 = userInfo.memberSeq;
                loginInfo.memberSeq = j11;
                loginInfo.isAdmin = userInfo.isAdmin;
                loginInfo.companyId = userInfo.companyId;
                loginInfo.adminSeq = userInfo.adminSeq;
                loginInfo.portraitUrl = userInfo.portraitUrl;
                loginInfo.gender = userInfo.gender;
                loginInfo.guestAccount = userInfo.guestAccount;
                loginInfo.accountId = String.valueOf(j11);
                loginInfo.isJv = snsLoginInfo.userInfo.isJv;
                this.f419b = loginInfo;
                AuthInfo authInfo3 = this.f420c;
                AbstractC8160a.m30721f(authInfo3 != null ? authInfo3.accessToken : null);
                AuthInfo authInfo4 = this.f420c;
                AbstractC8160a.m30719d(authInfo4 != null ? authInfo4.accountId : null);
                LoginInfo loginInfo2 = this.f419b;
                m564D(loginInfo2 != null ? loginInfo2.aliId : null);
                m581x(snsLoginInfo);
                if (!m563C(str)) {
                    SnsLoginInfo.UserInfo userInfo2 = snsLoginInfo.userInfo;
                    m579v(new ReloginConfig(userInfo2.firstName, userInfo2.email, userInfo2.portraitUrl, null, 3, str, 8, null));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: x */
    public final void m581x(SnsLoginInfo snsLoginInfo) {
        InterfaceC22558c interfaceC22558cM71912a = null;
        try {
            try {
                interfaceC22558cM71912a = C22556a.m71912a(this.f418a, "account");
                SnsLoginInfo.AuthInfo authInfo = snsLoginInfo.authInfo;
                if (authInfo != null) {
                    interfaceC22558cM71912a.mo71918a("accessToken", this.f422e.m52685d(authInfo.accessToken));
                    interfaceC22558cM71912a.mo71918a("accessTokenTimeOut", String.valueOf(authInfo.accessTokenTimeOut));
                    interfaceC22558cM71912a.mo71918a("authorizedTimeLocal", String.valueOf(authInfo.authorizedTimeLocal));
                    interfaceC22558cM71912a.mo71918a("refreshToken", this.f422e.m52685d(authInfo.refreshToken));
                }
                SnsLoginInfo.UserInfo userInfo = snsLoginInfo.userInfo;
                if (userInfo != null) {
                    interfaceC22558cM71912a.mo71918a("aliId", userInfo.aliId);
                    interfaceC22558cM71912a.mo71918a("loginId", userInfo.loginId);
                    interfaceC22558cM71912a.mo71918a("firstName", userInfo.firstName);
                    interfaceC22558cM71912a.mo71918a("lastName", userInfo.lastName);
                    interfaceC22558cM71912a.mo71918a("email", userInfo.email);
                    interfaceC22558cM71912a.mo71918a("memberSeq", String.valueOf(userInfo.memberSeq));
                    interfaceC22558cM71912a.mo71918a("isAdmin", userInfo.isAdmin.toString());
                    interfaceC22558cM71912a.mo71918a("companyId", String.valueOf(userInfo.companyId));
                    interfaceC22558cM71912a.mo71918a("adminSeq", userInfo.adminSeq);
                    interfaceC22558cM71912a.mo71918a("portraitUrl", userInfo.portraitUrl);
                    interfaceC22558cM71912a.mo71918a("gender", userInfo.gender);
                    interfaceC22558cM71912a.mo71918a("guestAccount", String.valueOf(userInfo.guestAccount));
                    interfaceC22558cM71912a.mo71918a("accountId", String.valueOf(userInfo.memberSeq));
                }
                if (interfaceC22558cM71912a != null) {
                    interfaceC22558cM71912a.close();
                }
            } catch (Exception e11) {
                Log.e("SkyAuthCenter", "saveSnsLoginInfoToDb", e11);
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

    /* renamed from: y */
    public void m582y(final UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        synchronized (this) {
            try {
                LoginInfo loginInfo = new LoginInfo(null, 0L, null, 0L, null, null, null, null, 0L, null, 0L, null, null, null, null, null, false, null, null, false, 1048575, null);
                AuthInfo authInfo = this.f420c;
                if (authInfo != null) {
                    loginInfo.accessToken = authInfo.accessToken;
                    loginInfo.accessTokenTimeout = authInfo.accessTokenTimeout;
                    loginInfo.refreshToken = authInfo.refreshToken;
                    loginInfo.authorizedTimeLocal = authInfo.authorizedTimeLocal;
                    loginInfo.aliId = authInfo.aliId;
                    String str = authInfo.accountId;
                    loginInfo.accountId = str;
                    AbstractC8160a.m30719d(str);
                }
                loginInfo.loginId = userInfo.getLoginId();
                loginInfo.firstName = userInfo.getFirstName();
                loginInfo.lastName = userInfo.getLastName();
                loginInfo.email = userInfo.getEmail();
                loginInfo.memberSeq = userInfo.getMemberSeq();
                loginInfo.isAdmin = userInfo.isAdmin();
                loginInfo.companyId = userInfo.getCompanyId();
                loginInfo.adminSeq = userInfo.getAdminSeq();
                loginInfo.gender = userInfo.getGender();
                loginInfo.portraitUrl = userInfo.getPortraitUrl();
                loginInfo.guestAccount = userInfo.getGuestAccount();
                loginInfo.phoneCountryCode = userInfo.getPhoneCountryCode();
                loginInfo.phoneNumber = userInfo.getPhoneNumber();
                loginInfo.isJv = userInfo.isJv();
                this.f419b = loginInfo;
                AbstractC8160a.m30721f(loginInfo.accessToken);
                LoginInfo loginInfo2 = this.f419b;
                m564D(loginInfo2 != null ? loginInfo2.aliId : null);
                AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: ab.c
                    @Override // p532qu.AbstractC20524f.a
                    /* renamed from: a */
                    public final Object mo552a(AbstractC20524f.b bVar) {
                        return C0170f.m560z(this.f411a, userInfo, bVar);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C0170f(Context context) {
        this.f418a = context;
        this.f421d = new C17480a(AbstractC20679a.m66169c(context));
        C15091a c15091a = new C15091a(context, AbstractC20679a.m66169c(context));
        this.f422e = c15091a;
        m569j();
        c15091a.m52684c(3, this.f419b);
    }
}
