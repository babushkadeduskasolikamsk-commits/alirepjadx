package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p661ux.C22295a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class MakeArray implements FusionFunction {

    /* renamed from: a */
    public static final MakeArray f26842a = new MakeArray();

    /* renamed from: b */
    public static final C22840a f26843b = C22295a.f66207d.m71094s0();

    /* renamed from: c */
    public static final boolean f26844c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        if (args.m32874i()) {
            return null;
        }
        final List listCreateListBuilder = CollectionsKt.createListBuilder(args.m32873h());
        FusionFunction.Args.m32866d(args, fusionScope, 0, 0, new Function1<Object, Unit>() { // from class: com.fusion.functions.standard.array.MakeArray$eval$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Object obj) {
                listCreateListBuilder.add(obj);
            }
        }, 6, null);
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26844c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26843b;
    }
}
