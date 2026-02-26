package fo;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import fo.AbstractC14523e;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p252h.AbstractC14982b;

/* renamed from: fo.c */
/* loaded from: classes4.dex */
public final class C14521c implements InterfaceC14529k {

    /* renamed from: a */
    public static final a f42901a = new a(null);

    /* renamed from: b */
    public static final Set f42902b = SetsKt.setOf("https");

    /* renamed from: c */
    public static final Set f42903c = SetsKt.setOf((Object[]) new String[]{"wapi.aliexpress.ru", "aliexpress.ru", "mixer-dev.aliexpress.ru"});

    /* renamed from: d */
    public static final Set f42904d = SetsKt.setOf((Object[]) new String[]{"/shop/", "/chat/", "/bx-mixer-api/customs-form", "/store/"});

    /* renamed from: fo.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        String scheme = url.getScheme();
        String host = url.getHost();
        List<String> pathSegments = url.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(pathSegments, "/", "/", "/", 0, null, null, 56, null);
        Set set = f42904d;
        boolean z11 = false;
        if (!AbstractC14982b.m52392a(set) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (StringsKt.startsWith$default(strJoinToString$default, (String) it.next(), false, 2, (Object) null)) {
                    z11 = true;
                    break;
                }
            }
        }
        return (CollectionsKt.contains(f42902b, scheme) && CollectionsKt.contains(f42903c, host) && z11) ? AbstractC14523e.c.f42910a : AbstractC14523e.d.f42911a;
    }
}
