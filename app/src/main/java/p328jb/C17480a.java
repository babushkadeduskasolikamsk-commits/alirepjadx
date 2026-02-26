package p328jb;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.util.SkyRateUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.p125uc.webview.export.extension.UCCore;
import java.util.HashMap;
import lb.InterfaceC18907b;
import p015ab.C0171g;

/* renamed from: jb.a */
/* loaded from: classes.dex */
public class C17480a {

    /* renamed from: a */
    public String f50534a;

    public C17480a(String str) {
        if (str != null) {
            this.f50534a = str;
        } else {
            this.f50534a = "";
        }
    }

    /* renamed from: a */
    public void m57123a(Integer num, String str, String str2, FirebaseAnalytics firebaseAnalytics) {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("utDeviceId", this.f50534a);
            if (num != null) {
                map.put("serverErrorCode", num.toString());
            }
            if (str != null) {
                map.put("eagleEyeTraceId", str);
            }
            map.put("detailMessage", str2);
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("GuestAccount_Logout_WhenTokenIsInvalid_And_RefreshTokenFailed", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public void m57124b(LoginInfo loginInfo) {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("utDeviceId", this.f50534a);
            if (loginInfo != null) {
                map.put("email", loginInfo.email);
                map.put("loginId", loginInfo.loginId);
            }
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("Logout_UserLogoutTheAccount", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m57125c(Integer num, String str, String str2, FirebaseAnalytics firebaseAnalytics) {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("utDeviceId", this.f50534a);
            if (num != null) {
                map.put("serverErrorCode", num.toString());
            }
            map.put("eagleEyeTraceId", str);
            map.put("detailMessage", str2);
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("Logout_WhenTokenIsInvalid_And_RefreshTokenFailed", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public void m57126d() {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("utDeviceId", this.f50534a);
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("RefreshToken", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public void m57127e(String str) {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("utDeviceId", this.f50534a);
            if (str != null) {
                map.put(UCCore.EVENT_EXCEPTION, str);
            }
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("RefreshTokenFailed", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public void m57128f() {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("utDeviceId", this.f50534a);
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("RefreshTokenSuccess", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public void m57129g() {
        try {
            if (SkyRateUtil.m18836a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", "" + System.currentTimeMillis());
                map.put("utDeviceId", this.f50534a);
                InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
                if (interfaceC18907bM591b != null) {
                    interfaceC18907bM591b.mo60778a("TryToRefreshTokenStrategies_CurrentTimeLessThanTokenAuthorizedTime", map);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    public void m57130h() {
        try {
            if (SkyRateUtil.m18836a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", "" + System.currentTimeMillis());
                map.put("utDeviceId", this.f50534a);
                InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
                if (interfaceC18907bM591b != null) {
                    interfaceC18907bM591b.mo60778a("TryToRefreshTokenStrategies_CurrentTimeMoreThanTokenAuthorizedTime_And_LessThanTokenInvalidExpiredTime", map);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: i */
    public void m57131i() {
        try {
            if (SkyRateUtil.m18836a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", "" + System.currentTimeMillis());
                map.put("utDeviceId", this.f50534a);
                InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
                if (interfaceC18907bM591b != null) {
                    interfaceC18907bM591b.mo60778a("TryToRefreshTokenStrategies_CurrentTimeMoreThanTokenInvalidExpiredTime", map);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: j */
    public void m57132j(long j11) {
        try {
            HashMap map = new HashMap();
            map.put("time", "" + System.currentTimeMillis());
            map.put("remainTime", "" + j11);
            map.put("utDeviceId", this.f50534a);
            InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
            if (interfaceC18907bM591b != null) {
                interfaceC18907bM591b.mo60778a("TryToRefreshTokenStrategies_TokenWillExpiredSoon", map);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public void m57133k() {
        try {
            if (SkyRateUtil.m18836a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", "" + System.currentTimeMillis());
                map.put("utDeviceId", this.f50534a);
                InterfaceC18907b interfaceC18907bM591b = C0171g.m589c().m591b();
                if (interfaceC18907bM591b != null) {
                    interfaceC18907bM591b.mo60778a("TryToRefreshTokenStrategies_TryToRefreshToken", map);
                }
            }
        } catch (Exception unused) {
        }
    }
}
