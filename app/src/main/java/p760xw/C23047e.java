package p760xw;

import android.content.Context;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.fusion.engine.utils.AbstractC8659c;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p760xw.InterfaceC23046d;

/* renamed from: xw.e */
/* loaded from: classes.dex */
public final class C23047e {

    /* renamed from: a */
    public final Context f68418a;

    public C23047e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f68418a = context;
    }

    /* renamed from: a */
    public final String m73003a(String str) {
        if (!StringsKt.startsWith$default(str, WVUtils.URL_SEPARATOR, false, 2, (Object) null)) {
            return str;
        }
        return "https:" + str;
    }

    /* renamed from: b */
    public final boolean m73004b(String str) {
        return StringsKt.startsWith$default(str, "data:image", false, 2, (Object) null);
    }

    /* renamed from: c */
    public final boolean m73005c(String str) {
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null) || StringsKt.startsWith$default(str, WVUtils.URL_SEPARATOR, false, 2, (Object) null);
    }

    /* renamed from: d */
    public final InterfaceC23046d m73006d(String str) throws IOException {
        if (str == null) {
            return null;
        }
        if (m73005c(str)) {
            return InterfaceC23046d.d.m72997a(InterfaceC23046d.d.m72998b(m73003a(str)));
        }
        if (m73004b(str)) {
            return InterfaceC23046d.b.m72985a(InterfaceC23046d.b.m72986b(str));
        }
        if (!StringsKt.isBlank(str)) {
            Integer numM32796c = AbstractC8659c.m32796c(this.f68418a, str);
            if (numM32796c != null) {
                return InterfaceC23046d.c.m72991a(InterfaceC23046d.c.m72992b(numM32796c.intValue()));
            }
            byte[] bArrM32794a = AbstractC8659c.m32794a(this.f68418a, str);
            if (bArrM32794a != null) {
                return InterfaceC23046d.a.m72979a(InterfaceC23046d.a.m72980b(bArrM32794a));
            }
        }
        return null;
    }
}
