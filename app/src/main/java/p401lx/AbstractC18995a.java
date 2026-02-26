package p401lx;

import com.fusion.FusionContext;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Map;
import kotlin.collections.MapsKt;
import p661ux.C22295a;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: lx.a */
/* loaded from: classes.dex */
public abstract class AbstractC18995a implements FusionFunction {

    /* renamed from: a */
    public final C22840a f55361a = C22295a.f66207d.m71024R();

    /* renamed from: b */
    public final boolean f55362b;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public final boolean mo15832b() {
        return this.f55362b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final Map m60951d(double d11, double d12, double d13, double d14) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("top", new AbstractC22301e.b.C23849b(d11));
        mapCreateMapBuilder.put("left", new AbstractC22301e.b.C23849b(d12));
        mapCreateMapBuilder.put("bottom", new AbstractC22301e.b.C23849b(d13));
        mapCreateMapBuilder.put("right", new AbstractC22301e.b.C23849b(d14));
        return MapsKt.build(mapCreateMapBuilder);
    }

    @Override // com.fusion.functions.FusionFunction
    public final C22840a getId() {
        return this.f55361a;
    }
}
