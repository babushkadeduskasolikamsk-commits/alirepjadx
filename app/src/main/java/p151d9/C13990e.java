package p151d9;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import p293i9.C15335e;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17471u;
import p773y8.C23156d;

/* renamed from: d9.e */
/* loaded from: classes4.dex */
public class C13990e {

    /* renamed from: a */
    public a f41490a = new a();

    /* renamed from: b */
    public boolean f41491b;

    /* renamed from: d9.e$a */
    public static class a {

        /* renamed from: a */
        public String f41492a = "v6-adashx.ut.taobao.com";

        /* renamed from: b */
        public int f41493b = Constants.PORT;

        /* renamed from: c */
        public String m49539c() {
            return this.f41492a;
        }

        /* renamed from: d */
        public int m49540d() {
            return this.f41493b;
        }
    }

    public C13990e() {
        this.f41491b = false;
        try {
            Context contextM73373k = C23156d.m73331o().m73373k();
            String strM56994f = AbstractC17449a.m56994f(contextM73373k, "utanalytics_tnet_host_port_ipv6");
            if (!TextUtils.isEmpty(strM56994f)) {
                this.f41491b = true;
            }
            m49536b(strM56994f);
            String strM57091a = AbstractC17471u.m57091a(contextM73373k, "utanalytics_tnet_host_port_ipv6");
            if (!TextUtils.isEmpty(strM57091a)) {
                this.f41491b = true;
            }
            m49536b(strM57091a);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public a m49535a() {
        if (this.f41491b) {
            return this.f41490a;
        }
        if (C15335e.m53341c().m53344d()) {
            return null;
        }
        return this.f41490a;
    }

    /* renamed from: b */
    public final synchronized void m49536b(String str) {
        String strTrim;
        int iIndexOf;
        if (!TextUtils.isEmpty(str) && (iIndexOf = (strTrim = str.trim()).indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER)) != -1) {
            String strSubstring = strTrim.substring(0, iIndexOf);
            int i11 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
            if (!TextUtils.isEmpty(strSubstring) && i11 > 0) {
                this.f41490a.f41492a = strSubstring;
                this.f41490a.f41493b = i11;
            }
        }
    }
}
