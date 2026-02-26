package nu;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.ArrayList;
import p506q3.AbstractC20352a;
import p542r3.AbstractC20649c;
import p542r3.C20648b;

/* renamed from: nu.a */
/* loaded from: classes4.dex */
public class C19512a implements AbstractC20352a.a {

    /* renamed from: c */
    public static final String[] f57344c = {"_id", ShareConstants.SHARE_TITLE, "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "orientation", "bucket_id", "_size"};

    /* renamed from: d */
    public static final Uri f57345d = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;

    /* renamed from: a */
    public Context f57346a;

    /* renamed from: b */
    public a f57347b;

    /* renamed from: nu.a$a */
    public interface a {
        /* renamed from: Z0 */
        void mo62472Z0(ArrayList arrayList);
    }

    public C19512a(Context context) {
        this.f57346a = context;
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: b */
    public AbstractC20649c mo62486b(int i11, Bundle bundle) {
        return new C20648b(this.f57346a, f57345d, f57344c, null, null, "datetaken DESC, _id DESC");
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo62485a(AbstractC20649c abstractC20649c, Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    try {
                        arrayList.add(new C19513b(cursor));
                    } catch (Throwable th2) {
                        cursor.close();
                        throw th2;
                    }
                } catch (Exception unused) {
                }
            }
            cursor.close();
        }
        a aVar = this.f57347b;
        if (aVar != null) {
            aVar.mo62472Z0(arrayList);
        }
    }

    /* renamed from: e */
    public void m62531e(a aVar) {
        this.f57347b = aVar;
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: c */
    public void mo62487c(AbstractC20649c abstractC20649c) {
    }
}
