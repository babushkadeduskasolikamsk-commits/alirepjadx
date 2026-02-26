package p482p2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import androidx.core.os.C1587e;

/* renamed from: p2.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20009a {

    /* renamed from: p2.a$a */
    public static class a {
        /* renamed from: a */
        public static Cursor m64297a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        }
    }

    /* renamed from: a */
    public static Cursor m64296a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, C1587e c1587e) throws Exception {
        Object objM7070b;
        if (c1587e != null) {
            try {
                objM7070b = c1587e.m7070b();
            } catch (Exception e11) {
                if (e11 instanceof OperationCanceledException) {
                    throw new androidx.core.os.OperationCanceledException();
                }
                throw e11;
            }
        } else {
            objM7070b = null;
        }
        return a.m64297a(contentResolver, uri, strArr, str, strArr2, str2, (CancellationSignal) objM7070b);
    }
}
