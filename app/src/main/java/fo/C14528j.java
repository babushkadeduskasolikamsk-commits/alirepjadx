package fo;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import fo.AbstractC14523e;
import io.C16826b;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: fo.j */
/* loaded from: classes4.dex */
public final class C14528j implements InterfaceC14529k {

    /* renamed from: a */
    public static final a f42919a = new a(null);

    /* renamed from: fo.j$a */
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
        Object obj;
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        Iterator it = C16826b.f49181a.m55697b().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            String path = url.getPath();
            if (path != null) {
                if (StringsKt.endsWith$default(path, "." + str, false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
        }
        if (obj == null) {
            return AbstractC14523e.d.f42911a;
        }
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new AbstractC14523e.e("video", string);
    }
}
