package ec;

import androidx.view.ComponentActivity;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: ec.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14219b {
    /* renamed from: b */
    public static final AbstractC0467d m50276b(ComponentActivity componentActivity, AbstractC17618a abstractC17618a, InterfaceC0464a interfaceC0464a) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AbstractC0467d abstractC0467dM1239j = componentActivity.mo1154x().m1239j(string, abstractC17618a, interfaceC0464a);
        Intrinsics.checkNotNullExpressionValue(abstractC0467dM1239j, "register(...)");
        return abstractC0467dM1239j;
    }
}
