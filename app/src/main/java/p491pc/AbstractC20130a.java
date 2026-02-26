package p491pc;

import android.content.ContentValues;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mc.C19089b;

/* renamed from: pc.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20130a extends AbstractC20133d {
    @Override // p491pc.AbstractC20133d
    /* renamed from: b */
    public AbstractC20134e mo64522b() {
        return C20131b.m64526k();
    }

    /* renamed from: h */
    public int m64523h(C20136g c20136g) {
        if (c20136g == null) {
            c20136g = new C20136g();
        }
        if (TextUtils.isEmpty(C19089b.m61191i().m61204n())) {
            c20136g.m64547e(new C20135f("owner_id IS NULL", new Object[0]), new C20135f[0]);
        } else {
            c20136g.m64547e(new C20135f("owner_id=?", C19089b.m61191i().m61204n()), new C20135f[0]);
        }
        C20135f c20135fM64546b = c20136g.m64546b();
        return super.m64527a(c20135fM64546b.m64541c(), c20135fM64546b.m64542d());
    }

    /* renamed from: i */
    public long[] m64524i(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ContentValues contentValues = ((ABDataObject) it.next()).toContentValues();
                contentValues.put(ABDataObject.COLUMN_CREATE_TIME, Long.valueOf(jCurrentTimeMillis));
                contentValues.put(ABDataObject.COLUMN_MODIFIED_TIME, Long.valueOf(jCurrentTimeMillis));
                contentValues.put(ABDataObject.COLUMN_OWNER_ID, C19089b.m61191i().m61204n());
                arrayList.add(contentValues);
            }
        }
        return mo64522b().m64536h(mo62293c(), 5, arrayList);
    }

    /* renamed from: j */
    public ArrayList m64525j(String[] strArr, String str, int i11, int i12, C20136g c20136g) {
        if (c20136g == null) {
            c20136g = new C20136g();
        }
        if (TextUtils.isEmpty(C19089b.m61191i().m61204n())) {
            c20136g.m64547e(new C20135f("owner_id IS NULL", new Object[0]), new C20135f[0]);
        } else {
            c20136g.m64547e(new C20135f("owner_id=?", C19089b.m61191i().m61204n()), new C20135f[0]);
        }
        C20135f c20135fM64546b = c20136g.m64546b();
        return super.m64530f(strArr, str, i11, i12, c20135fM64546b.m64541c(), c20135fM64546b.m64542d());
    }
}
