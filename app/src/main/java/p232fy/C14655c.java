package p232fy;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import ax.InterfaceC3104a;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.InterfaceC3986j0;
import com.airbnb.lottie.InterfaceC3990l0;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.lottie.atom.LottieAnimationView;
import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import gy.C14976a;
import gy.C14977b;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ky.C18811a;
import p310iw.InterfaceC16873a;
import p312iy.C16883c;
import p312iy.InterfaceC16881a;
import p312iy.InterfaceC16882b;
import p442ny.C19527a;
import p477oy.AbstractC19989a;
import p477oy.AbstractC19990b;

/* renamed from: fy.c */
/* loaded from: classes.dex */
public final class C14655c extends ViewRendering implements InterfaceC3104a {

    /* renamed from: d */
    public static final C14655c f43515d = new C14655c();

    /* renamed from: fy.c$a */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43516a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f43517b;

        static {
            int[] iArr = new int[LottieAnimationNode.ResizeMode.values().length];
            try {
                iArr[LottieAnimationNode.ResizeMode.ScaleToFill.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LottieAnimationNode.ResizeMode.AspectFit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LottieAnimationNode.ResizeMode.AspectFill.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43516a = iArr;
            int[] iArr2 = new int[LottieAnimationNode.Direction.values().length];
            try {
                iArr2[LottieAnimationNode.Direction.Forward.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LottieAnimationNode.Direction.Backward.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LottieAnimationNode.Direction.AutoReverse.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f43517b = iArr2;
        }
    }

    /* renamed from: fy.c$b */
    /* loaded from: classes4.dex */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ LottieAnimationView f43518a;

        /* renamed from: b */
        public final /* synthetic */ LottieAnimationNode f43519b;

        public b(LottieAnimationView lottieAnimationView, LottieAnimationNode lottieAnimationNode) {
            this.f43518a = lottieAnimationView;
            this.f43519b = lottieAnimationNode;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.f43518a.setAnimationCancelled$lottie_runtime_release(true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (this.f43518a.getRepeatMode() == 2) {
                LottieAnimationView lottieAnimationView = this.f43518a;
                Float f11 = (Float) this.f43519b.m33023C().getValue();
                lottieAnimationView.setSpeed(f11 != null ? f11.floatValue() : 1.0f);
            }
            if (this.f43518a.getAnimationCancelled()) {
                this.f43519b.m33022B(false);
                this.f43518a.setAnimationEnded$lottie_runtime_release(false);
            } else {
                this.f43519b.m33022B(true);
                this.f43518a.setAnimationEnded$lottie_runtime_release(true);
            }
            this.f43518a.setAnimationCancelled$lottie_runtime_release(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* renamed from: U */
    public static final void m51631U(LottieAnimationView this_loadAnimation, InterfaceC8816f errorPlaceholder, InterfaceC8816f errorPlaceholderTintColor, Throwable th2) {
        Intrinsics.checkNotNullParameter(this_loadAnimation, "$this_loadAnimation");
        Intrinsics.checkNotNullParameter(errorPlaceholder, "$errorPlaceholder");
        Intrinsics.checkNotNullParameter(errorPlaceholderTintColor, "$errorPlaceholderTintColor");
        this_loadAnimation.setShowErrorView(true);
        AbstractC19989a.m64253a(this_loadAnimation, (LottieAnimationNode.AbstractC8796b) errorPlaceholder.getValue(), (Long) errorPlaceholderTintColor.getValue());
    }

    /* renamed from: c0 */
    public static final void m51632c0(LottieAnimationView this_setCompositionLoadedListener, C3983i c3983i) {
        Intrinsics.checkNotNullParameter(this_setCompositionLoadedListener, "$this_setCompositionLoadedListener");
        this_setCompositionLoadedListener.setSourceLoaded$lottie_runtime_release(true);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public C18811a mo14461a(LottieAnimationView view, LottieAnimationNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C18811a(m51634S(view, node));
    }

    /* renamed from: S */
    public final C19527a m51634S(LottieAnimationView lottieAnimationView, LottieAnimationNode lottieAnimationNode) {
        return new C19527a(new WeakReference(lottieAnimationView), lottieAnimationNode);
    }

    /* renamed from: T */
    public final void m51635T(final LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2, InterfaceC8816f interfaceC8816f3, final InterfaceC8816f interfaceC8816f4, final InterfaceC8816f interfaceC8816f5) {
        int i11 = 0;
        boolean z11 = true;
        InterfaceC8816f[] interfaceC8816fArr = {interfaceC8816f2, interfaceC8816f3, interfaceC8816f4, interfaceC8816f5};
        InterfaceC16882b interfaceC16882bM55891c = new C16883c().m55891c((String) interfaceC8816f.getValue());
        if (!(interfaceC16882bM55891c instanceof InterfaceC16882b.b) && interfaceC16882bM55891c != null) {
            z11 = false;
        }
        while (true) {
            if (i11 >= 4) {
                break;
            }
            if (!interfaceC8816fArr[i11].mo33159c()) {
                i11++;
            } else if (z11) {
                if (!lottieAnimationView.getSourceLoaded() && !lottieAnimationView.getShowErrorView()) {
                    AbstractC19989a.m64253a(lottieAnimationView, (LottieAnimationNode.AbstractC8796b) interfaceC8816f2.getValue(), (Long) interfaceC8816f3.getValue());
                }
                if (lottieAnimationView.getShowErrorView()) {
                    AbstractC19989a.m64253a(lottieAnimationView, (LottieAnimationNode.AbstractC8796b) interfaceC8816f4.getValue(), (Long) interfaceC8816f5.getValue());
                } else {
                    lottieAnimationView.setFailureListener(new InterfaceC3986j0() { // from class: fy.a
                        @Override // com.airbnb.lottie.InterfaceC3986j0
                        public final void onResult(Object obj) {
                            C14655c.m51631U(lottieAnimationView, interfaceC8816f4, interfaceC8816f5, (Throwable) obj);
                        }
                    });
                }
            }
        }
        if (interfaceC8816f.mo33159c()) {
            InterfaceC16881a.f49319a.mo55876a((String) interfaceC8816f.getValue(), lottieAnimationView, (LottieAnimationNode.AbstractC8796b) interfaceC8816f2.getValue(), (Long) interfaceC8816f3.getValue(), (LottieAnimationNode.AbstractC8796b) interfaceC8816f4.getValue(), (Long) interfaceC8816f5.getValue());
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public LottieAnimationView mo22295B(FusionView fusionView, LottieAnimationNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context, null, 0, 6, null);
        Context context2 = lottieAnimationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        lottieAnimationView.setFontAssetDelegate(new C14976a(context2));
        lottieAnimationView.setTextDelegate(new C14977b(lottieAnimationView, MapsKt.emptyMap()));
        return lottieAnimationView;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public C18811a mo14463c(LottieAnimationView view, LottieAnimationNode node, C18811a state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(state, "state");
        state.m60521c(f43515d.m51634S(view, node));
        return state;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public C18811a mo14464d(LottieAnimationView lottieAnimationView, C18811a c18811a) {
        return (C18811a) InterfaceC3104a.a.m14466b(this, lottieAnimationView, c18811a);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void mo14462b(LottieAnimationView lottieAnimationView, LottieAnimationNode lottieAnimationNode, C18811a c18811a) {
        InterfaceC3104a.a.m14467c(this, lottieAnimationView, lottieAnimationNode, c18811a);
    }

    /* renamed from: Z */
    public final void m51640Z(LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2, InterfaceC8816f interfaceC8816f3, InterfaceC8816f interfaceC8816f4, InterfaceC8816f interfaceC8816f5, InterfaceC8816f interfaceC8816f6) {
        Boolean bool = (Boolean) interfaceC8816f.getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        LottieAnimationNode.Direction direction = (LottieAnimationNode.Direction) interfaceC8816f3.getValue();
        if (direction == null) {
            direction = LottieAnimationNode.Direction.Forward;
        }
        LottieAnimationNode.Direction direction2 = direction;
        boolean zMo33159c = interfaceC8816f3.mo33159c();
        int iM64255a = AbstractC19990b.m64255a((LottieAnimationNode.InterfaceC8797c) interfaceC8816f4.getValue());
        m51645f0(lottieAnimationView, iM64255a, interfaceC8816f4.mo33159c(), direction2, zMo33159c);
        m51644e0(lottieAnimationView, interfaceC8816f5);
        m51643d0(lottieAnimationView, interfaceC8816f6);
        m51647h0(lottieAnimationView, interfaceC8816f2, direction2, zMo33159c);
        if (interfaceC8816f.mo33159c()) {
            if (zBooleanValue) {
                if (!lottieAnimationView.getAnimationEnded() && iM64255a != 0) {
                    if (lottieAnimationView.getAnimationPaused()) {
                        lottieAnimationView.m16609x();
                    } else {
                        lottieAnimationView.m16606u();
                    }
                    lottieAnimationView.setAnimationPaused$lottie_runtime_release(false);
                }
            } else if (!lottieAnimationView.getRestartNeeded()) {
                if (lottieAnimationView.m16604s()) {
                    lottieAnimationView.setAnimationPaused$lottie_runtime_release(true);
                }
                lottieAnimationView.m16605t();
            }
        } else if (zBooleanValue && lottieAnimationView.getRestartNeeded() && iM64255a != 0) {
            lottieAnimationView.m16606u();
        }
        lottieAnimationView.setRestartNeeded$lottie_runtime_release(false);
    }

    /* renamed from: a0 */
    public final void m51641a0(LottieAnimationView lottieAnimationView, LottieAnimationNode lottieAnimationNode) {
        Animator.AnimatorListener animatorListener = lottieAnimationView.getAnimatorListener();
        if (animatorListener != null) {
            lottieAnimationView.m16607v(animatorListener);
        }
        lottieAnimationView.setAnimatorListener$lottie_runtime_release(new b(lottieAnimationView, lottieAnimationNode));
        lottieAnimationView.m16594i(lottieAnimationView.getAnimatorListener());
    }

    /* renamed from: b0 */
    public final void m51642b0(final LottieAnimationView lottieAnimationView) {
        InterfaceC3990l0 interfaceC3990l0 = new InterfaceC3990l0() { // from class: fy.b
            @Override // com.airbnb.lottie.InterfaceC3990l0
            /* renamed from: a */
            public final void mo16714a(C3983i c3983i) {
                C14655c.m51632c0(lottieAnimationView, c3983i);
            }
        };
        InterfaceC3990l0 onCompositionLoadedListener = lottieAnimationView.getOnCompositionLoadedListener();
        if (onCompositionLoadedListener != null) {
            lottieAnimationView.m16608w(onCompositionLoadedListener);
        }
        lottieAnimationView.setOnCompositionLoadedListener$lottie_runtime_release(interfaceC3990l0);
        lottieAnimationView.m16595j(interfaceC3990l0);
    }

    /* renamed from: d0 */
    public final void m51643d0(LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f) {
        Object dVar = (LottieAnimationNode.InterfaceC8795a) interfaceC8816f.getValue();
        if (dVar == null) {
            dVar = new LottieAnimationNode.InterfaceC8795a.d(1.0d);
        }
        if (interfaceC8816f.mo33159c()) {
            if (!lottieAnimationView.getRestartNeeded()) {
                lottieAnimationView.m16597l();
                lottieAnimationView.setProgress(0.0f);
                lottieAnimationView.setRestartNeeded$lottie_runtime_release(true);
            }
            if (dVar instanceof LottieAnimationNode.InterfaceC8795a.d) {
                lottieAnimationView.setMaxProgress((float) ((LottieAnimationNode.InterfaceC8795a.d) dVar).m33046a());
            } else if (dVar instanceof LottieAnimationNode.InterfaceC8795a.b) {
                lottieAnimationView.setMaxFrame(((LottieAnimationNode.InterfaceC8795a.b) dVar).m33044a());
            } else if (dVar instanceof LottieAnimationNode.InterfaceC8795a.c) {
                lottieAnimationView.setMaxFrame(((LottieAnimationNode.InterfaceC8795a.c) dVar).m33045a());
            }
        }
    }

    /* renamed from: e0 */
    public final void m51644e0(LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f) {
        Object dVar = (LottieAnimationNode.InterfaceC8795a) interfaceC8816f.getValue();
        if (dVar == null) {
            dVar = new LottieAnimationNode.InterfaceC8795a.d(0.0d);
        }
        if (interfaceC8816f.mo33159c()) {
            if (!lottieAnimationView.getRestartNeeded()) {
                lottieAnimationView.m16597l();
                lottieAnimationView.setProgress(0.0f);
                lottieAnimationView.setRestartNeeded$lottie_runtime_release(true);
            }
            if (dVar instanceof LottieAnimationNode.InterfaceC8795a.d) {
                lottieAnimationView.setMinProgress((float) ((LottieAnimationNode.InterfaceC8795a.d) dVar).m33046a());
            } else if (dVar instanceof LottieAnimationNode.InterfaceC8795a.b) {
                lottieAnimationView.setMinFrame(((LottieAnimationNode.InterfaceC8795a.b) dVar).m33044a());
            } else if (dVar instanceof LottieAnimationNode.InterfaceC8795a.c) {
                lottieAnimationView.setMinFrame(((LottieAnimationNode.InterfaceC8795a.c) dVar).m33045a());
            }
        }
    }

    /* renamed from: f0 */
    public final void m51645f0(LottieAnimationView lottieAnimationView, int i11, boolean z11, LottieAnimationNode.Direction direction, boolean z12) {
        if (z11 && !lottieAnimationView.getRestartNeeded()) {
            lottieAnimationView.m16597l();
            lottieAnimationView.setProgress(0.0f);
            lottieAnimationView.setRestartNeeded$lottie_runtime_release(true);
        }
        if ((z11 || z12) && i11 != 0) {
            int i12 = a.f43517b[direction.ordinal()];
            int i13 = -1;
            if (i12 == 1 || i12 == 2) {
                if (i11 != -1) {
                    i13 = i11 - 1;
                }
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (i11 != -1) {
                    i11 *= 2;
                    i13 = i11 - 1;
                }
            }
            lottieAnimationView.setRepeatCount(i13);
        }
    }

    /* renamed from: g0 */
    public final void m51646g0(LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            LottieAnimationNode.ResizeMode resizeMode = (LottieAnimationNode.ResizeMode) interfaceC8816f.getValue();
            int i11 = resizeMode == null ? -1 : a.f43516a[resizeMode.ordinal()];
            ImageView.ScaleType scaleType = i11 != 1 ? (i11 == 2 || i11 != 3) ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_XY;
            lottieAnimationView.setScaleType(scaleType);
        }
    }

    /* renamed from: h0 */
    public final void m51647h0(LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f, LottieAnimationNode.Direction direction, boolean z11) {
        Float f11 = (Float) interfaceC8816f.getValue();
        float fFloatValue = f11 != null ? f11.floatValue() : 1.0f;
        if (interfaceC8816f.mo33159c() || z11) {
            int i11 = a.f43517b[direction.ordinal()];
            if (i11 == 1) {
                lottieAnimationView.setRepeatMode(1);
                lottieAnimationView.setSpeed(fFloatValue);
            } else if (i11 == 2) {
                lottieAnimationView.setRepeatMode(1);
                lottieAnimationView.setSpeed(-fFloatValue);
            } else {
                if (i11 != 3) {
                    return;
                }
                lottieAnimationView.setRepeatMode(2);
                lottieAnimationView.setSpeed(fFloatValue);
            }
        }
    }

    /* renamed from: i0 */
    public final void m51648i0(LottieAnimationView lottieAnimationView, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            Map mapEmptyMap = (Map) interfaceC8816f.getValue();
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            lottieAnimationView.setTextDelegate(new C14977b(lottieAnimationView, mapEmptyMap));
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void mo32580V(LottieAnimationView view, LottieAnimationNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        if (!node.m33374z()) {
            InterfaceC16873a interfaceC16873aM33357e = node.m33357e();
            InterfaceC16873a interfaceC16873aMo14463c = interfaceC16873aM33357e instanceof C18811a ? mo14463c(view, node, interfaceC16873aM33357e) : mo14461a(view, node);
            node.m33354a(interfaceC16873aMo14463c);
            if (!view.isAttachedToWindow()) {
                if (ViewCompat.m7254c0(view)) {
                    mo14462b(view, node, interfaceC16873aMo14463c);
                } else {
                    view.addOnAttachStateChangeListener(new c(view, this, view, node, interfaceC16873aMo14463c));
                }
            }
        }
        view.setClipToOutline(true);
        view.setCropToPadding(true);
        m51646g0(view, node.m33032L());
        m51641a0(view, node);
        m51642b0(view);
        m51648i0(view, node.m33034N());
        m51635T(view, node.m33033M(), node.m33029I(), node.m33030J(), node.m33025E(), node.m33026F());
        m51640Z(view, node.m33035O(), node.m33023C(), node.m33024D(), node.m33031K(), node.m33028H(), node.m33027G());
    }

    /* renamed from: fy.c$c */
    /* loaded from: classes4.dex */
    public static final class c implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f43520a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3104a f43521b;

        /* renamed from: c */
        public final /* synthetic */ View f43522c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC8853p f43523d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC16873a f43524e;

        public c(View view, InterfaceC3104a interfaceC3104a, View view2, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a) {
            this.f43520a = view;
            this.f43521b = interfaceC3104a;
            this.f43522c = view2;
            this.f43523d = abstractC8853p;
            this.f43524e = interfaceC16873a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f43520a.removeOnAttachStateChangeListener(this);
            this.f43521b.mo14462b(this.f43522c, this.f43523d, this.f43524e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
