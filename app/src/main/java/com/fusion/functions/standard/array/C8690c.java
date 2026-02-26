package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.c */
/* loaded from: classes.dex */
public final class C8690c implements FusionFunction {

    /* renamed from: a */
    public static final C8690c f26854a = new C8690c();

    /* renamed from: b */
    public static final C22840a f26855b = C22295a.f66207d.m71063i();

    /* renamed from: c */
    public static final boolean f26856c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = 0;
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder(list.size());
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Object objM32868b = args.m32868b(1, FusionScope.f27302j.m33137a(fusionScope, i11, obj));
            List list2 = objM32868b instanceof List ? (List) objM32868b : null;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    listCreateListBuilder.add(it.next());
                }
            }
            i11 = i12;
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26856c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26855b;
    }
}
