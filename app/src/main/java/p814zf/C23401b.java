package p814zf;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.ByteStreamsKt;
import kotlin.p369io.CloseableKt;
import p238g3.AbstractC14710a;

/* renamed from: zf.b */
/* loaded from: classes4.dex */
public final class C23401b implements InterfaceC23400a {

    /* renamed from: a */
    public final Context f69728a;

    public C23401b(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f69728a = appContext;
    }

    @Override // p814zf.InterfaceC23400a
    /* renamed from: a */
    public File mo74062a() {
        File file = new File(m74069h().getCacheDir(), "media_picker_temp_photos");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // p814zf.InterfaceC23400a
    /* renamed from: b */
    public String mo74063b() {
        return "media_" + System.currentTimeMillis();
    }

    @Override // p814zf.InterfaceC23400a
    /* renamed from: c */
    public String mo74064c(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(uri.getScheme(), "content")) {
            return MimeTypeMap.getSingleton().getExtensionFromMimeType(m74069h().getContentResolver().getType(uri));
        }
        String path = uri.getPath();
        Intrinsics.checkNotNull(path);
        return MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(path)).toString());
    }

    @Override // p814zf.InterfaceC23400a
    /* renamed from: d */
    public File mo74065d(Uri photoUri, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(photoUri, "photoUri");
        InputStream inputStreamOpenInputStream = m74069h().getContentResolver().openInputStream(photoUri);
        if (inputStreamOpenInputStream == null) {
            throw new IOException("Could not open input stream for a file: " + photoUri);
        }
        File file = new File(mo74062a(), z11 ? m74070i(photoUri) : m74068g(photoUri));
        file.createNewFile();
        try {
            m74067f(inputStreamOpenInputStream, file);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            return file;
        } finally {
        }
    }

    @Override // p814zf.InterfaceC23400a
    /* renamed from: e */
    public String mo74066e(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return m74069h().getContentResolver().getType(uri);
    }

    /* renamed from: f */
    public final void m74067f(InputStream inputStream, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStream, null);
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: g */
    public final String m74068g(Uri uri) {
        String str;
        String strMo74064c = mo74064c(uri);
        String strMo74063b = mo74063b();
        if (strMo74064c != null) {
            str = "." + strMo74064c;
        } else {
            str = "";
        }
        return strMo74063b + str;
    }

    /* renamed from: h */
    public Context m74069h() {
        return this.f69728a;
    }

    /* renamed from: i */
    public final String m74070i(Uri uri) {
        String strMo51822b;
        AbstractC14710a abstractC14710aM51821a = AbstractC14710a.m51821a(m74069h(), uri);
        return (abstractC14710aM51821a == null || (strMo51822b = abstractC14710aM51821a.mo51822b()) == null) ? m74068g(uri) : strMo51822b;
    }
}
