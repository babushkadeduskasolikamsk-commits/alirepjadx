package p312iy;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import kotlin.text.StringsKt;
import p312iy.InterfaceC16882b;

/* renamed from: iy.c */
/* loaded from: classes4.dex */
public final class C16883c {
    /* renamed from: a */
    public final String m55889a(String str) {
        if (!StringsKt.startsWith$default(str, WVUtils.URL_SEPARATOR, false, 2, (Object) null)) {
            return str;
        }
        return "https:" + str;
    }

    /* renamed from: b */
    public final boolean m55890b(String str) {
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null) || StringsKt.startsWith$default(str, WVUtils.URL_SEPARATOR, false, 2, (Object) null);
    }

    /* renamed from: c */
    public final InterfaceC16882b m55891c(String str) {
        if (str == null) {
            return null;
        }
        if (m55890b(str)) {
            return InterfaceC16882b.b.m55883a(InterfaceC16882b.b.m55884b(m55889a(str)));
        }
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return InterfaceC16882b.a.m55877a(InterfaceC16882b.a.m55878b(str));
    }
}
