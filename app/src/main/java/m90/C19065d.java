package m90;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.BizAtomTypes;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p310iw.InterfaceC16873a;
import q90.C20411i;

/* renamed from: m90.d */
/* loaded from: classes4.dex */
public final class C19065d implements InterfaceC16873a {

    /* renamed from: b */
    public static final a f55533b = new a(null);

    /* renamed from: c */
    public static final C20411i f55534c = BizAtomTypes.f43015d.m51161l();

    /* renamed from: a */
    public final InterfaceC19066e f55535a;

    /* renamed from: m90.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C19065d(InterfaceC19066e functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.f55535a = functionHandler;
    }

    @Override // p310iw.InterfaceC16873a
    /* renamed from: a */
    public Object mo51185a(long j11, FusionScope fusionScope, FusionFunction.Args args) {
        return InterfaceC16873a.a.m55867a(this, j11, fusionScope, args);
    }

    @Override // p310iw.InterfaceC16873a
    /* renamed from: b */
    public Object mo51186b(long j11, List args) {
        Intrinsics.checkNotNullParameter(args, "args");
        C20411i c20411i = f55534c;
        if (j11 == c20411i.m65336p().m68544a()) {
            this.f55535a.play();
            return null;
        }
        if (j11 != c20411i.m65335o().m68544a()) {
            return null;
        }
        this.f55535a.pause();
        return null;
    }
}
