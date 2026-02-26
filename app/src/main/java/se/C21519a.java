package se;

import android.content.Context;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;

/* renamed from: se.a */
/* loaded from: classes.dex */
public final class C21519a extends AbstractC21523e {

    /* renamed from: d */
    public static final C21519a f63778d = new C21519a();

    /* JADX WARN: Illegal instructions before constructor call */
    public C21519a() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        super(contextM30717b, "deeplink_store");
    }

    @Override // se.AbstractC21523e
    /* renamed from: h */
    public boolean mo20540h() {
        return C17759a.m57846i0();
    }

    /* renamed from: m */
    public final String m69054m(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("deeplink_id");
        return string != null ? f63778d.m69067f(string) : bundle.getString(Constants.DEEPLINK);
    }

    /* renamed from: n */
    public final void m69055n(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String strM69069j = m69069j(str);
        if (strM69069j != null) {
            bundle.putString("deeplink_id", strM69069j);
        } else {
            bundle.putString(Constants.DEEPLINK, str);
        }
    }
}
