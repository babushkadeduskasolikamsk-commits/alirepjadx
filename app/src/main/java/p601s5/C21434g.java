package p601s5;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.MalformedURLException;
import java.net.URL;
import p508q5.AbstractC20367b;

/* renamed from: s5.g */
/* loaded from: classes.dex */
public class C21434g {

    /* renamed from: a */
    public String f63457a;

    /* renamed from: b */
    public String f63458b;

    /* renamed from: c */
    public String f63459c;

    /* renamed from: d */
    public int f63460d;

    /* renamed from: e */
    public String f63461e;

    /* renamed from: f */
    public String f63462f;

    /* renamed from: g */
    public volatile boolean f63463g;

    public C21434g() {
        this.f63463g = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
    
        if (r4 <= 65535) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p601s5.C21434g m68817g(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p601s5.C21434g.m68817g(java.lang.String):s5.g");
    }

    /* renamed from: a */
    public boolean m68818a() {
        if (this.f63460d == 0) {
            return false;
        }
        if (!OConstant.HTTP.equals(this.f63457a) || this.f63460d == 80) {
            return "https".equals(this.f63457a) && this.f63460d != 443;
        }
        return true;
    }

    /* renamed from: b */
    public void m68819b() {
        this.f63463g = true;
        if (OConstant.HTTP.equals(this.f63457a)) {
            return;
        }
        this.f63457a = OConstant.HTTP;
        String str = this.f63461e;
        this.f63461e = AbstractC21441n.m68856e(OConstant.HTTP, StringUtils.PROCESS_POSTFIX_DELIMITER, str.substring(str.indexOf(WVUtils.URL_SEPARATOR)));
    }

    /* renamed from: c */
    public int m68820c() {
        return this.f63460d;
    }

    /* renamed from: d */
    public String m68821d() {
        return this.f63458b;
    }

    /* renamed from: e */
    public boolean m68822e() {
        return this.f63463g;
    }

    /* renamed from: f */
    public void m68823f() {
        this.f63463g = true;
    }

    /* renamed from: h */
    public String m68824h() {
        return this.f63459c;
    }

    /* renamed from: i */
    public void m68825i(String str, int i11) {
        if (str != null) {
            int iIndexOf = this.f63461e.indexOf(WVUtils.URL_SEPARATOR) + 2;
            while (iIndexOf < this.f63461e.length() && this.f63461e.charAt(iIndexOf) != '/') {
                iIndexOf++;
            }
            boolean zM65196d = AbstractC20367b.m65196d(str);
            StringBuilder sb2 = new StringBuilder(this.f63461e.length() + str.length());
            sb2.append(this.f63457a);
            sb2.append("://");
            if (zM65196d) {
                sb2.append('[');
            }
            sb2.append(str);
            if (zM65196d) {
                sb2.append(']');
            }
            if (i11 != 0) {
                sb2.append(':');
                sb2.append(i11);
            } else if (this.f63460d != 0) {
                sb2.append(':');
                sb2.append(this.f63460d);
            }
            sb2.append(this.f63461e.substring(iIndexOf));
            this.f63461e = sb2.toString();
        }
    }

    /* renamed from: j */
    public String m68826j() {
        return this.f63457a;
    }

    /* renamed from: k */
    public void m68827k(String str) {
        if (this.f63463g || str.equalsIgnoreCase(this.f63457a)) {
            return;
        }
        this.f63457a = str;
        String str2 = this.f63461e;
        String strM68856e = AbstractC21441n.m68856e(str, StringUtils.PROCESS_POSTFIX_DELIMITER, str2.substring(str2.indexOf(WVUtils.URL_SEPARATOR)));
        this.f63461e = strM68856e;
        this.f63462f = AbstractC21441n.m68856e(str, StringUtils.PROCESS_POSTFIX_DELIMITER, this.f63462f.substring(strM68856e.indexOf(WVUtils.URL_SEPARATOR)));
    }

    /* renamed from: l */
    public String m68828l() {
        return this.f63462f;
    }

    /* renamed from: m */
    public URL m68829m() {
        try {
            return new URL(this.f63461e);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    /* renamed from: n */
    public String m68830n() {
        return this.f63461e;
    }

    public String toString() {
        return this.f63461e;
    }

    public C21434g(C21434g c21434g) {
        this.f63463g = false;
        this.f63457a = c21434g.f63457a;
        this.f63458b = c21434g.f63458b;
        this.f63459c = c21434g.f63459c;
        this.f63461e = c21434g.f63461e;
        this.f63462f = c21434g.f63462f;
        this.f63463g = c21434g.f63463g;
    }
}
