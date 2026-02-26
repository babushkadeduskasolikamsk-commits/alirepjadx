package ga0;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: ga0.b */
/* loaded from: classes6.dex */
public final class C14806b {

    /* renamed from: b */
    public static final Logger f43791b = Logger.getLogger(C14806b.class.getName());

    /* renamed from: a */
    public final boolean f43792a;

    public C14806b(boolean z11) {
        this.f43792a = z11;
    }

    /* renamed from: c */
    public static C14806b m52008c() {
        return new C14806b(false);
    }

    /* renamed from: a */
    public final void m52009a(InputStream inputStream) throws IOException {
        try {
            inputStream.close();
        } catch (IOException e11) {
            f43791b.log(Level.WARNING, "Error closing input stream (ignored)", (Throwable) e11);
        }
    }

    /* renamed from: b */
    public final List m52010b() {
        if (this.f43792a) {
            throw new IllegalArgumentException("Source cannot be null");
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection m52011d(java.io.InputStream r6) throws java.lang.Throwable {
        /*
            r5 = this;
            if (r6 != 0) goto L7
            java.util.List r6 = r5.m52010b()
            return r6
        L7:
            r0 = 0
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L38
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L38
            io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneMetadataCollection r0 = new io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneMetadataCollection     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            r0.<init>()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            r0.readExternal(r1)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            java.util.List r2 = r0.getMetadataList()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            if (r2 != 0) goto L2b
            java.util.List r6 = r0.getMetadataList()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            r5.m52009a(r1)
            return r6
        L27:
            r0 = move-exception
            goto L44
        L29:
            r0 = move-exception
            goto L3c
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            java.lang.String r2 = "Empty metadata"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            throw r0     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
        L33:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L44
        L38:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L3c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "Unable to parse metadata file"
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L27
            throw r2     // Catch: java.lang.Throwable -> L27
        L44:
            if (r1 == 0) goto L4a
            r5.m52009a(r1)
            goto L4d
        L4a:
            r5.m52009a(r6)
        L4d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ga0.C14806b.m52011d(java.io.InputStream):java.util.Collection");
    }
}
