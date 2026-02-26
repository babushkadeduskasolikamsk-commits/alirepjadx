package com.alibaba.p065ut.abtest.internal.debug;

import android.content.ContentValues;
import android.database.Cursor;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;

/* loaded from: classes4.dex */
public class DebugDO extends ABDataObject {
    public static final String COLUMN_DEBUG_KEY = "debug_key";
    public static final String COLUMN_EXPIRED_TIME = "expired_time";
    private static final long serialVersionUID = -8717474586033072944L;
    private String debugKey;
    private long expiredTime;

    public DebugDO() {
    }

    public String getDebugKey() {
        return this.debugKey;
    }

    public long getExpiredTime() {
        return this.expiredTime;
    }

    public void setDebugKey(String str) {
        this.debugKey = str;
    }

    public void setExpiredTime(long j11) {
        this.expiredTime = j11;
    }

    @Override // com.alibaba.p065ut.abtest.internal.database.ABDataObject, com.alibaba.p065ut.abtest.internal.database.DataObject
    public ContentValues toContentValues() {
        ContentValues contentValues = super.toContentValues();
        contentValues.put(COLUMN_DEBUG_KEY, getDebugKey());
        contentValues.put(COLUMN_EXPIRED_TIME, Long.valueOf(getExpiredTime()));
        return contentValues;
    }

    public DebugDO(Cursor cursor) {
        super(cursor);
        this.debugKey = getCursorString(cursor, COLUMN_DEBUG_KEY);
        this.expiredTime = getCursorLong(cursor, COLUMN_EXPIRED_TIME);
    }
}
