package p807z7;

import com.alibaba.aliexpress.painter.util.C4099d;
import java.util.List;
import p211f8.C14453b;

/* renamed from: z7.d */
/* loaded from: classes4.dex */
public class C23347d {

    /* renamed from: a */
    public C14453b f69506a;

    /* renamed from: b */
    public List f69507b;

    /* renamed from: c */
    public boolean f69508c;

    /* renamed from: d */
    public int f69509d;

    /* renamed from: e */
    public String f69510e;

    public C23347d(String str) {
        C14453b c14453b = new C14453b();
        this.f69506a = c14453b;
        c14453b.f42768h = str;
        this.f69510e = str;
    }

    /* renamed from: a */
    public C23347d m73875a(List list) {
        this.f69507b = list;
        return this;
    }

    /* renamed from: b */
    public C23347d m73876b(C4099d.b bVar) {
        if (bVar == null) {
            bVar = C4099d.b.f13990I;
        }
        if (bVar != null) {
            this.f69506a.f42772l = bVar.m17305a();
        }
        return this;
    }

    /* renamed from: c */
    public C23347d m73877c(boolean z11) {
        this.f69508c = z11;
        return this;
    }

    /* renamed from: d */
    public List m73878d() {
        return this.f69507b;
    }

    /* renamed from: e */
    public C23347d m73879e(String str) {
        if (str != null) {
            this.f69506a.f42774n = str;
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23347d)) {
            return false;
        }
        C23347d c23347d = (C23347d) obj;
        if (this.f69508c != c23347d.f69508c) {
            return false;
        }
        String str = this.f69510e;
        String str2 = c23347d.f69510e;
        return str != null ? str.equals(str2) : str2 == null;
    }

    /* renamed from: f */
    public C23347d m73880f(boolean z11) {
        this.f69506a.f42775o = z11;
        return this;
    }

    /* renamed from: g */
    public C23347d m73881g(String str) {
        if (str != null) {
            this.f69506a.f42773m = str;
        }
        return this;
    }

    /* renamed from: h */
    public C23347d m73882h(List list) {
        if (list != null) {
            this.f69506a.m50884c(list);
        }
        return this;
    }

    public int hashCode() {
        int i11 = (this.f69508c ? 1 : 0) * 31;
        String str = this.f69510e;
        return i11 + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: i */
    public C23347d m73883i(int i11) {
        this.f69509d = i11;
        return this;
    }
}
