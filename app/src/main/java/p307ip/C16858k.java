package p307ip;

import android.content.Context;
import com.aliexpress.service.utils.AbstractC8192k;
import com.taobao.android.launcher.config.Generator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p437ns.C19509a;

/* renamed from: ip.k */
/* loaded from: classes.dex */
public final class C16858k {

    /* renamed from: a */
    public static final C16858k f49262a = new C16858k();

    /* renamed from: a */
    public final Generator m55800a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strM30877d = AbstractC8192k.m30877d(context);
        if (strM30877d == null) {
            return new C16855h();
        }
        if (strM30877d.equals("ru.aliexpress.buyer")) {
            return new C16855h();
        }
        if (strM30877d.equals("ru.aliexpress.buyer:channel")) {
            return new C16848a();
        }
        if (strM30877d.equals("ru.aliexpress.buyer:leakcanary")) {
            return new C16854g();
        }
        if (StringsKt.startsWith$default(strM30877d, "ru.aliexpress.buyer:wml", false, 2, (Object) null)) {
            return new C16856i();
        }
        C19509a.f57342a.m62528a("GeneratorFactory", "get Generator for Invalid Process: " + AbstractC8192k.m30877d(context));
        return new C16855h();
    }
}
