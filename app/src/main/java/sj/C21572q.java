package sj;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;
import p649uj.AbstractC22255g;

/* renamed from: sj.q */
/* loaded from: classes.dex */
public class C21572q extends AbstractC21559d {

    /* renamed from: P0 */
    public final Integer f63890P0;

    /* renamed from: Q0 */
    public final boolean f63891Q0;

    /* renamed from: R0 */
    public ImageView f63892R0;

    /* renamed from: S0 */
    public ImageView f63893S0;

    /* renamed from: T0 */
    public TextView f63894T0;

    /* renamed from: U0 */
    public View f63895U0;

    /* renamed from: V0 */
    public ImageView f63896V0;

    /* renamed from: W0 */
    public View f63897W0;

    /* renamed from: X0 */
    public final View.OnLayoutChangeListener f63898X0;

    /* renamed from: Y0 */
    public final Lazy f63899Y0;

    public /* synthetic */ C21572q(Integer num, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i11 & 2) != 0 ? false : z11);
    }

    /* renamed from: A5 */
    private final int m69189A5() {
        return ((Number) this.f63899Y0.getValue()).intValue();
    }

    /* renamed from: C5 */
    public static final void m69190C5(C21572q c21572q, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        ImageView imageView;
        int i19 = i14 - i12;
        if (i19 > 0 && (imageView = c21572q.f63896V0) != null) {
            AbstractC22255g.m70903c(imageView, ((float) c21572q.m69189A5()) / ((float) i19) < 2.0f);
        }
    }

    /* renamed from: D5 */
    public static final void m69191D5(C21572q c21572q, View view) {
        if (c21572q.m69166s5()) {
            return;
        }
        c21572q.m69162l5();
    }

    /* renamed from: E5 */
    public static final int m69192E5(C21572q c21572q) {
        Object systemService = c21572q.m9619r4().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
            return defaultDisplay.getHeight();
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        WindowInsets windowInsets = currentWindowMetrics.getWindowInsets();
        Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        int i11 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return bounds.height() - i11;
    }

    /* renamed from: B5 */
    public final TextView m69196B5() {
        return this.f63894T0;
    }

    /* renamed from: F5 */
    public final void m69197F5(int i11) {
        TextView textView = this.f63894T0;
        if (textView != null) {
            textView.setText(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, bundle);
        ImageView imageView = (ImageView) view.findViewById(AbstractC17782f.f52913l);
        this.f63893S0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: sj.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C21572q.m69191D5(this.f63887a, view2);
                }
            });
        }
        this.f63892R0 = (ImageView) view.findViewById(AbstractC17782f.f52911k);
        this.f63894T0 = (TextView) view.findViewById(AbstractC17782f.f52864G0);
        this.f63895U0 = view.findViewById(AbstractC17782f.f52880P);
    }

    @Override // sj.AbstractC21559d, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewMo9621s3 = super.mo9621s3(inflater, viewGroup, bundle);
        if (viewMo9621s3 == null) {
            return null;
        }
        View viewInflate = inflater.inflate(this.f63891Q0 ? AbstractC17783g.f52954g : AbstractC17783g.f52953f, viewGroup, false);
        this.f63896V0 = (ImageView) viewInflate.findViewById(AbstractC17782f.f52895c);
        View viewFindViewById = viewInflate.findViewById(AbstractC17782f.f52929t);
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        viewGroup2.addView(viewMo9621s3);
        viewGroup2.addOnLayoutChangeListener(this.f63898X0);
        this.f63897W0 = viewFindViewById;
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        View view = this.f63897W0;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.f63898X0);
        }
        this.f63897W0 = null;
        this.f63893S0 = null;
        this.f63892R0 = null;
        this.f63894T0 = null;
        this.f63896V0 = null;
        this.f63895U0 = null;
    }

    /* renamed from: x5 */
    public final ImageView m69198x5() {
        return this.f63892R0;
    }

    /* renamed from: y5 */
    public final ImageView m69199y5() {
        return this.f63893S0;
    }

    /* renamed from: z5 */
    public final View m69200z5() {
        return this.f63895U0;
    }

    public C21572q(Integer num, boolean z11) {
        super(num);
        this.f63890P0 = num;
        this.f63891Q0 = z11;
        this.f63898X0 = new View.OnLayoutChangeListener() { // from class: sj.o
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                C21572q.m69190C5(this.f63888a, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.f63899Y0 = LazyKt.lazy(new Function0() { // from class: sj.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C21572q.m69192E5(this.f63889a));
            }
        });
    }
}
