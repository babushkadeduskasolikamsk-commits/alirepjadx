package p525qn;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qn.g */
/* loaded from: classes4.dex */
public final class C20503g {

    /* renamed from: a */
    public static final C20503g f60286a = new C20503g();

    /* renamed from: c */
    public static /* synthetic */ List m65525c(C20503g c20503g, Context context, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        return c20503g.m65527b(context, i11);
    }

    /* renamed from: a */
    public final List m65526a(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        return m65528d(context, EXTERNAL_CONTENT_URI, i11);
    }

    /* renamed from: b */
    public final List m65527b(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        List mutableList = CollectionsKt.toMutableList((Collection) m65526a(context, i11));
        mutableList.addAll(m65529e(context, i11));
        return mutableList;
    }

    /* renamed from: d */
    public final List m65528d(Context context, Uri uri, int i11) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data", "bucket_display_name"}, null, null, "date_added DESC");
        if (cursorQuery != null) {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
            while (cursorQuery.moveToNext() && (arrayList.size() < i11 || i11 == -1)) {
                arrayList.add(cursorQuery.getString(columnIndexOrThrow));
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: e */
    public final List m65529e(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        return m65528d(context, INTERNAL_CONTENT_URI, i11);
    }

    /* renamed from: f */
    public final boolean m65530f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !m65525c(this, context, 0, 2, null).isEmpty();
    }
}
