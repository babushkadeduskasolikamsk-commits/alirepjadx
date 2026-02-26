package p229fv;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.AbstractC8311a;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: fv.e */
/* loaded from: classes4.dex */
public class C14645e {

    /* renamed from: f */
    public static final C14641a f43489f = new C14641a();

    /* renamed from: a */
    public final C14641a f43490a;

    /* renamed from: b */
    public final InterfaceC14644d f43491b;

    /* renamed from: c */
    public final InterfaceC8337b f43492c;

    /* renamed from: d */
    public final ContentResolver f43493d;

    /* renamed from: e */
    public final List f43494e;

    public C14645e(List list, InterfaceC14644d interfaceC14644d, InterfaceC8337b interfaceC8337b, ContentResolver contentResolver) {
        this(list, f43489f, interfaceC14644d, interfaceC8337b, contentResolver);
    }

    /* renamed from: a */
    public int m51620a(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f43493d.openInputStream(uri);
                int iM31346b = AbstractC8311a.m31346b(this.f43494e, inputStreamOpenInputStream, this.f43492c);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iM31346b;
            } catch (Throwable th2) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        } catch (IOException | NullPointerException unused3) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Objects.toString(uri);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused4) {
                return -1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m51621b(android.net.Uri r5) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            fv.d r1 = r4.f43491b     // Catch: java.lang.Throwable -> L21 java.lang.SecurityException -> L23
            android.database.Cursor r1 = r1.mo51619a(r5)     // Catch: java.lang.Throwable -> L21 java.lang.SecurityException -> L23
            if (r1 == 0) goto L1b
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L18 java.lang.SecurityException -> L24
            if (r2 == 0) goto L1b
            r2 = 0
            java.lang.String r5 = r1.getString(r2)     // Catch: java.lang.Throwable -> L18 java.lang.SecurityException -> L24
            r1.close()
            return r5
        L18:
            r5 = move-exception
            r0 = r1
            goto L36
        L1b:
            if (r1 == 0) goto L20
            r1.close()
        L20:
            return r0
        L21:
            r5 = move-exception
            goto L36
        L23:
            r1 = r0
        L24:
            java.lang.String r2 = "ThumbStreamOpener"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L30
            p315j$.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L18
        L30:
            if (r1 == 0) goto L35
            r1.close()
        L35:
            return r0
        L36:
            if (r0 == 0) goto L3b
            r0.close()
        L3b:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p229fv.C14645e.m51621b(android.net.Uri):java.lang.String");
    }

    /* renamed from: c */
    public final boolean m51622c(File file) {
        return this.f43490a.m51606a(file) && 0 < this.f43490a.m51608c(file);
    }

    /* renamed from: d */
    public InputStream m51623d(Uri uri) throws Throwable {
        String strM51621b = m51621b(uri);
        if (TextUtils.isEmpty(strM51621b)) {
            return null;
        }
        File fileM51607b = this.f43490a.m51607b(strM51621b);
        if (!m51622c(fileM51607b)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM51607b);
        try {
            return this.f43493d.openInputStream(uriFromFile);
        } catch (NullPointerException e11) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e11));
        }
    }

    public C14645e(List list, C14641a c14641a, InterfaceC14644d interfaceC14644d, InterfaceC8337b interfaceC8337b, ContentResolver contentResolver) {
        this.f43490a = c14641a;
        this.f43491b = interfaceC14644d;
        this.f43492c = interfaceC8337b;
        this.f43493d = contentResolver;
        this.f43494e = list;
    }
}
