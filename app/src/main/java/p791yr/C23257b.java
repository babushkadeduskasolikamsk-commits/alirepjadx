package p791yr;

import android.content.Context;
import android.content.res.Resources;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import dk.C14059a;
import kotlin.jvm.internal.Intrinsics;
import p684vr.AbstractC22571a;

/* renamed from: yr.b */
/* loaded from: classes.dex */
public final class C23257b {

    /* renamed from: a */
    public static final C23257b f69258a = new C23257b();

    /* renamed from: a */
    public static final void m73621a(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        int iM49707d = C14059a.m49704b().m49707d("app_test_isolation_label", 0);
        if (iM49707d <= 0) {
            GdmNetConfig.m16987v().m17004R(false);
            return;
        }
        CharSequence[] textArray = context.getResources().getTextArray(AbstractC22571a.f67119a);
        Intrinsics.checkNotNullExpressionValue(textArray, "getTextArray(...)");
        if (iM49707d >= textArray.length) {
            GdmNetConfig.m16987v().m17004R(false);
            return;
        }
        GdmNetConfig.m16987v().m17004R(true);
        if (iM49707d != textArray.length - 1) {
            GdmNetConfig.m16987v().m17005S(textArray[iM49707d].toString());
        } else {
            GdmNetConfig.m16987v().m17005S(C14059a.m49704b().m49710g("app_test_isolation_label_custom", ""));
        }
    }
}
