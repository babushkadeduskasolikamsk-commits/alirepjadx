package p291i7;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import p308iu.C16866a;

/* renamed from: i7.a */
/* loaded from: classes3.dex */
public class C15326a {

    /* renamed from: d */
    public static C15326a f45332d;

    /* renamed from: a */
    public final int f45333a = 10485760;

    /* renamed from: b */
    public C16866a f45334b;

    /* renamed from: c */
    public Context f45335c;

    public C15326a(Context context) {
        this.f45335c = context.getApplicationContext();
        m53315e();
    }

    /* renamed from: b */
    public static void m53310b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static C15326a m53311d(Context context) {
        if (f45332d == null) {
            synchronized (C15326a.class) {
                try {
                    if (f45332d == null) {
                        f45332d = new C15326a(context);
                    }
                } finally {
                }
            }
        }
        return f45332d;
    }

    /* renamed from: g */
    public static String m53312g(AbstractC4077e abstractC4077e) {
        return "";
    }

    /* renamed from: a */
    public void m53313a() {
        C16866a c16866a = this.f45334b;
        if (c16866a == null) {
            return;
        }
        try {
            c16866a.m55830G();
        } catch (Exception unused) {
        } finally {
            m53315e();
        }
    }

    /* renamed from: c */
    public String m53314c(AbstractC4077e abstractC4077e) throws Throwable {
        if (this.f45334b == null) {
            return null;
        }
        try {
            C16866a.d dVarM55833U = this.f45334b.m55833U(m53312g(abstractC4077e));
            if (dVarM55833U == null) {
                return null;
            }
            try {
                try {
                    if (System.currentTimeMillis() > Long.parseLong(dVarM55833U.getString(0))) {
                        m53310b(dVarM55833U);
                        return null;
                    }
                    String string = dVarM55833U.getString(1);
                    m53310b(dVarM55833U);
                    return string;
                } catch (Exception e11) {
                    e11.toString();
                    m53310b(dVarM55833U);
                    return null;
                }
            } catch (Throwable unused) {
                m53310b(dVarM55833U);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* renamed from: e */
    public void m53315e() {
        try {
            this.f45334b = C16866a.m55821i0(new File(this.f45335c.getCacheDir(), "diskCache"), 20161209, 2, 10485760L);
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    public void m53316f(AbstractC4077e abstractC4077e, String str) {
        if (this.f45334b == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + abstractC4077e.getCacheTTL();
        try {
            C16866a.b bVarM55831N = this.f45334b.m55831N(m53312g(abstractC4077e));
            if (bVarM55831N == null) {
                return;
            }
            bVarM55831N.m55848f(0, String.valueOf(jCurrentTimeMillis));
            bVarM55831N.m55848f(1, str);
            bVarM55831N.m55846d();
        } catch (Exception unused) {
        }
    }
}
