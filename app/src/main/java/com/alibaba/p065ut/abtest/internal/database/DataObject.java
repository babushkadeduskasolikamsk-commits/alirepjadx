package com.alibaba.p065ut.abtest.internal.database;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.Serializable;

/* loaded from: classes4.dex */
public abstract class DataObject implements Serializable {
    public int getCursorInt(Cursor cursor, String str) {
        return getCursorInt(cursor, str, 0);
    }

    public long getCursorLong(Cursor cursor, String str) {
        return getCursorLong(cursor, str, 0L);
    }

    public String getCursorString(Cursor cursor, String str) {
        return getCursorString(cursor, str, null);
    }

    public abstract ContentValues toContentValues();

    public int getCursorInt(Cursor cursor, String str, int i11) {
        int columnIndex = cursor.getColumnIndex(str);
        return columnIndex >= 0 ? cursor.getInt(columnIndex) : i11;
    }

    public long getCursorLong(Cursor cursor, String str, long j11) {
        int columnIndex = cursor.getColumnIndex(str);
        return columnIndex >= 0 ? cursor.getLong(columnIndex) : j11;
    }

    public String getCursorString(Cursor cursor, String str, String str2) {
        int columnIndex = cursor.getColumnIndex(str);
        return columnIndex >= 0 ? cursor.getString(columnIndex) : str2;
    }
}
