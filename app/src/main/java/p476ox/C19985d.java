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

/* renamed from: ox.d */
/* loaded from: classes.dex */
public final class C19985d implements FusionFunction {

    /* renamed from: a */
    public static final C19985d f58698a = new C19985d();

    /* renamed from: b */
    public static final C22840a f58699b = C22295a.f66207d.m71025R0();

    /* renamed from: c */
    public static final boolean f58700c = true;

    /* renamed from: d */
    private static final Object m64249d(Object obj) {
        return obj instanceof String ? AbstractC22301e.f66330a.m71174a((String) obj) : obj;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Object objM64249d = m64249d(objM32868b);
        Object objM64249d2 = m64249d(objM32868b2);
        if ((objM64249d instanceof AbstractC22301e.b.a) && (objM64249d2 instanceof AbstractC22301e.b.a)) {
            return new AbstractC22301e.b.a(((AbstractC22301e.b.a) objM64249d).mo71177a() + ((AbstractC22301e.b.a) objM64249d2).mo71177a());
        }
        if ((objM64249d instanceof AbstractC22301e.b.C23849b) && (objM64249d2 instanceof AbstractC22301e.b.C23849b)) {
            return new AbstractC22301e.b.C23849b(((AbstractC22301e.b.C23849b) objM64249d).mo71177a() + ((AbstractC22301e.b.C23849b) objM64249d2).mo71177a());
        }
        Object objM60518m = objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null;
        Number number = objM60518m instanceof Number ? (Number) objM60518m : null;
        if (number == null) {
            return null;
        }
        Object objM60518m2 = objM32868b2 != null ? AbstractC18807q.m60518m(objM32868b2) : null;
        Number number2 = objM60518m2 instanceof Number ? (Number) objM60518m2 : null;
        if (number2 == null) {
            return null;
        }
        return ((number instanceof Double) || (number2 instanceof Double)) ? Double.valueOf(number.doubleValue() + number2.doubleValue()) : Integer.valueOf(number.intValue() + number2.intValue());
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f58700c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f58699b;
    }
}
