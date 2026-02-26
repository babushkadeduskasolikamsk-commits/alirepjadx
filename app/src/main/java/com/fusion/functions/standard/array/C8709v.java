package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.C18804n;
import kw.InterfaceC18805o;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.v */
/* loaded from: classes.dex */
public final class C8709v implements FusionFunction {

    /* renamed from: a */
    public static final C8709v f26909a = new C8709v();

    /* renamed from: b */
    public static final C22840a f26910b = C22295a.f66207d.m71115z0();

    /* renamed from: c */
    public static final boolean f26911c = false;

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
            listCreateListBuilder.add(args.m32868b(1, FusionScope.f27302j.m33137a(fusionScope, i11, obj)));
            i11 = i12;
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        return list instanceof InterfaceC18805o ? new C18804n((InterfaceC18805o) list, listBuild) : listBuild;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26911c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26910b;
    }
}
