package com.alibaba.p065ut.abtest.internal.bucketing;

import android.content.ContentValues;
import android.database.Cursor;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;

/* loaded from: classes4.dex */
public class ExperimentGroupDO extends ABDataObject {
    public static final String COLUMN_BEGIN_TIME = "begin_time";
    public static final String COLUMN_DATA = "data";
    public static final String COLUMN_END_TIME = "end_time";
    public static final String COLUMN_HIT_COUNT = "hit_count";
    public static final String COLUMN_KEY = "key";
    public static final String COLUMN_TYPE = "type";
    private static final long serialVersionUID = 6826871722970166508L;
    private long beginTime;
    private String data;
    private long endTime;
    private int hitCount;
    private String key;
    private int type;

    public ExperimentGroupDO() {
    }

    public long getBeginTime() {
        return this.beginTime;
    }

    public String getData() {
        return this.data;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getKey() {
        return this.key;
    }

    public int getType() {
        return this.type;
    }

    public void setBeginTime(long j11) {
        this.beginTime = j11;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setEndTime(long j11) {
        this.endTime = j11;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    @Override // com.alibaba.p065ut.abtest.internal.database.ABDataObject, com.alibaba.p065ut.abtest.internal.database.DataObject
    public ContentValues toContentValues() {
        ContentValues contentValues = super.toContentValues();
        contentValues.put(COLUMN_KEY, this.key);
        contentValues.put("type", Integer.valueOf(this.type));
        contentValues.put(COLUMN_BEGIN_TIME, Long.valueOf(this.beginTime));
        contentValues.put(COLUMN_END_TIME, Long.valueOf(this.endTime));
        contentValues.put("data", this.data);
        return contentValues;
    }

    public ExperimentGroupDO(Cursor cursor) {
        super(cursor);
        this.key = getCursorString(cursor, COLUMN_KEY);
        this.type = getCursorInt(cursor, "type");
        this.beginTime = getCursorLong(cursor, COLUMN_BEGIN_TIME);
        this.endTime = getCursorLong(cursor, COLUMN_END_TIME);
        this.data = getCursorString(cursor, "data");
    }
}
