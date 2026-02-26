package p736x8;

import android.net.Uri;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: x8.f */
/* loaded from: classes.dex */
public final class C22936f {

    /* renamed from: a */
    public static final C22936f f67903a = new C22936f();

    /* renamed from: a */
    public final boolean m72748a(Uri uri, Function2 categoryAction, Function1 hitsAction) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(categoryAction, "categoryAction");
        Intrinsics.checkNotNullParameter(hitsAction, "hitsAction");
        return m72750c(uri) ? ((Boolean) categoryAction.invoke("hitsDeeplink", CollectionsKt.listOf("category"))).booleanValue() : ((Boolean) hitsAction.invoke("hitsDeeplink")).booleanValue();
    }

    /* renamed from: b */
    public final boolean m72749b(Uri... uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        for (Uri uri : uris) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments), "hits")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m72750c(Uri... uriArr) {
        for (Uri uri : uriArr) {
            if (uri.getPathSegments().contains("category")) {
                return true;
            }
        }
        return false;
    }
}
