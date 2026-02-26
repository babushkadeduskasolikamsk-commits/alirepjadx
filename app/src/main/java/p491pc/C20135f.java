package p491pc;

import java.util.Collections;
import java.util.List;

/* renamed from: pc.f */
/* loaded from: classes4.dex */
public class C20135f {

    /* renamed from: a */
    public final String f59071a;

    /* renamed from: b */
    public final Object[] f59072b;

    public C20135f(String str, Object... objArr) {
        this.f59071a = str;
        this.f59072b = objArr;
    }

    /* renamed from: a */
    public void m64539a(StringBuilder sb2) {
        sb2.append(this.f59071a);
    }

    /* renamed from: b */
    public void m64540b(List list) {
        Object[] objArr = this.f59072b;
        if (objArr != null) {
            Collections.addAll(list, objArr);
        }
    }

    /* renamed from: c */
    public String m64541c() {
        return this.f59071a;
    }

    /* renamed from: d */
    public String[] m64542d() {
        Object[] objArr = this.f59072b;
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        String[] strArr = new String[objArr.length];
        int i11 = 0;
        while (true) {
            Object[] objArr2 = this.f59072b;
            if (i11 >= objArr2.length) {
                return strArr;
            }
            strArr[i11] = objArr2[i11].toString();
            i11++;
        }
    }
}
