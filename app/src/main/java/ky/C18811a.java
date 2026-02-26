package ky;

import com.fusion.functions.FusionFunction;
import com.fusion.lottie.identifiers.FusionLottieAtomsIds;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p281hy.C15222a;
import p310iw.InterfaceC16873a;

/* renamed from: ky.a */
/* loaded from: classes4.dex */
public final class C18811a implements InterfaceC16873a {

    /* renamed from: b */
    public static final a f54443b = new a(null);

    /* renamed from: c */
    public static final C15222a f54444c = FusionLottieAtomsIds.f27209d.m33010d();

    /* renamed from: a */
    public InterfaceC18812b f54445a;

    /* renamed from: ky.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C18811a(InterfaceC18812b functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.f54445a = functionHandler;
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
        C15222a c15222a = f54444c;
        if (j11 == c15222a.m53072w().m68544a()) {
            this.f54445a.reset();
            return null;
        }
        if (j11 == c15222a.m53057A().m68544a()) {
            return Boolean.valueOf(this.f54445a.mo60523b());
        }
        if (j11 == c15222a.m53063n().m68544a()) {
            return Float.valueOf(this.f54445a.mo60522a());
        }
        if (j11 == c15222a.m53062m().m68544a()) {
            return Integer.valueOf(this.f54445a.mo60524c());
        }
        return null;
    }

    /* renamed from: c */
    public final void m60521c(InterfaceC18812b interfaceC18812b) {
        Intrinsics.checkNotNullParameter(interfaceC18812b, "<set-?>");
        this.f54445a = interfaceC18812b;
    }
}
