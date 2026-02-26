package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.z */
/* loaded from: classes.dex */
public final class C8713z implements FusionFunction {

    /* renamed from: a */
    public static final C8713z f26921a = new C8713z();

    /* renamed from: b */
    public static final C22840a f26922b = C22295a.f66207d.m71086p1();

    /* renamed from: c */
    public static final boolean f26923c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null) {
            return 0L;
        }
        Iterator it = list.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            Long lM60512g = AbstractC18807q.m60512g(it.next());
            jLongValue += lM60512g != null ? lM60512g.longValue() : 0L;
        }
        return Long.valueOf(jLongValue);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26923c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26922b;
    }
}
