package sh0;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21546a {

    /* renamed from: a */
    public static final Object f63851a = new Object();

    /* renamed from: b */
    public static volatile String f63852b;

    /* renamed from: a */
    public static final String m69154a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = f63852b;
        if (str != null) {
            return str;
        }
        synchronized (f63851a) {
            String str2 = f63852b;
            if (str2 != null) {
                return str2;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            String strM69155b = m69155b(applicationContext);
            f63852b = strM69155b;
            return strM69155b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m69155b(android.content.Context r8) {
        /*
            r0 = 0
            java.lang.String r1 = "tracer"
            android.content.SharedPreferences r0 = r8.getSharedPreferences(r1, r0)
            java.lang.String r2 = "device_id"
            r3 = 0
            java.lang.String r4 = r0.getString(r2, r3)
            if (r4 != 0) goto L13
            java.lang.String r5 = "00000000-0000-0000-0000-000000000000"
            goto L14
        L13:
            r5 = r4
        L14:
            java.io.File r8 = r8.getFilesDir()     // Catch: java.io.IOException -> L91
            java.lang.String r6 = "context.filesDir"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r6)     // Catch: java.io.IOException -> L91
            java.io.File r8 = kotlin.p369io.FilesKt.resolve(r8, r1)     // Catch: java.io.IOException -> L91
            java.io.File r8 = vh0.AbstractC22509a.m71822a(r8)     // Catch: java.io.IOException -> L91
            java.lang.String r1 = "device_id.txt"
            java.io.File r8 = kotlin.p369io.FilesKt.resolve(r8, r1)
            boolean r1 = r8.exists()
            if (r1 != 0) goto L33
        L31:
            r1 = r3
            goto L49
        L33:
            r1 = 1
            java.lang.String r1 = kotlin.p369io.FilesKt.readText$default(r8, r3, r1, r3)     // Catch: java.io.IOException -> L47
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)     // Catch: java.io.IOException -> L47
            java.lang.String r1 = r1.toString()     // Catch: java.io.IOException -> L47
            int r6 = r1.length()     // Catch: java.io.IOException -> L47
            if (r6 <= 0) goto L31
            goto L49
        L47:
            goto L31
        L49:
            if (r1 == 0) goto L4c
            return r1
        L4c:
            if (r4 != 0) goto L5c
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r6 = "randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            goto L5d
        L5c:
            r1 = r4
        L5d:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L91
            r6.<init>(r8)     // Catch: java.io.IOException -> L91
            java.nio.charset.Charset r8 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L8a
            byte[] r8 = r1.getBytes(r8)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r7 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r7)     // Catch: java.lang.Throwable -> L8a
            r6.write(r8)     // Catch: java.lang.Throwable -> L8a
            java.io.FileDescriptor r8 = r6.getFD()     // Catch: java.lang.Throwable -> L8a
            r8.sync()     // Catch: java.lang.Throwable -> L8a
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            kotlin.p369io.CloseableKt.closeFinally(r6, r3)     // Catch: java.io.IOException -> L91
            if (r4 == 0) goto L89
            android.content.SharedPreferences$Editor r8 = r0.edit()
            android.content.SharedPreferences$Editor r8 = r8.remove(r2)
            r8.apply()
        L89:
            return r1
        L8a:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L8c
        L8c:
            r0 = move-exception
            kotlin.p369io.CloseableKt.closeFinally(r6, r8)     // Catch: java.io.IOException -> L91
            throw r0     // Catch: java.io.IOException -> L91
        L91:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.AbstractC21546a.m69155b(android.content.Context):java.lang.String");
    }
}
