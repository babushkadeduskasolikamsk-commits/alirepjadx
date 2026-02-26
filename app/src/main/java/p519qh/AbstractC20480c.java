package p519qh;

import android.content.Context;
import android.content.res.Resources;
import android.webkit.MimeTypeMap;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import kotlin.p369io.TextStreamsKt;
import kotlin.text.Charsets;
import tc0.AbstractC21840a;

/* renamed from: qh.c */
/* loaded from: classes4.dex */
public abstract class AbstractC20480c {
    /* renamed from: a */
    public static final String m65481a(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilesKt.getExtension(file));
    }

    /* renamed from: b */
    public static final X509Certificate m65482b(Context context, int i11) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i11);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return AbstractC21840a.m69797a(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192)));
    }
}
