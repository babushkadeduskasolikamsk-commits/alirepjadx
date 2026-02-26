package p137cp;

import android.content.Context;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5030e;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5064t;
import com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.C5044b;
import com.aliexpress.android.aerPaymentService.fusionFunctions.C7647a;
import com.aliexpress.android.aerPaymentService.fusionFunctions.C7650d;
import com.aliexpress.android.aerPaymentService.fusionFunctions.C7651e;
import com.aliexpress.app.init.fusion.function.C7704a;
import com.aliexpress.app.init.fusion.function.C7705b;
import com.aliexpress.app.init.fusion.function.C7706c;
import com.aliexpress.app.init.fusion.function.C7707d;
import com.aliexpress.app.init.fusion.function.C7708e;
import com.aliexpress.app.init.fusion.function.C7709f;
import com.aliexpress.app.init.fusion.function.C7710g;
import com.aliexpress.app.init.fusion.function.C7711h;
import com.aliexpress.app.init.fusion.function.C7712i;
import com.aliexpress.app.init.fusion.function.C7713j;
import com.aliexpress.app.init.fusion.function.C7714k;
import com.aliexpress.app.init.fusion.function.GetCurrentDateFunction;
import com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.service.app.AbstractC8160a;
import com.fusion.functions.C8687f;
import com.fusion.functions.InterfaceC8684c;
import gp.C14941a;
import ir.C16861a;
import ir.C16862b;
import ir.C16863c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p162dp.C14073a;
import p195ep.C14285a;
import p223fp.C14532a;
import p275hp.C15187a;
import p275hp.C15188b;
import p275hp.C15189c;
import p275hp.C15191e;
import p275hp.C15192f;
import p682vp.C22568b;
import p717wp.C22813a;
import p717wp.C22814b;
import p753xp.C23026a;
import p811zc.C23389d;
import p811zc.C23390e;

/* renamed from: cp.a */
/* loaded from: classes.dex */
public final class C13829a {

    /* renamed from: a */
    public static final C13829a f41131a = new C13829a();

    /* renamed from: a */
    public static final void m49052a() {
        C8687f c8687f = C8687f.f26840b;
        c8687f.mo32891c(CollectionsKt.listOf((Object[]) new InterfaceC8684c[]{new C7713j(), new C7712i(), new C7704a(), new C7714k(), new C7707d(), new C7711h(), new MultipartRequestFusionFunction(), new C5030e(null, 1, null), new C7709f(), new C7708e(), new C7705b(), new C7710g(), new C14941a(C4886a.f17396a)}));
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        C15192f c15192f = new C15192f(contextM30717b);
        Context contextM30717b2 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b2, "getContext(...)");
        C15191e c15191e = new C15191e(contextM30717b2);
        Context contextM30717b3 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b3, "getContext(...)");
        C15189c c15189c = new C15189c(contextM30717b3);
        Context contextM30717b4 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b4, "getContext(...)");
        C15188b c15188b = new C15188b(contextM30717b4);
        Context contextM30717b5 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b5, "getContext(...)");
        c8687f.mo32891c(CollectionsKt.listOf((Object[]) new InterfaceC8684c[]{c15192f, c15191e, c15189c, c15188b, new C15187a(contextM30717b5)}));
        C16861a c16861a = new C16861a();
        C16862b c16862b = new C16862b(C7940a.f24493a);
        C16863c c16863c = new C16863c();
        C14532a c14532a = new C14532a();
        C22568b c22568b = C22568b.f67111a;
        C22813a c22813a = new C22813a(c22568b);
        C22814b c22814b = new C22814b(new C23026a(c22568b));
        Context contextM30717b6 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b6, "getContext(...)");
        C5044b c5044b = new C5044b(contextM30717b6);
        GetCurrentDateFunction getCurrentDateFunction = new GetCurrentDateFunction();
        C7647a c7647a = new C7647a();
        C7650d c7650d = new C7650d();
        Context contextM30717b7 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b7, "getContext(...)");
        c8687f.mo32891c(CollectionsKt.listOf((Object[]) new InterfaceC8684c[]{c16861a, c16862b, c16863c, c14532a, c22813a, c22814b, c5044b, getCurrentDateFunction, C14285a.f42202a, c7647a, c7650d, new C7651e(contextM30717b7), new C14073a(), new C7706c(), new C5064t(), new C23390e(C23389d.f69684a.m74027j())}));
    }
}
