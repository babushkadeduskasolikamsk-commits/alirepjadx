package kc0;

import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19730t;
import okhttp3.C19770y;

/* renamed from: kc0.i */
/* loaded from: classes3.dex */
public final class C17738i {

    /* renamed from: a */
    public static final C17738i f52611a = new C17738i();

    /* renamed from: a */
    public final String m57741a(C19770y request, Proxy.Type proxyType) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.m63662h());
        sb2.append(' ');
        C17738i c17738i = f52611a;
        if (c17738i.m57742b(request, proxyType)) {
            sb2.append(request.m63666l());
        } else {
            sb2.append(c17738i.m57743c(request.m63666l()));
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: b */
    public final boolean m57742b(C19770y c19770y, Proxy.Type type) {
        return !c19770y.m63661g() && type == Proxy.Type.HTTP;
    }

    /* renamed from: c */
    public final String m57743c(C19730t url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strM63294d = url.m63294d();
        String strM63296f = url.m63296f();
        if (strM63296f == null) {
            return strM63294d;
        }
        return strM63294d + '?' + strM63296f;
    }
}
