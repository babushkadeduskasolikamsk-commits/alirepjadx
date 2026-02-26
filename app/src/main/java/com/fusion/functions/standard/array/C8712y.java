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

/* renamed from: com.fusion.functions.standard.array.y */
/* loaded from: classes.dex */
public final class C8712y implements FusionFunction {

    /* renamed from: a */
    public static final C8712y f26918a = new C8712y();

    /* renamed from: b */
    public static final C22840a f26919b = C22295a.f66207d.m71083o1();

    /* renamed from: c */
    public static final boolean f26920c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null) {
            return Double.valueOf(0.0d);
        }
        Iterator it = list.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            Double dM60511f = AbstractC18807q.m60511f(it.next());
            dDoubleValue += dM60511f != null ? dM60511f.doubleValue() : 0.0d;
        }
        return Double.valueOf(dDoubleValue);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26920c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26919b;
    }
}
