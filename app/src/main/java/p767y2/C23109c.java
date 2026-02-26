package p767y2;

import android.util.Base64;
import androidx.core.util.AbstractC1614i;
import java.util.List;

/* renamed from: y2.c */
/* loaded from: classes.dex */
public final class C23109c {

    /* renamed from: a */
    public final String f68523a;

    /* renamed from: b */
    public final String f68524b;

    /* renamed from: c */
    public final String f68525c;

    /* renamed from: d */
    public final List f68526d;

    /* renamed from: e */
    public final int f68527e = 0;

    /* renamed from: f */
    public final String f68528f;

    public C23109c(String str, String str2, String str3, List list) {
        this.f68523a = (String) AbstractC1614i.m7168g(str);
        this.f68524b = (String) AbstractC1614i.m7168g(str2);
        this.f68525c = (String) AbstractC1614i.m7168g(str3);
        this.f68526d = (List) AbstractC1614i.m7168g(list);
        this.f68528f = m73102a(str, str2, str3);
    }

    /* renamed from: a */
    public final String m73102a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    /* renamed from: b */
    public List m73103b() {
        return this.f68526d;
    }

    /* renamed from: c */
    public int m73104c() {
        return this.f68527e;
    }

    /* renamed from: d */
    public String m73105d() {
        return this.f68528f;
    }

    /* renamed from: e */
    public String m73106e() {
        return this.f68523a;
    }

    /* renamed from: f */
    public String m73107f() {
        return this.f68524b;
    }

    /* renamed from: g */
    public String m73108g() {
        return this.f68525c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f68523a + ", mProviderPackage: " + this.f68524b + ", mQuery: " + this.f68525c + ", mCertificates:");
        for (int i11 = 0; i11 < this.f68526d.size(); i11++) {
            sb2.append(" [");
            List list = (List) this.f68526d.get(i11);
            for (int i12 = 0; i12 < list.size(); i12++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i12), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f68527e);
        return sb2.toString();
    }
}
