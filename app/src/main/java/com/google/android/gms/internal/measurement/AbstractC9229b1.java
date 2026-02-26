package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: com.google.android.gms.internal.measurement.b1 */
/* loaded from: classes.dex */
public abstract class AbstractC9229b1 extends SQLiteOpenHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9229b1(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        super(context, true == str.equals("") ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
        AbstractC9280e1 abstractC9280e1 = AbstractC9280e1.f29003a;
        AbstractC9614y0.m36170a();
    }
}
