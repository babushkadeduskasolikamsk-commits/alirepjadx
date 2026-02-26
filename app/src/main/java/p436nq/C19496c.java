package p436nq;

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

/* renamed from: nq.c */
/* loaded from: classes4.dex */
public class C19496c implements AbstractC20352a.a {

    /* renamed from: c */
    public static final String[] f57210c = {"_id", ShareConstants.SHARE_TITLE, "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "bucket_id", "_size", "duration"};

    /* renamed from: d */
    public static final Uri f57211d = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;

    /* renamed from: a */
    public Context f57212a;

    /* renamed from: b */
    public a f57213b;

    /* renamed from: nq.c$a */
    public interface a {
        /* renamed from: V1 */
        void mo62490V1(ArrayList arrayList);
    }

    public C19496c(Context context) {
        this.f57212a = context;
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: b */
    public AbstractC20649c mo62486b(int i11, Bundle bundle) {
        return new C20648b(this.f57212a, f57211d, f57210c, null, null, "date_added DESC, _id DESC");
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo62485a(AbstractC20649c abstractC20649c, Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    try {
                        arrayList.add(new C19497d(cursor));
                    } catch (Throwable th2) {
                        cursor.close();
                        throw th2;
                    }
                } catch (Exception unused) {
                }
            }
            cursor.close();
        }
        a aVar = this.f57213b;
        if (aVar != null) {
            aVar.mo62490V1(arrayList);
        }
    }

    /* renamed from: e */
    public void m62489e(a aVar) {
        this.f57213b = aVar;
    }

    @Override // p506q3.AbstractC20352a.a
    /* renamed from: c */
    public void mo62487c(AbstractC20649c abstractC20649c) {
    }
}
