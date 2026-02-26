package i90;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;
import vd0.C22490a;

/* renamed from: i90.b */
/* loaded from: classes4.dex */
public final class C15346b extends FrameLayout {

    /* renamed from: c */
    public static final a f45407c = new a(null);

    /* renamed from: a */
    public final CircularProgressIndicator f45408a;

    /* renamed from: b */
    public final ObjectAnimator f45409b;

    /* renamed from: i90.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15346b(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        CircularProgressIndicator progressCircular = C22490a.m71776b(LayoutInflater.from(context), this).f66816b;
        Intrinsics.checkNotNullExpressionValue(progressCircular, "progressCircular");
        this.f45408a = progressCircular;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressCircular, UCCore.EVENT_PROGRESS, 0);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        this.f45409b = objectAnimatorOfInt;
    }

    private final void setAnimationDuration(InterfaceC8816f interfaceC8816f) {
        this.f45409b.setDuration(((Integer) interfaceC8816f.getValue()) != null ? r4.intValue() : 400L);
    }

    private final void setIndicatorColor(InterfaceC8816f interfaceC8816f) {
        CircularProgressIndicator circularProgressIndicator = this.f45408a;
        Long l11 = (Long) interfaceC8816f.getValue();
        circularProgressIndicator.setIndicatorColor(l11 != null ? (int) l11.longValue() : UCExtension.EXTEND_INPUT_TYPE_MASK);
    }

    private final void setProgress(InterfaceC8816f interfaceC8816f) {
        if (this.f45409b.isRunning()) {
            this.f45409b.end();
        }
        this.f45409b.setIntValues(this.f45408a.getProgress(), m53386a((Float) interfaceC8816f.getValue()));
        this.f45409b.start();
    }

    private final void setSecondaryColor(InterfaceC8816f interfaceC8816f) {
        CircularProgressIndicator circularProgressIndicator = this.f45408a;
        Long l11 = (Long) interfaceC8816f.getValue();
        circularProgressIndicator.setTrackColor(l11 != null ? (int) l11.longValue() : 0);
    }

    private final void setThickness(InterfaceC8816f interfaceC8816f) {
        int iM32805g;
        AbstractC22301e abstractC22301e = (AbstractC22301e) interfaceC8816f.getValue();
        if (abstractC22301e != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM32805g = AbstractC8661e.m32805g(abstractC22301e, context);
        } else {
            iM32805g = 0;
        }
        this.f45408a.setTrackThickness(iM32805g);
        m53392g(iM32805g);
    }

    /* renamed from: a */
    public final int m53386a(Float f11) {
        return (int) ((f11 != null ? f11.floatValue() : 0.0f) * 100);
    }

    /* renamed from: b */
    public final void m53387b(InterfaceC8816f animationDurationMillis) {
        Intrinsics.checkNotNullParameter(animationDurationMillis, "animationDurationMillis");
        if (animationDurationMillis.mo33159c()) {
            setAnimationDuration(animationDurationMillis);
        }
    }

    /* renamed from: c */
    public final void m53388c(InterfaceC8816f filledColor) {
        Intrinsics.checkNotNullParameter(filledColor, "filledColor");
        if (filledColor.mo33159c()) {
            setIndicatorColor(filledColor);
        }
    }

    /* renamed from: d */
    public final void m53389d(InterfaceC8816f progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (progress.mo33159c()) {
            setProgress(progress);
        }
    }

    /* renamed from: e */
    public final void m53390e(InterfaceC8816f unfilledColor) {
        Intrinsics.checkNotNullParameter(unfilledColor, "unfilledColor");
        if (unfilledColor.mo33159c()) {
            setSecondaryColor(unfilledColor);
        }
    }

    /* renamed from: f */
    public final void m53391f(InterfaceC8816f thickness) {
        Intrinsics.checkNotNullParameter(thickness, "thickness");
        if (thickness.mo33159c()) {
            setThickness(thickness);
        }
    }

    /* renamed from: g */
    public final void m53392g(int i11) {
        this.f45408a.setTrackCornerRadius((int) Math.floor(i11 / 2.0f));
    }
}
