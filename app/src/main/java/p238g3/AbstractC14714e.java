package p238g3;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* renamed from: g3.e */
/* loaded from: classes3.dex */
public abstract class AbstractC14714e {
    /* renamed from: a */
    public static void m51826a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC14711b.m51823a(autoCloseable);
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static String m51827b(Context context, Uri uri) {
        return m51828c(context, uri, "_display_name", null);
    }

    /* renamed from: c */
    public static String m51828c(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                    m51826a(cursorQuery);
                    return str2;
                }
                String string = cursorQuery.getString(0);
                m51826a(cursorQuery);
                return string;
            } catch (Exception e11) {
                e11.toString();
                m51826a(cursorQuery);
                return str2;
            }
        } catch (Throwable th2) {
            m51826a(cursorQuery);
            throw th2;
        }
    }
}
