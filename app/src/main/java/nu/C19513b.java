package nu;

import android.database.Cursor;
import com.aliexpress.module.share.service.ShareConstants;

/* renamed from: nu.b */
/* loaded from: classes4.dex */
public class C19513b extends AbstractC19514c {

    /* renamed from: l */
    public static final String[] f57348l = {"_id", ShareConstants.SHARE_TITLE, "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "orientation", "bucket_id", "_size"};

    /* renamed from: j */
    public int f57349j;

    /* renamed from: k */
    public boolean f57350k = false;

    public C19513b(Cursor cursor) {
        m62532a(cursor);
    }

    /* renamed from: a */
    private void m62532a(Cursor cursor) {
        this.f57351a = cursor.getInt(0);
        this.f57352b = cursor.getString(1);
        this.f57353c = cursor.getString(2);
        this.f57355e = cursor.getDouble(3);
        this.f57356f = cursor.getDouble(4);
        this.f57357g = cursor.getLong(5);
        this.f57358h = cursor.getString(8);
        this.f57349j = cursor.getInt(9);
        this.f57359i = cursor.getInt(10);
        this.f57354d = cursor.getLong(11);
    }
}
