package p271hi;

import android.webkit.MimeTypeMap;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: hi.d */
/* loaded from: classes4.dex */
public abstract class AbstractC15140d {
    /* renamed from: a */
    public static final boolean m52872a(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(file.getName()));
        return Intrinsics.areEqual(mimeTypeFromExtension != null ? StringsKt.substringBefore$default(mimeTypeFromExtension, '/', (String) null, 2, (Object) null) : null, "image");
    }
}
