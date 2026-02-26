package ad0;

import android.content.Context;
import com.aliexpress.aer.core.utils.C5294f;
import gd0.AbstractC14817c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19730t;

/* renamed from: ad0.c */
/* loaded from: classes6.dex */
public final class C0183c {

    /* renamed from: a */
    public final String f451a;

    /* renamed from: b */
    public final Context f452b;

    public C0183c(String url, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f451a = url;
        this.f452b = context;
    }

    /* renamed from: a */
    public final C0182b m606a() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(Boolean.valueOf(StringsKt.endsWith$default(C19730t.f58162l.m63354d(this.f451a).m63294d(), "sku.html", false, 2, (Object) null) || StringsKt.endsWith$default(this.f451a, "sku.html", false, 2, (Object) null)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            objM74317constructorimpl = Boolean.FALSE;
        }
        String str = "/mobile-layout/" + (((Boolean) objM74317constructorimpl).booleanValue() ? C5294f.m21556i().m21517b() : C5294f.m21555h().m21517b());
        String string = this.f452b.getString(AbstractC14817c.f43800a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C0182b(str, string);
    }
}
