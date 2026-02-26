package p250gx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: gx.a */
/* loaded from: classes.dex */
public final class C14974a implements FusionFunction {

    /* renamed from: a */
    public static final C14974a f44280a = new C14974a();

    /* renamed from: b */
    public static final boolean f44281b = true;

    /* renamed from: c */
    public static final C22840a f44282c = C22295a.f66207d.m71108x();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f44281b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        byte[] bArr = objM32868b instanceof byte[] ? (byte[]) objM32868b : null;
        if (bArr == null) {
            return null;
        }
        String string = Arrays.toString(bArr);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f44282c;
    }
}
