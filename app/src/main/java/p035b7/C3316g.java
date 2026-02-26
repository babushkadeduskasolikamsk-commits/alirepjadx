package p035b7;

import java.io.ByteArrayOutputStream;
import okhttp3.C19729s;
import org.json.JSONObject;

/* renamed from: b7.g */
/* loaded from: classes.dex */
public class C3316g {

    /* renamed from: a */
    public int f11768a;

    /* renamed from: b */
    public String f11769b;

    /* renamed from: c */
    public C3321l f11770c;

    /* renamed from: d */
    public int f11771d;

    /* renamed from: e */
    public int f11772e;

    /* renamed from: f */
    public ByteArrayOutputStream f11773f = null;

    /* renamed from: g */
    public String f11774g;

    /* renamed from: h */
    public String f11775h;

    /* renamed from: i */
    public byte[] f11776i;

    /* renamed from: j */
    public C19729s f11777j;

    /* renamed from: k */
    public String f11778k;

    /* renamed from: l */
    public JSONObject f11779l;

    /* renamed from: m */
    public Object f11780m;

    public C3316g(int i11, String str, int i12, int i13) {
        this.f11768a = i11;
        this.f11769b = str;
        this.f11771d = i12;
        this.f11772e = i13;
    }

    /* renamed from: a */
    public boolean m15023a() {
        return this.f11772e == 0;
    }

    /* renamed from: b */
    public boolean m15024b() {
        int i11 = this.f11771d;
        return i11 >= 200 && i11 < 300;
    }

    /* renamed from: c */
    public boolean m15025c() {
        return m15023a() && m15024b();
    }

    public String toString() {
        return "GundamResponse{fromEngine=" + this.f11768a + ", ip='" + this.f11769b + "', statisticData=" + this.f11770c + ", statusCode=" + this.f11771d + ", code=" + this.f11772e + ", writer=" + this.f11773f + ", errorMsg='" + this.f11774g + "', body='" + this.f11775h + "'}";
    }

    public C3316g(int i11, String str) {
        this.f11768a = i11;
        this.f11769b = str;
    }
}
