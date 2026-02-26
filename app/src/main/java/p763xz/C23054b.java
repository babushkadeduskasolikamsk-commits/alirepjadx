package p763xz;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* renamed from: xz.b */
/* loaded from: classes5.dex */
public class C23054b {

    /* renamed from: c */
    public static final Lock f68431c = new ReentrantLock();

    /* renamed from: d */
    public static C23054b f68432d;

    /* renamed from: a */
    public final Lock f68433a = new ReentrantLock();

    /* renamed from: b */
    public final SharedPreferences f68434b;

    public C23054b(Context context) {
        this.f68434b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* renamed from: b */
    public static C23054b m73027b(Context context) {
        AbstractC13910m.m49335l(context);
        Lock lock = f68431c;
        lock.lock();
        try {
            if (f68432d == null) {
                f68432d = new C23054b(context.getApplicationContext());
            }
            C23054b c23054b = f68432d;
            lock.unlock();
            return c23054b;
        } catch (Throwable th2) {
            f68431c.unlock();
            throw th2;
        }
    }

    /* renamed from: i */
    public static final String m73028i(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: a */
    public void m73029a() {
        this.f68433a.lock();
        try {
            this.f68434b.edit().clear().apply();
        } finally {
            this.f68433a.unlock();
        }
    }

    /* renamed from: c */
    public GoogleSignInAccount m73030c() {
        String strM73035h;
        String strM73035h2 = m73035h("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM73035h2) && (strM73035h = m73035h(m73028i("googleSignInAccount", strM73035h2))) != null) {
            try {
                return GoogleSignInAccount.m33927Y1(strM73035h);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* renamed from: d */
    public GoogleSignInOptions m73031d() {
        String strM73035h;
        String strM73035h2 = m73035h("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM73035h2) && (strM73035h = m73035h(m73028i("googleSignInOptions", strM73035h2))) != null) {
            try {
                return GoogleSignInOptions.m33940B1(strM73035h);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* renamed from: e */
    public String m73032e() {
        return m73035h("refreshToken");
    }

    /* renamed from: f */
    public void m73033f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        AbstractC13910m.m49335l(googleSignInAccount);
        AbstractC13910m.m49335l(googleSignInOptions);
        m73034g("defaultGoogleSignInAccount", googleSignInAccount.m33933f2());
        AbstractC13910m.m49335l(googleSignInAccount);
        AbstractC13910m.m49335l(googleSignInOptions);
        String strM33933f2 = googleSignInAccount.m33933f2();
        m73034g(m73028i("googleSignInAccount", strM33933f2), googleSignInAccount.m33934g2());
        m73034g(m73028i("googleSignInOptions", strM33933f2), googleSignInOptions.m33945Y1());
    }

    /* renamed from: g */
    public final void m73034g(String str, String str2) {
        this.f68433a.lock();
        try {
            this.f68434b.edit().putString(str, str2).apply();
        } finally {
            this.f68433a.unlock();
        }
    }

    /* renamed from: h */
    public final String m73035h(String str) {
        this.f68433a.lock();
        try {
            return this.f68434b.getString(str, null);
        } finally {
            this.f68433a.unlock();
        }
    }
}
