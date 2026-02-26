package p035b7;

import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import java.net.URL;

/* renamed from: b7.a */
/* loaded from: classes3.dex */
public class C3310a {

    /* renamed from: a */
    public String f11739a;

    /* renamed from: b */
    public String f11740b;

    /* renamed from: c */
    public boolean f11741c;

    /* renamed from: d */
    public boolean f11742d;

    /* renamed from: e */
    public String f11743e;

    /* renamed from: f */
    public URL f11744f;

    /* renamed from: h */
    public int f11746h;

    /* renamed from: i */
    public boolean f11747i;

    /* renamed from: g */
    public String f11745g = null;

    /* renamed from: j */
    public boolean f11748j = false;

    public C3310a(String str) {
        this.f11739a = null;
        this.f11740b = null;
        this.f11741c = false;
        this.f11742d = false;
        this.f11743e = "1";
        this.f11744f = null;
        this.f11746h = Constants.PORT;
        try {
            if (str == null) {
                throw new IllegalArgumentException("url is empty!");
            }
            this.f11739a = str;
            this.f11740b = m14987c(str, null);
            this.f11744f = new URL(this.f11739a);
            boolean zContains = AbstractC3313d.m14994b().m15766h().contains(this.f11744f.getHost());
            this.f11741c = zContains;
            if (zContains && this.f11740b != null) {
                this.f11742d = true;
                this.f11747i = true;
            }
            if (this.f11747i && !this.f11739a.startsWith("https")) {
                this.f11739a = this.f11739a.replaceFirst(OConstant.HTTP, "https");
                this.f11744f = new URL(this.f11739a);
            }
            this.f11746h = Constants.PORT;
            if (OConstant.HTTP.equals(this.f11744f.getProtocol())) {
                this.f11743e = "0";
                this.f11746h = 80;
            }
        } catch (Exception unused) {
            AbstractC8190i.m30865c("ConnectUrl", "build ConnectUrl failed", new Object[0]);
        }
    }

    /* renamed from: a */
    public static C3310a m14986a(String str) {
        return new C3310a(str);
    }

    /* renamed from: c */
    public static String m14987c(String str, String str2) {
        String strM14988d;
        return (str == null || str.length() == 0 || (strM14988d = m14988d(str, "aliexpress.mobile/")) == null || strM14988d.length() <= 0) ? str2 : strM14988d;
    }

    /* renamed from: d */
    public static String m14988d(String str, String str2) {
        String[] strArrSplit;
        if (str != null && str.length() != 0) {
            try {
                String strSubstring = str.substring(str.indexOf(str2));
                if (strSubstring != null && strSubstring.length() != 0 && (strArrSplit = strSubstring.split("/")) != null && strArrSplit.length >= 2) {
                    return strArrSplit[1];
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public String m14989b(String str) {
        String str2 = this.f11740b;
        return (str2 == null || str2.length() == 0) ? str : this.f11740b;
    }
}
