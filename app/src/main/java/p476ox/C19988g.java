package p476ox;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: ox.g */
/* loaded from: classes.dex */
public final class C19988g implements FusionFunction {

    /* renamed from: a */
    public static final C19988g f58707a = new C19988g();

    /* renamed from: b */
    public static final C22840a f58708b = C22295a.f66207d.m71089q1();

    /* renamed from: c */
    public static final boolean f58709c = true;

    /* renamed from: d */
    private final AbstractC22301e.b m64250d(Object obj, Object obj2) {
        Object objM64251e = m64251e(obj);
        Object objM64251e2 = m64251e(obj2);
        boolean z11 = objM64251e instanceof AbstractC22301e.b.a;
        if (z11 && (objM64251e2 instanceof Number)) {
            return new AbstractC22301e.b.a(((AbstractC22301e.b.a) objM64251e).mo71177a() * ((Number) objM64251e2).doubleValue());
        }
        if (z11 && (objM64251e2 instanceof AbstractC22301e.b.a)) {
            return new AbstractC22301e.b.a(((AbstractC22301e.b.a) objM64251e).mo71177a() * ((AbstractC22301e.b.a) objM64251e2).mo71177a());
        }
        boolean z12 = objM64251e instanceof AbstractC22301e.b.C23849b;
        if (z12 && (objM64251e2 instanceof Number)) {
            return new AbstractC22301e.b.C23849b(((AbstractC22301e.b.C23849b) objM64251e).mo71177a() * ((Number) objM64251e2).doubleValue());
        }
        if (z12 && (objM64251e2 instanceof AbstractC22301e.b.C23849b)) {
            return new AbstractC22301e.b.C23849b(((AbstractC22301e.b.C23849b) objM64251e).mo71177a() * ((AbstractC22301e.b.C23849b) objM64251e2).mo71177a());
        }
        return null;
    }

    /* renamed from: e */
    private static final Object m64251e(Object obj) {
        return obj instanceof String ? AbstractC22301e.f66330a.m71174a((String) obj) : obj;
    }

    /* renamed from: f */
    private final Object m64252f(Object obj, Object obj2) {
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((obj instanceof Double) || (obj2 instanceof Double)) ? Double.valueOf(((Number) obj).doubleValue() * ((Number) obj2).doubleValue()) : Long.valueOf(((Number) obj).longValue() * ((Number) obj2).longValue());
        }
        return null;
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
        AbstractC22301e.b bVarM64250d = m64250d(objM60518m, objM60518m2);
        return bVarM64250d == null ? m64252f(objM60518m, objM60518m2) : bVarM64250d;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f58709c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f58708b;
    }
}
