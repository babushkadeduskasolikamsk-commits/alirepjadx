package com.alipay.p087a.p088a.p089a.p090a;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.a.a.a.a.j */
/* loaded from: classes4.dex */
public final class C8204j extends AbstractC8209o {

    /* renamed from: b */
    public String f25271b;

    /* renamed from: c */
    public byte[] f25272c;

    /* renamed from: g */
    public boolean f25276g;

    /* renamed from: e */
    public ArrayList f25274e = new ArrayList();

    /* renamed from: f */
    public Map f25275f = new HashMap();

    /* renamed from: d */
    public String f25273d = MimeType.FORM;

    public C8204j(String str) {
        this.f25271b = str;
    }

    /* renamed from: b */
    public final String m30911b(String str) {
        Map map = this.f25275f;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    /* renamed from: c */
    public final void m30912c(String str, String str2) {
        if (this.f25275f == null) {
            this.f25275f = new HashMap();
        }
        this.f25275f.put(str, str2);
    }

    /* renamed from: d */
    public final void m30913d(Header header) {
        this.f25274e.add(header);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8204j.class != obj.getClass()) {
            return false;
        }
        C8204j c8204j = (C8204j) obj;
        byte[] bArr = this.f25272c;
        if (bArr == null) {
            if (c8204j.f25272c != null) {
                return false;
            }
        } else if (!bArr.equals(c8204j.f25272c)) {
            return false;
        }
        String str = this.f25271b;
        if (str == null) {
            if (c8204j.f25271b != null) {
                return false;
            }
        } else if (!str.equals(c8204j.f25271b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map map = this.f25275f;
        int iHashCode = ((map == null || !map.containsKey("id")) ? 1 : ((String) this.f25275f.get("id")).hashCode() + 31) * 31;
        String str = this.f25271b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f25271b, this.f25274e);
    }
}
