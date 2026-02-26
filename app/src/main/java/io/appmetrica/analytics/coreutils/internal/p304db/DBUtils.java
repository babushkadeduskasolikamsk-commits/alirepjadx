package io.appmetrica.analytics.coreutils.internal.p304db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreutils.internal.p305io.CloseableUtilsKt;

/* loaded from: classes5.dex */
public class DBUtils {
    public static void cursorRowToContentValues(Cursor cursor, ContentValues contentValues) {
        try {
            enhancedCursorRowToContentValues(cursor, contentValues);
        } catch (Throwable unused) {
        }
    }

    public static void enhancedCursorRowToContentValues(Cursor cursor, ContentValues contentValues) {
        String[] columnNames = cursor.getColumnNames();
        int length = columnNames.length;
        for (int i11 = 0; i11 < length; i11++) {
            int type = cursor.getType(i11);
            if (type == 0) {
                contentValues.put(columnNames[i11], cursor.getString(i11));
            } else if (type == 1) {
                contentValues.put(columnNames[i11], Long.valueOf(cursor.getLong(i11)));
            } else if (type == 2) {
                contentValues.put(columnNames[i11], Double.valueOf(cursor.getDouble(i11)));
            } else if (type == 3) {
                contentValues.put(columnNames[i11], cursor.getString(i11));
            } else if (type != 4) {
                contentValues.put(columnNames[i11], cursor.getString(i11));
            } else {
                contentValues.put(columnNames[i11], cursor.getBlob(i11));
            }
        }
    }

    public static long queryRowsCount(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT count() FROM " + str, null);
            return cursorRawQuery.moveToFirst() ? cursorRawQuery.getLong(0) : 0L;
        } finally {
            CloseableUtilsKt.closeSafely(cursorRawQuery);
        }
    }
}
