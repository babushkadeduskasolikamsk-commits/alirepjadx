package p271hi;

import android.net.Uri;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hi.g */
/* loaded from: classes.dex */
public abstract class AbstractC15143g {
    /* renamed from: a */
    public static final boolean m52877a(Nav nav, String url, Map params) {
        Intrinsics.checkNotNullParameter(nav, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        for (Map.Entry entry : params.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return nav.m30750D(string);
    }
}
