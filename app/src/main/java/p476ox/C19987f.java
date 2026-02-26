package p476ox;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: ox.f */
/* loaded from: classes.dex */
public final class C19987f implements FusionFunction {

    /* renamed from: a */
    public static final C19987f f58704a = new C19987f();

    /* renamed from: b */
    public static final C22840a f58705b = C22295a.f66207d.m71033V0();

    /* renamed from: c */
    public static final boolean f58706c = true;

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
        return ((number instanceof Double) || (number2 instanceof Double)) ? Double.valueOf(number.doubleValue() % number2.doubleValue()) : Integer.valueOf(number.intValue() % number2.intValue());
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f58706c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f58705b;
    }
}
