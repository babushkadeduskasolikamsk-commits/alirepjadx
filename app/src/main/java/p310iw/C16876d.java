package p310iw;

import com.fusion.functions.FusionFunction;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p310iw.InterfaceC16873a;
import p535qx.C20551o;

/* renamed from: iw.d */
/* loaded from: classes4.dex */
public final class C16876d implements InterfaceC16873a {

    /* renamed from: b */
    public static final a f49312b = new a(null);

    /* renamed from: c */
    public static final C20551o f49313c = AtomTypes.f27163d.m32987s();

    /* renamed from: a */
    public InterfaceC16877e f49314a;

    /* renamed from: iw.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C16876d(InterfaceC16877e functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.f49314a = functionHandler;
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
        C20551o c20551o = f49313c;
        if (j11 == c20551o.m65671k().m68544a()) {
            this.f49314a.mo32732a();
            return null;
        }
        if (j11 != c20551o.m65670j().m68544a()) {
            return null;
        }
        this.f49314a.mo32733b();
        return null;
    }

    /* renamed from: c */
    public final void m55873c(InterfaceC16877e interfaceC16877e) {
        Intrinsics.checkNotNullParameter(interfaceC16877e, "<set-?>");
        this.f49314a = interfaceC16877e;
    }
}
