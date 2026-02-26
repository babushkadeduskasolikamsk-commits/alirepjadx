package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.rm */
/* loaded from: classes6.dex */
public final class C16565rm {

    /* renamed from: a */
    public final HashMap f48517a;

    public C16565rm(@NonNull String str, @NonNull HashMap<String, List<String>> map) {
        this.f48517a = map;
    }

    @VisibleForTesting
    /* renamed from: a */
    public final HashMap<String, List<String>> m55366a() {
        return this.f48517a;
    }

    /* renamed from: a */
    public final boolean m55367a(SQLiteDatabase sQLiteDatabase) {
        try {
            boolean zEquals = true;
            for (Map.Entry entry : this.f48517a.entrySet()) {
                try {
                    SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
                    Cursor cursorQuery = sQLiteDatabase2.query((String) entry.getKey(), null, null, null, null, null, null);
                    if (cursorQuery == null) {
                        AbstractC16391kn.m55070a(cursorQuery);
                        return false;
                    }
                    List list = (List) entry.getValue();
                    List listAsList = Arrays.asList(cursorQuery.getColumnNames());
                    Collections.sort(listAsList);
                    zEquals &= list.equals(listAsList);
                    AbstractC16391kn.m55070a(cursorQuery);
                    sQLiteDatabase = sQLiteDatabase2;
                } catch (Throwable th2) {
                    AbstractC16391kn.m55070a((Cursor) null);
                    throw th2;
                }
            }
            return zEquals;
        } catch (Throwable unused) {
            return false;
        }
    }
}
