package p264hb;

import android.content.Context;
import android.os.Build;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.service.utils.AbstractC8187f;
import com.aliexpress.service.utils.AbstractC8190i;
import p184eb.C14210b;
import p214fb.InterfaceC14462a;
import p328jb.C17480a;
import p451o7.AbstractC19583a;
import p546r7.AbstractC20679a;

/* renamed from: hb.a */
/* loaded from: classes.dex */
public class C15091a {

    /* renamed from: d */
    public static String f44650d;

    /* renamed from: a */
    public final String f44651a = "4khm4sddhre!34%#";

    /* renamed from: b */
    public final Context f44652b;

    /* renamed from: c */
    public final C17480a f44653c;

    /* renamed from: hb.a$a */
    /* loaded from: classes4.dex */
    public class a implements InterfaceC14462a {
        public a() {
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
            C15091a.this.f44653c.m57127e(str);
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
            C15091a.this.f44653c.m57128f();
        }
    }

    /* renamed from: hb.a$b */
    /* loaded from: classes4.dex */
    public class b implements InterfaceC14462a {
        public b() {
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
            C15091a.this.f44653c.m57127e(str);
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
            C15091a.this.f44653c.m57128f();
        }
    }

    /* renamed from: hb.a$c */
    /* loaded from: classes4.dex */
    public class c implements InterfaceC14462a {
        public c() {
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
            C15091a.this.f44653c.m57127e(str);
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
            C15091a.this.f44653c.m57128f();
        }
    }

    public C15091a(Context context, String str) {
        this.f44652b = context;
        this.f44653c = new C17480a(str);
    }

    /* renamed from: b */
    public String m52683b() {
        String str = f44650d;
        if (str != null) {
            return str;
        }
        Context context = this.f44652b;
        if (context == null) {
            return "4khm4sddhre!34%#";
        }
        if (Build.VERSION.SDK_INT >= 23) {
            f44650d = AbstractC20679a.m66169c(context);
        } else {
            f44650d = AbstractC20679a.m66167a(context);
        }
        if (f44650d.equals("null")) {
            f44650d = "4khm4sddhre!34%#";
        }
        if (f44650d.length() > 16) {
            f44650d = f44650d.substring(0, 16);
        } else if (f44650d.length() < 16) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f44650d);
            sb2.append(String.format("%1$0" + (16 - f44650d.length()) + "d", 0));
            f44650d = sb2.toString();
        }
        return f44650d;
    }

    /* renamed from: c */
    public void m52684c(int i11, LoginInfo loginInfo) {
        AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken begin", new Object[0]);
        try {
            if (loginInfo == null) {
                AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken user not logged in, No need to refresh Token", new Object[0]);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = loginInfo.authorizedTimeLocal;
            long j12 = loginInfo.accessTokenTimeout;
            long j13 = (1000 * j12) + j11;
            AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken currentTime: " + jCurrentTimeMillis + ", date: " + AbstractC8187f.m30858a(jCurrentTimeMillis), new Object[0]);
            AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken authorizedTimeLocal: " + j11 + ", date: " + AbstractC8187f.m30858a(j11), new Object[0]);
            AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken accessToken valid time: Seconds: " + j12 + ", Hours: " + (j12 / 3600) + ", Days: " + (j12 / 86400), new Object[0]);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("tryToRefreshToken expireTime: ");
            sb2.append(j13);
            sb2.append(", date: ");
            sb2.append(AbstractC8187f.m30858a(j13));
            AbstractC8190i.m30867e("TokenManger", sb2.toString(), new Object[0]);
            this.f44653c.m57133k();
            String str = loginInfo.refreshToken;
            String strValueOf = String.valueOf(loginInfo.memberSeq);
            if (jCurrentTimeMillis <= j11) {
                AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken User modified the system time,currentTime less than authorizedTime,forced to refresh Token", new Object[0]);
                this.f44653c.m57129g();
                this.f44653c.m57126d();
                C14210b.m50267b().m50268c(str, strValueOf, i11, new a());
                return;
            }
            if (jCurrentTimeMillis >= j13) {
                AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken User modified the system time or Token is invalid,currentTime more than expireTime,forced to refresh Token", new Object[0]);
                this.f44653c.m57131i();
                this.f44653c.m57126d();
                C14210b.m50267b().m50268c(str, strValueOf, i11, new b());
                return;
            }
            this.f44653c.m57130h();
            if (jCurrentTimeMillis <= j13 - 7200000) {
                AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken Token is still valid,No need to refresh Token", new Object[0]);
                return;
            }
            AbstractC8190i.m30867e("TokenManger", "tryToRefreshToken accessToken will expire soon, so we need to refresh token now", new Object[0]);
            this.f44653c.m57132j(j13 - jCurrentTimeMillis);
            this.f44653c.m57126d();
            C14210b.m50267b().m50268c(str, strValueOf, i11, new c());
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public String m52685d(String str) {
        return "$token1$" + AbstractC19583a.m62601c(str, m52683b());
    }
}
