package tn;

import android.net.Uri;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: tn.a */
/* loaded from: classes4.dex */
public final class C21905a {

    /* renamed from: a */
    public static final C21905a f65231a = new C21905a();

    /* renamed from: a */
    public final String m69957a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String strSubstring = (String) CollectionsKt.getOrNull(pathSegments, 3);
        if (strSubstring == null) {
            return null;
        }
        if (StringsKt.startsWith(strSubstring, "w-", true)) {
            strSubstring = strSubstring.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return m69959c(strSubstring);
    }

    /* renamed from: b */
    public final String m69958b(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String strSubstring = (String) CollectionsKt.getOrNull(pathSegments, 1);
        if (strSubstring == null) {
            return null;
        }
        if (StringsKt.endsWith(strSubstring, ".html", true)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else if (StringsKt.endsWith(strSubstring, ".htm", true)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return m69959c(strSubstring);
    }

    /* renamed from: c */
    public final String m69959c(String str) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (str.charAt(i12) == '-') {
                i11++;
            } else {
                if (i11 == 2) {
                    sb2.append('-');
                } else if (i11 == 1 || i11 >= 3) {
                    sb2.append(' ');
                }
                sb2.append(str.charAt(i12));
                i11 = 0;
            }
        }
        if (i11 == 2) {
            sb2.append('-');
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }
}
