package android.taobao.windvane.connect;

import android.net.Uri;
import java.util.Map;

/* renamed from: android.taobao.windvane.connect.c */
/* loaded from: classes.dex */
public class C0305c {

    /* renamed from: a */
    public Uri f779a;

    /* renamed from: b */
    public byte[] f780b;

    /* renamed from: c */
    public String f781c = "GET";

    /* renamed from: d */
    public Map f782d = null;

    /* renamed from: e */
    public boolean f783e = true;

    /* renamed from: f */
    public int f784f = 1;

    /* renamed from: g */
    public int f785g = 5000;

    /* renamed from: h */
    public int f786h = 5000;

    /* renamed from: i */
    public String f787i = "NONE";

    public C0305c(String str) {
        if (str == null) {
            throw new NullPointerException("HttpRequest init error, url is null.");
        }
        this.f779a = Uri.parse(str);
    }

    /* renamed from: a */
    public int m975a() {
        return this.f785g;
    }

    /* renamed from: b */
    public Map m976b() {
        return this.f782d;
    }

    /* renamed from: c */
    public String m977c() {
        return this.f781c;
    }

    /* renamed from: d */
    public byte[] m978d() {
        return this.f780b;
    }

    /* renamed from: e */
    public int m979e() {
        return this.f786h;
    }

    /* renamed from: f */
    public int m980f() {
        return this.f784f;
    }

    /* renamed from: g */
    public Uri m981g() {
        return this.f779a;
    }

    /* renamed from: h */
    public boolean m982h() {
        return this.f783e;
    }

    /* renamed from: i */
    public void m983i(String str) {
        this.f781c = str;
    }

    /* renamed from: j */
    public void m984j(byte[] bArr) {
        this.f780b = bArr;
    }

    /* renamed from: k */
    public void m985k(boolean z11) {
        this.f783e = z11;
    }

    /* renamed from: l */
    public void m986l(Uri uri) {
        if (uri != null) {
            this.f779a = uri;
        }
    }
}
