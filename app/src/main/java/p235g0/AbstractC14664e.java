package p235g0;

import android.app.Application;
import android.content.res.Resources;
import p202f.C14319a;

/* renamed from: g0.e */
/* loaded from: classes.dex */
public abstract class AbstractC14664e {

    /* renamed from: a */
    public static boolean f43540a = false;

    /* renamed from: b */
    public static boolean f43541b = false;

    /* renamed from: c */
    public static boolean f43542c = false;

    /* renamed from: a */
    public static synchronized void m51690a() {
        if (!f43541b) {
            try {
                Application application = C14319a.f42267y;
                if (application != null) {
                    f43540a = (application.getApplicationInfo().flags & 2) != 0;
                    f43541b = true;
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m51691b() {
        if (!f43541b) {
            m51690a();
        }
        return f43540a;
    }

    /* renamed from: c */
    public static boolean m51692c() {
        try {
            return Resources.getSystem().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m51693d() {
        return AbstractC14671l.m51726h() && m51691b();
    }

    /* renamed from: e */
    public static boolean m51694e() {
        Application application = C14319a.f42267y;
        if (application != null) {
            return "com.taobao.taobao".equals(application.getPackageName());
        }
        return false;
    }

    /* renamed from: f */
    public static void m51695f(boolean z11) {
        f43542c = z11;
    }
}
