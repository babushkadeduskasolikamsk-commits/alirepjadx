package p293i9;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17471u;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: i9.e */
/* loaded from: classes4.dex */
public class C15335e implements C23353d.a {

    /* renamed from: c */
    public static C15335e f45365c;

    /* renamed from: a */
    public a f45366a;

    /* renamed from: b */
    public boolean f45367b;

    /* renamed from: i9.e$a */
    public static class a {

        /* renamed from: a */
        public String f45368a = "adashx.m.taobao.com";

        /* renamed from: b */
        public int f45369b = Constants.PORT;

        /* renamed from: a */
        public String m53345a() {
            return this.f45368a;
        }

        /* renamed from: b */
        public int m53346b() {
            return this.f45369b;
        }
    }

    public C15335e() {
        this.f45367b = false;
        try {
            this.f45366a = new a();
            String strM56994f = AbstractC17449a.m56994f(C23156d.m73331o().m73373k(), "utanalytics_tnet_host_port");
            if (!TextUtils.isEmpty(strM56994f)) {
                this.f45367b = true;
            }
            m53342e(strM56994f);
            String strM57091a = AbstractC17471u.m57091a(C23156d.m73331o().m73373k(), "utanalytics_tnet_host_port");
            if (!TextUtils.isEmpty(strM57091a)) {
                this.f45367b = true;
            }
            m53342e(strM57091a);
            m53342e(C23353d.m73898h().m73902g("utanalytics_tnet_host_port"));
            C23353d.m73898h().m73905k("utanalytics_tnet_host_port", this);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static synchronized C15335e m53341c() {
        try {
            if (f45365c == null) {
                f45365c = new C15335e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45365c;
    }

    /* renamed from: e */
    private void m53342e(String str) throws NumberFormatException {
        String strTrim;
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = (strTrim = str.trim()).indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER)) == -1) {
            return;
        }
        String strSubstring = strTrim.substring(0, iIndexOf);
        int i11 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
        if (TextUtils.isEmpty(strSubstring) || i11 <= 0) {
            return;
        }
        a aVar = this.f45366a;
        aVar.f45368a = strSubstring;
        aVar.f45369b = i11;
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) throws NumberFormatException {
        m53342e(str2);
    }

    /* renamed from: b */
    public a m53343b() {
        return this.f45366a;
    }

    /* renamed from: d */
    public boolean m53344d() {
        return this.f45367b;
    }
}
