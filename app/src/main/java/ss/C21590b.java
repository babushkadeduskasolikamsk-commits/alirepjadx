package ss;

import android.net.Uri;
import android.os.Bundle;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ss.b */
/* loaded from: classes4.dex */
public final class C21590b {

    /* renamed from: a */
    public final String f63952a;

    public C21590b(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f63952a = url;
    }

    /* renamed from: a */
    public final Bundle m69250a() {
        Uri uri = Uri.parse(this.f63952a);
        Bundle bundle = new Bundle();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            bundle.putString(str, uri.getQueryParameter(str));
        }
        return bundle;
    }
}
