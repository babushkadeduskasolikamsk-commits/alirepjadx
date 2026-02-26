package p441nx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: nx.b */
/* loaded from: classes4.dex */
public final class C19524b implements FusionFunction {

    /* renamed from: a */
    public static final C19524b f57374a = new C19524b();

    /* renamed from: b */
    public static final a f57375b = new a();

    /* renamed from: c */
    public static final C22840a f57376c = C22295a.f66207d.m71076m0();

    /* renamed from: d */
    public static final boolean f57377d = true;

    /* renamed from: nx.b$a */
    public static final class a extends AbstractList {
        @Override // kotlin.collections.AbstractList, java.util.List
        public Object get(int i11) {
            return null;
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        /* renamed from: getSize */
        public int get_size() {
            return 1;
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return f57375b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f57377d;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f57376c;
    }
}
