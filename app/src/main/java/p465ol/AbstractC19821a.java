package p465ol;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ol.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19821a {
    /* renamed from: a */
    public static final String m64031a(Uri uri, Map params, String key) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(key, "key");
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter != null) {
            return queryParameter;
        }
        Object obj = params.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
