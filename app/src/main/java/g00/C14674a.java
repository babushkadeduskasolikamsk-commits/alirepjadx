package g00;

import android.util.Log;
import d00.C13892g;
import java.util.Locale;

/* renamed from: g00.a */
/* loaded from: classes5.dex */
public class C14674a {

    /* renamed from: a */
    public final String f43551a;

    /* renamed from: b */
    public final String f43552b;

    /* renamed from: c */
    public final C13892g f43553c;

    /* renamed from: d */
    public final int f43554d;

    public C14674a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f43552b = string;
        this.f43551a = str;
        this.f43553c = new C13892g(str);
        int i11 = 2;
        while (i11 <= 7 && !Log.isLoggable(this.f43551a, i11)) {
            i11++;
        }
        this.f43554d = i11;
    }

    /* renamed from: a */
    public void m51756a(String str, Object... objArr) {
        if (m51759d(3)) {
            m51758c(str, objArr);
        }
    }

    /* renamed from: b */
    public void m51757b(String str, Object... objArr) {
        Log.e(this.f43551a, m51758c(str, objArr));
    }

    /* renamed from: c */
    public String m51758c(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f43552b.concat(str);
    }

    /* renamed from: d */
    public boolean m51759d(int i11) {
        return this.f43554d <= i11;
    }

    /* renamed from: e */
    public void m51760e(String str, Object... objArr) {
        m51758c(str, objArr);
    }
}
