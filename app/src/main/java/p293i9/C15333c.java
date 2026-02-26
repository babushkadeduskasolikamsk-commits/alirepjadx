package p293i9;

import android.content.Context;
import android.text.TextUtils;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17471u;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: i9.c */
/* loaded from: classes4.dex */
public class C15333c implements C23353d.a {

    /* renamed from: b */
    public static C15333c f45363b;

    /* renamed from: a */
    public String f45364a = "https://h-adashx.ut.taobao.com/upload";

    public C15333c() {
        try {
            Context contextM73373k = C23156d.m73331o().m73373k();
            if (contextM73373k != null) {
                m53340d(AbstractC17449a.m56994f(contextM73373k, "utanalytics_https_host"));
                m53340d(AbstractC17471u.m57091a(contextM73373k, "utanalytics_https_host"));
            }
            m53340d(C23353d.m73898h().m73902g("utanalytics_https_host"));
            C23353d.m73898h().m73905k("utanalytics_https_host", this);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static synchronized C15333c m53338c() {
        try {
            if (f45363b == null) {
                f45363b = new C15333c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45363b;
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        m53340d(str2);
    }

    /* renamed from: b */
    public String m53339b() {
        AbstractC17461k.m57049f("", "mHttpsUrl", this.f45364a);
        return this.f45364a;
    }

    /* renamed from: d */
    public final void m53340d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f45364a = "https://" + str + "/upload";
    }
}
