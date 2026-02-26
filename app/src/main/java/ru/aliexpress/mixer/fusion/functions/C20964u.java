package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kw.AbstractC18807q;
import ne0.InterfaceC19448q;
import ne0.InterfaceC19449r;
import p661ux.C22296b;
import p724wx.C22840a;
import ru.aliexpress.mixer.experimental.AbstractC20907b;
import ru.aliexpress.mixer.experimental.C20906a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.u */
/* loaded from: classes3.dex */
public final class C20964u implements FusionFunction {

    /* renamed from: a */
    public static final C20964u f62212a = new C20964u();

    /* renamed from: b */
    public static final C22840a f62213b = C22296b.f66285d.m71139s();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        m67186d(args, interfaceC8554b, fusionScope);
        return Unit.INSTANCE;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return false;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public void m67186d(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        InterfaceC19448q interfaceC19448qM62380a;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        String strM60513h = objM32868b != null ? AbstractC18807q.m60513h(objM32868b) : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        String strM60513h2 = objM32868b2 != null ? AbstractC18807q.m60513h(objM32868b2) : null;
        C20906a c20906aM66953b = AbstractC20907b.m66953b(context);
        if (Intrinsics.areEqual(strM60513h, "self")) {
            interfaceC19448qM62380a = InterfaceC19448q.c.f57063a;
        } else if (Intrinsics.areEqual(strM60513h, "id") && strM60513h2 != null) {
            interfaceC19448qM62380a = InterfaceC19448q.a.m62374a(InterfaceC19448q.a.m62375b(strM60513h2));
        } else if (!Intrinsics.areEqual(strM60513h, "name") || strM60513h2 == null) {
            return;
        } else {
            interfaceC19448qM62380a = InterfaceC19448q.b.m62380a(InterfaceC19448q.b.m62381b(strM60513h2));
        }
        Object objMo32411b = context.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC19449r.class));
        if (objMo32411b == null) {
            throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.fusion.extensions.WidgetReloader");
        }
        ((InterfaceC19449r) objMo32411b).mo62386J(c20906aM66953b.m66946f().mo50957b(), interfaceC19448qM62380a);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62213b;
    }
}
