package p710wi;

import android.net.Uri;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wi.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22760b {

    /* renamed from: a */
    public final String f67613a;

    /* renamed from: b */
    public final Map f67614b;

    /* renamed from: c */
    public final Map f67615c;

    /* renamed from: d */
    public final Gson f67616d;

    public AbstractC22760b(String templatePath, Map params, Map map) {
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f67613a = templatePath;
        this.f67614b = params;
        this.f67615c = map;
        this.f67616d = new Gson();
    }

    /* renamed from: a */
    public final String m72414a() {
        return m72415b("aliexpress://mixer/open/flow/fullscreen");
    }

    /* renamed from: b */
    public final String m72415b(String str) {
        return m72416c(str, this.f67613a, this.f67614b, this.f67615c);
    }

    /* renamed from: c */
    public final String m72416c(String str, String str2, Map map, Map map2) {
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("path", str2).appendQueryParameter("interceptors", "[\"mtop\",\"mixer\"]").appendQueryParameter("params", this.f67616d.m44593w(map));
        if (map2 != null) {
            builderAppendQueryParameter.appendQueryParameter("query", this.f67616d.m44593w(map2));
        }
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public /* synthetic */ AbstractC22760b(String str, Map map, Map map2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, (i11 & 4) != 0 ? null : map2);
    }
}
