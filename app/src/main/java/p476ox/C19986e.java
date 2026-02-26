package p476ox;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: ox.e */
/* loaded from: classes.dex */
public final class C19986e implements FusionFunction {

    /* renamed from: a */
    public static final C19986e f58701a = new C19986e();

    /* renamed from: b */
    public static final C22840a f58702b = C22295a.f66207d.m71027S0();

    /* renamed from: c */
    public static final boolean f58703c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Object objM60518m = objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null;
        Number number = objM60518m instanceof Number ? (Number) objM60518m : null;
        if (number == null) {
            return null;
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Object objM60518m2 = objM32868b2 != null ? AbstractC18807q.m60518m(objM32868b2) : null;
        Number number2 = objM60518m2 instanceof Number ? (Number) objM60518m2 : null;
        if (number2 == null) {
            return null;
        }
        return Double.valueOf(Math.pow(number.doubleValue(), number2.doubleValue()));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f58703c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f58702b;
    }
}
