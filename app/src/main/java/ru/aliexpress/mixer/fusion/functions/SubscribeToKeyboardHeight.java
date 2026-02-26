package ru.aliexpress.mixer.fusion.functions;

import com.fusion.C8775g;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.external.InterfaceC8679c;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import ne0.AbstractC19432a;
import org.jetbrains.annotations.NotNull;
import p661ux.C22296b;
import p724wx.C22840a;

/* loaded from: classes3.dex */
public final class SubscribeToKeyboardHeight implements FusionFunction {

    /* renamed from: a */
    public static final SubscribeToKeyboardHeight f62151a = new SubscribeToKeyboardHeight();

    /* renamed from: b */
    public static final C22840a f62152b = C22296b.f66285d.m71145y();

    /* renamed from: c */
    public static final boolean f62153c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(final FusionFunction.Args args, InterfaceC8554b context, final FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        final InterfaceC8679c interfaceC8679cM62329a = AbstractC19432a.m62329a(context);
        final String strMo32861a = interfaceC8679cM62329a.mo32861a("mixer.keyboardHeight", false, false, new Function1<JsonElement, Unit>() { // from class: ru.aliexpress.mixer.fusion.functions.SubscribeToKeyboardHeight$eval$subscription$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonElement jsonElement) {
                invoke2(jsonElement);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull JsonElement event) {
                Intrinsics.checkNotNullParameter(event, "event");
                FusionScope fusionScopeM33138b = FusionScope.f27302j.m33138b(fusionScope, event);
                FusionFunction.Args args2 = args;
                C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
                try {
                    args2.m32868b(0, fusionScopeM33138b);
                    Unit unit = Unit.INSTANCE;
                    c8775gM32936b.m32932f();
                } finally {
                    c8775gM32936b.m32930a();
                }
            }
        });
        context.mo32427s(new Function0<Unit>() { // from class: ru.aliexpress.mixer.fusion.functions.SubscribeToKeyboardHeight$eval$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                interfaceC8679cM62329a.mo32865e(strMo32861a);
            }
        });
        return strMo32861a;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62153c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62152b;
    }
}
