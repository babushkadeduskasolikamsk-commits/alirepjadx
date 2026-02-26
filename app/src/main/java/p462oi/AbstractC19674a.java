package p462oi;

import android.net.Uri;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: oi.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19674a {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final Uri m62811a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            String strRemoveSuffix = StringsKt.removeSuffix(uri.getScheme() + "://" + uri.getHost() + uri.getPath(), (CharSequence) "/");
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!StringsKt.startsWith$default(string, strRemoveSuffix, false, 2, (Object) null)) {
                return uri;
            }
            Uri uri2 = Uri.parse(strRemoveSuffix);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            return uri2;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) == null) {
                uri = objM74317constructorimpl;
            }
            return uri;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final String m62812b(String str) {
        String strM74317constructorimpl;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            strM74317constructorimpl = Result.m74317constructorimpl(m62811a(Uri.parse(str)).toString());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            strM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(strM74317constructorimpl) == null) {
            str = strM74317constructorimpl;
        }
        return str;
    }
}
