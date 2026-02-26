package p491pc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* renamed from: pc.g */
/* loaded from: classes4.dex */
public class C20136g {

    /* renamed from: a */
    public final ArrayList f59073a = new ArrayList();

    /* renamed from: a */
    public static void m64543a(StringBuilder sb2, List list, C20135f c20135f) {
        c20135f.m64539a(sb2);
        c20135f.m64540b(list);
    }

    /* renamed from: c */
    public static C20135f m64544c(C20135f c20135f, C20135f c20135f2, C20135f... c20135fArr) {
        return m64545d(" OR ", c20135f, c20135f2, c20135fArr);
    }

    /* renamed from: d */
    public static C20135f m64545d(String str, C20135f c20135f, C20135f c20135f2, C20135f... c20135fArr) {
        StringBuilder sb2 = new StringBuilder("(");
        ArrayList arrayList = new ArrayList();
        m64543a(sb2, arrayList, c20135f);
        sb2.append(str);
        m64543a(sb2, arrayList, c20135f2);
        for (C20135f c20135f3 : c20135fArr) {
            sb2.append(str);
            m64543a(sb2, arrayList, c20135f3);
        }
        sb2.append(')');
        return new C20135f(sb2.toString(), arrayList.toArray());
    }

    /* renamed from: b */
    public C20135f m64546b() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = this.f59073a.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb2.append(" AND ");
            }
            m64543a(sb2, arrayList, (C20135f) listIterator.next());
        }
        return new C20135f(sb2.toString(), arrayList.toArray());
    }

    /* renamed from: e */
    public C20136g m64547e(C20135f c20135f, C20135f... c20135fArr) {
        this.f59073a.add(c20135f);
        if (c20135fArr != null && c20135fArr.length > 0) {
            Collections.addAll(this.f59073a, c20135fArr);
        }
        return this;
    }

    /* renamed from: f */
    public C20136g m64548f(C20135f c20135f, C20135f c20135f2, C20135f... c20135fArr) {
        this.f59073a.add(m64544c(c20135f, c20135f2, c20135fArr));
        return this;
    }
}
