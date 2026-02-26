package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.C8682a;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p690vy.AbstractC22595a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.data.a */
/* loaded from: classes.dex */
public final class C8719a implements FusionFunction {

    /* renamed from: a */
    public static final C8719a f26943a = new C8719a();

    /* renamed from: b */
    public static final C22840a f26944b = C22295a.f66207d.m71048d();

    /* renamed from: c */
    public static final boolean f26945c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        C8682a c8682a;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        List list = objM32868b instanceof List ? (List) objM32868b : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        List list2 = objM32868b2 instanceof List ? (List) objM32868b2 : null;
        Object objM32868b3 = args.m32868b(2, fusionScope);
        List list3 = objM32868b3 instanceof List ? (List) objM32868b3 : null;
        List listM71995a = AbstractC22595a.m71995a(args, fusionScope, 3);
        if (listM71995a == null) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder(m32906d(list) + m32906d(list2) + m32906d(list3));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listCreateListBuilder.add(it.next());
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                listCreateListBuilder.add(it2.next());
            }
        }
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                listCreateListBuilder.add(it3.next());
            }
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        C8682a c8682a2 = (list == null || !(list.isEmpty() ^ true)) ? null : new C8682a(0, list.size());
        if (list3 == null || !(!list3.isEmpty())) {
            c8682a = null;
        } else {
            c8682a = new C8682a((list != null ? list.size() : 0) + (list2 != null ? list2.size() : 0), list3.size());
        }
        if (context.mo32421m().m60475c().m60920j(context, listM71995a, listBuild, CollectionsKt.listOfNotNull((Object[]) new C8682a[]{c8682a2, c8682a}))) {
            context.mo32410a();
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26945c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final int m32906d(List list) {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26944b;
    }
}
