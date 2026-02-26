package p436nq;

import android.database.Cursor;
import nu.AbstractC19514c;

/* renamed from: nq.d */
/* loaded from: classes4.dex */
public class C19497d extends AbstractC19514c {

    /* renamed from: j */
    public boolean f57214j = false;

    /* renamed from: k */
    public long f57215k = 0;

    public C19497d(Cursor cursor) {
        m62491a(cursor);
    }

    /* renamed from: a */
    public final void m62491a(Cursor cursor) {
        if (!cursor.isNull(0)) {
            this.f57351a = cursor.getInt(0);
        }
        if (!cursor.isNull(1)) {
            this.f57352b = cursor.getString(1);
        }
        if (!cursor.isNull(2)) {
            this.f57353c = cursor.getString(2);
        }
        if (!cursor.isNull(3)) {
            this.f57355e = cursor.getDouble(3);
        }
        if (!cursor.isNull(4)) {
            this.f57356f = cursor.getDouble(4);
        }
        if (!cursor.isNull(5)) {
            this.f57357g = cursor.getLong(5);
        }
        if (!cursor.isNull(8)) {
            this.f57358h = cursor.getString(8);
        }
        if (!cursor.isNull(9)) {
            this.f57359i = cursor.getInt(9);
        }
        if (!cursor.isNull(10)) {
            this.f57354d = cursor.getLong(10);
        }
        if (cursor.isNull(11)) {
            return;
        }
        this.f57215k = cursor.getLong(11);
    }
}
