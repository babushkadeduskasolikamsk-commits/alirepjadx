package ru.mail.libverify.p579m;

import android.database.Cursor;
import org.android.agoo.common.AgooConstants;
import ru.mail.libverify.p579m.C21166m;

/* renamed from: ru.mail.libverify.m.f */
/* loaded from: classes6.dex */
public final class C21159f {

    /* renamed from: a */
    public Cursor f62881a;

    /* renamed from: b */
    public int f62882b;

    /* renamed from: c */
    public int f62883c;

    /* renamed from: d */
    public int f62884d;

    /* renamed from: e */
    public int f62885e;

    public C21159f(Cursor cursor) {
        this.f62881a = cursor;
        this.f62882b = cursor.getColumnIndex("_id");
        this.f62883c = cursor.getColumnIndex("type");
        this.f62884d = cursor.getColumnIndex("address");
        this.f62885e = cursor.getColumnIndex(AgooConstants.MESSAGE_BODY);
    }

    /* renamed from: a */
    public final C21155b m68039a() {
        return new C21155b(this.f62881a.getLong(this.f62882b), C21166m.c.m68080a(this.f62881a.getInt(this.f62883c)), this.f62881a.getString(this.f62884d), this.f62881a.getString(this.f62885e));
    }

    /* renamed from: b */
    public final boolean m68040b() {
        return this.f62881a.moveToFirst();
    }

    /* renamed from: c */
    public final boolean m68041c() {
        return this.f62881a.moveToNext();
    }
}
