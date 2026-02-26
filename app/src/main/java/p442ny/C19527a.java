package p442ny;

import com.fusion.lottie.atom.LottieAnimationView;
import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import ky.InterfaceC18812b;
import p477oy.AbstractC19990b;

/* renamed from: ny.a */
/* loaded from: classes4.dex */
public final class C19527a implements InterfaceC18812b {

    /* renamed from: a */
    public final WeakReference f57384a;

    /* renamed from: b */
    public final LottieAnimationNode f57385b;

    public C19527a(WeakReference viewRef, LottieAnimationNode node) {
        Intrinsics.checkNotNullParameter(viewRef, "viewRef");
        Intrinsics.checkNotNullParameter(node, "node");
        this.f57384a = viewRef;
        this.f57385b = node;
    }

    @Override // ky.InterfaceC18812b
    /* renamed from: a */
    public float mo60522a() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f57384a.get();
        if (lottieAnimationView != null) {
            return lottieAnimationView.getProgress();
        }
        return 0.0f;
    }

    @Override // ky.InterfaceC18812b
    /* renamed from: b */
    public boolean mo60523b() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f57384a.get();
        if (lottieAnimationView != null) {
            return lottieAnimationView.m16604s();
        }
        return false;
    }

    @Override // ky.InterfaceC18812b
    /* renamed from: c */
    public int mo60524c() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f57384a.get();
        if (lottieAnimationView != null) {
            return lottieAnimationView.getFrame();
        }
        return 0;
    }

    @Override // ky.InterfaceC18812b
    public void reset() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f57384a.get();
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.m16597l();
        lottieAnimationView.setProgress(0.0f);
        int iM64255a = AbstractC19990b.m64255a((LottieAnimationNode.InterfaceC8797c) this.f57385b.m33031K().getValue());
        if (!Intrinsics.areEqual(this.f57385b.m33035O().getValue(), Boolean.TRUE) || iM64255a == 0) {
            return;
        }
        lottieAnimationView.m16606u();
    }
}
