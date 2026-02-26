package com.fusion.functions.standard.logic;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p661ux.C22295a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class IfThen implements FusionFunction {

    /* renamed from: a */
    public static final IfThen f26978a = new IfThen();

    /* renamed from: b */
    public static final C22840a f26979b = C22295a.f66207d.m71058g0();

    /* renamed from: c */
    public static final boolean f26980c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(final FusionFunction.Args args, InterfaceC8554b context, final FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(((Boolean) context.mo32421m().m60475c().m60925o(new Function0<Boolean>() { // from class: com.fusion.functions.standard.logic.IfThen$eval$condition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(AbstractC18807q.m60508c(args.m32868b(0, fusionScope)));
            }
        })).booleanValue() ? 1 : 2, fusionScope);
        if (objM32868b != null) {
            return AbstractC18807q.m60519n(objM32868b);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26980c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26979b;
    }
}
