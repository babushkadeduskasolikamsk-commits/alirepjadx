package com.fusion.functions.standard.logic;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p690vy.AbstractC22598d;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.functions.standard.logic.b */
/* loaded from: classes.dex */
public final class C8735b implements FusionFunction {

    /* renamed from: a */
    public static final C8735b f26984a = new C8735b();

    /* renamed from: b */
    public static final C22840a f26985b = C22295a.f66207d.m70980A();

    /* renamed from: c */
    public static final boolean f26986c = true;

    /* renamed from: f */
    public static final Object m32909f(Object obj) {
        return obj instanceof String ? AbstractC22301e.f66330a.m71174a((String) obj) : obj;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM60518m;
        Object objM32868b;
        Object objM60518m2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b2 = args.m32868b(0, fusionScope);
        if (objM32868b2 == null || (objM60518m = AbstractC18807q.m60518m(objM32868b2)) == null || (objM32868b = args.m32868b(1, fusionScope)) == null || (objM60518m2 = AbstractC18807q.m60518m(objM32868b)) == null) {
            return null;
        }
        Integer numM32911e = m32911e(objM60518m, objM60518m2);
        return numM32911e == null ? m32912g(objM60518m, objM60518m2) : numM32911e;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26986c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final int m32910d(double d11, double d12) {
        if (AbstractC22598d.m72001a(d11, d12)) {
            return 0;
        }
        return Double.compare(d11, d12);
    }

    /* renamed from: e */
    public final Integer m32911e(Object obj, Object obj2) {
        Object objM32909f = m32909f(obj);
        Object objM32909f2 = m32909f(obj2);
        if ((objM32909f instanceof AbstractC22301e.b.a) && (objM32909f2 instanceof AbstractC22301e.b.a)) {
            return Integer.valueOf(m32910d(((AbstractC22301e.b.a) objM32909f).mo71177a(), ((AbstractC22301e.b.a) objM32909f2).mo71177a()));
        }
        if ((objM32909f instanceof AbstractC22301e.b.C23849b) && (objM32909f2 instanceof AbstractC22301e.b.C23849b)) {
            return Integer.valueOf(m32910d(((AbstractC22301e.b.C23849b) objM32909f).mo71177a(), ((AbstractC22301e.b.C23849b) objM32909f2).mo71177a()));
        }
        return null;
    }

    /* renamed from: g */
    public final Integer m32912g(Object obj, Object obj2) {
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((obj instanceof Double) || (obj2 instanceof Double)) ? Integer.valueOf(m32910d(((Number) obj).doubleValue(), ((Number) obj2).doubleValue())) : Integer.valueOf(Intrinsics.compare(((Number) obj).intValue(), ((Number) obj2).intValue()));
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26985b;
    }
}
