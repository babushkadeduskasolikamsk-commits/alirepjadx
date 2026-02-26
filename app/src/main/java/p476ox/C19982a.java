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

/* renamed from: ox.a */
/* loaded from: classes.dex */
public final class C19982a implements FusionFunction {

    /* renamed from: a */
    public static final C19982a f58691a = new C19982a();

    /* renamed from: b */
    public static final C22840a f58692b = C22295a.f66207d.m71001H();

    /* renamed from: c */
    public static final boolean f58693c = true;

    /* renamed from: e */
    private static final Object m64244e(Object obj) {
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
        AbstractC22301e.b bVarM64245d = m64245d(objM60518m, objM60518m2);
        return bVarM64245d == null ? m64246f(objM60518m, objM60518m2) : bVarM64245d;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f58693c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final AbstractC22301e.b m64245d(Object obj, Object obj2) {
        Object objM64244e = m64244e(obj);
        Object objM64244e2 = m64244e(obj2);
        boolean z11 = objM64244e instanceof AbstractC22301e.b.a;
        if (z11 && (objM64244e2 instanceof Number)) {
            return new AbstractC22301e.b.a(((AbstractC22301e.b.a) objM64244e).mo71177a() / ((Number) objM64244e2).doubleValue());
        }
        if (z11 && (objM64244e2 instanceof AbstractC22301e.b.a)) {
            return new AbstractC22301e.b.a(((AbstractC22301e.b.a) objM64244e).mo71177a() / ((AbstractC22301e.b.a) objM64244e2).mo71177a());
        }
        boolean z12 = objM64244e instanceof AbstractC22301e.b.C23849b;
        if (z12 && (objM64244e2 instanceof Number)) {
            return new AbstractC22301e.b.C23849b(((AbstractC22301e.b.C23849b) objM64244e).mo71177a() / ((Number) objM64244e2).doubleValue());
        }
        if (z12 && (objM64244e2 instanceof AbstractC22301e.b.C23849b)) {
            return new AbstractC22301e.b.C23849b(((AbstractC22301e.b.C23849b) objM64244e).mo71177a() / ((AbstractC22301e.b.C23849b) objM64244e2).mo71177a());
        }
        return null;
    }

    /* renamed from: f */
    public final Object m64246f(Object obj, Object obj2) {
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((obj instanceof Double) || (obj2 instanceof Double)) ? Double.valueOf(((Number) obj).doubleValue() / ((Number) obj2).doubleValue()) : Integer.valueOf(((Number) obj).intValue() / ((Number) obj2).intValue());
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f58692b;
    }
}
