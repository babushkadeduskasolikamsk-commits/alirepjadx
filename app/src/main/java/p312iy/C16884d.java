package p312iy;

import com.fusion.lottie.atom.LottieAnimationView;
import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import kotlin.jvm.internal.Intrinsics;
import p312iy.InterfaceC16882b;
import p477oy.AbstractC19989a;

/* renamed from: iy.d */
/* loaded from: classes4.dex */
public final class C16884d implements InterfaceC16881a {

    /* renamed from: b */
    public static final C16884d f49324b = new C16884d();

    @Override // p312iy.InterfaceC16881a
    /* renamed from: a */
    public boolean mo55876a(String str, LottieAnimationView into, LottieAnimationNode.AbstractC8796b abstractC8796b, Long l11, LottieAnimationNode.AbstractC8796b abstractC8796b2, Long l12) {
        Intrinsics.checkNotNullParameter(into, "into");
        InterfaceC16882b interfaceC16882bM55891c = new C16883c().m55891c(str);
        into.setShowErrorView(false);
        boolean z11 = interfaceC16882bM55891c instanceof InterfaceC16882b.b;
        if (z11 || interfaceC16882bM55891c == null) {
            AbstractC19989a.m64253a(into, abstractC8796b, l11);
        }
        if (interfaceC16882bM55891c instanceof InterfaceC16882b.a) {
            into.setAnimation(((InterfaceC16882b.a) interfaceC16882bM55891c).m55882f());
            return true;
        }
        if (!z11) {
            return true;
        }
        into.setSourceLoaded$lottie_runtime_release(false);
        into.setAnimationFromUrl(((InterfaceC16882b.b) interfaceC16882bM55891c).m55888f());
        return true;
    }
}
