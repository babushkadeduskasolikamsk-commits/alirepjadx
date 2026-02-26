package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p310iw.InterfaceC16873a;
import p661ux.C22295a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class AtomStateFunction implements FusionFunction {

    /* renamed from: a */
    public static final AtomStateFunction f26937a = new AtomStateFunction();

    /* renamed from: b */
    public static final C22840a f26938b = C22295a.f66207d.m71105w();

    /* renamed from: c */
    public static final boolean f26939c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(final FusionFunction.Args args, InterfaceC8554b context, final FusionScope fusionScope) {
        Long lM60512g;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g2 = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        if (lM60512g2 != null) {
            long jLongValue = lM60512g2.longValue();
            String strM60513h = AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
            if (strM60513h != null && (lM60512g = AbstractC18807q.m60512g(args.m32868b(2, fusionScope))) != null) {
                final long jLongValue2 = lM60512g.longValue();
                AbstractC8853p.d dVar = new AbstractC8853p.d(jLongValue, strM60513h);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                context.mo32422n(dVar, new Function1<InterfaceC16873a, Unit>() { // from class: com.fusion.functions.standard.data.AtomStateFunction$eval$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC16873a interfaceC16873a) {
                        invoke2(interfaceC16873a);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.Object] */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull InterfaceC16873a controller) {
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        objectRef.element = controller.mo51185a(jLongValue2, fusionScope, args.m32867a(3));
                    }
                });
                return objectRef.element;
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26939c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26938b;
    }
}
