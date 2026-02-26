package p356k6;

import android.net.Uri;
import coil.request.C3799k;
import coil.util.AbstractC3826j;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: k6.b */
/* loaded from: classes3.dex */
public final class C17683b implements InterfaceC17685d {
    /* renamed from: b */
    public final boolean m57609b(Uri uri) {
        String scheme;
        if (!AbstractC3826j.m16545p(uri) && ((scheme = uri.getScheme()) == null || Intrinsics.areEqual(scheme, "file"))) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (StringsKt.startsWith$default((CharSequence) path, '/', false, 2, (Object) null) && AbstractC3826j.m16536g(uri) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p356k6.InterfaceC17685d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public File mo57607a(Uri uri, C3799k c3799k) {
        if (!m57609b(uri)) {
            return null;
        }
        String path = uri.getPath();
        Intrinsics.checkNotNull(path);
        return new File(path);
    }
}
