package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import ne0.AbstractC19432a;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.s */
/* loaded from: classes3.dex */
public final class C20962s implements FusionFunction {

    /* renamed from: a */
    public static final C20962s f62208a = new C20962s();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        m67182d(args, interfaceC8554b, fusionScope);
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
    public void m67182d(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Object objM60518m = objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null;
        String str = objM60518m instanceof String ? (String) objM60518m : null;
        if (str == null) {
            return;
        }
        m67185g(str);
        AbstractC19432a.m62329a(context).mo32862b(m67184f(str));
    }

    /* renamed from: e */
    public final boolean m67183e(String str) {
        return StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "https://", false, 2, (Object) null);
    }

    /* renamed from: f */
    public final String m67184f(String str) {
        if (StringsKt.startsWith$default(str, "/", false, 2, (Object) null)) {
            return str;
        }
        return "/" + str;
    }

    /* renamed from: g */
    public final void m67185g(String str) {
        if (StringsKt.isBlank(str)) {
            throw new IllegalStateException("path should be not empty");
        }
        if (m67183e(str)) {
            throw new IllegalStateException((str + " must be relative. Absolute urls are not supported").toString());
        }
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return C22296b.f66285d.m71135o();
    }
}
