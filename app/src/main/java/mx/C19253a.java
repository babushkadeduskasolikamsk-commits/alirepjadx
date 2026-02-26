package mx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: mx.a */
/* loaded from: classes.dex */
public final class C19253a implements FusionFunction {

    /* renamed from: a */
    public static final C19253a f56397a = new C19253a();

    /* renamed from: b */
    public static final C22840a f56398b = C22295a.f66207d.m71003H1();

    /* renamed from: c */
    public static final boolean f56399c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32876a(this, args, interfaceC8554b, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f56399c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Boolean mo15833c(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.valueOf(AbstractC19254b.m61807a());
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f56398b;
    }
}
