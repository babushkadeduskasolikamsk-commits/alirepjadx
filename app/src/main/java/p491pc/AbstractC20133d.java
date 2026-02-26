package p491pc;

import android.database.Cursor;
import com.alibaba.p065ut.abtest.internal.database.DataObject;
import java.util.ArrayList;

/* renamed from: pc.d */
/* loaded from: classes4.dex */
public abstract class AbstractC20133d {
    /* renamed from: a */
    public int m64527a(String str, String... strArr) {
        return mo64522b().m64532b(mo62293c(), str, strArr);
    }

    /* renamed from: b */
    public abstract AbstractC20134e mo64522b();

    /* renamed from: c */
    public abstract String mo62293c();

    /* renamed from: d */
    public ArrayList m64528d(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(mo62294g(cursor));
        }
        return arrayList;
    }

    /* renamed from: e */
    public ArrayList m64529e(Cursor cursor) {
        try {
            return m64528d(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: f */
    public ArrayList m64530f(String[] strArr, String str, int i11, int i12, String str2, String... strArr2) {
        String str3;
        if (i12 > 0) {
            str3 = (i11 * i12) + "," + i12;
        } else {
            str3 = null;
        }
        return m64529e(mo64522b().m64538j(mo62293c(), strArr, str, str3, str2, strArr2));
    }

    /* renamed from: g */
    public abstract DataObject mo62294g(Cursor cursor);
}
