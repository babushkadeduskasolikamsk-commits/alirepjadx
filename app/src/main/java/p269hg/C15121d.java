package p269hg;

import ag.C0211c;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.aer.core.mixer.experimental.view.AbstractC5099s0;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.fusion.FusionContext;
import eg.C14238b;
import he0.C15110a;
import kotlin.jvm.internal.Intrinsics;
import mg.C19166a;
import p598s2.C21374c;
import ru.aliexpress.mixer.experimental.MixerView;
import ru.aliexpress.mixer.experimental.components.fusion.AbstractC20911a;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* renamed from: hg.d */
/* loaded from: classes.dex */
public final class C15121d extends AbstractC20911a {
    /* renamed from: f */
    public static final void m52845f(ErrorScreenView errorScreenView, final MixerView mixerView) {
        errorScreenView.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: hg.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C15121d.m52846g(mixerView, view);
            }
        });
        errorScreenView.getSecondaryActionButton().setVisibility(8);
    }

    /* renamed from: g */
    public static final void m52846g(MixerView mixerView, View view) {
        NewMixerViewModel.m67060Q0(mixerView.getViewModel(), false, null, null, null, null, null, false, 127, null);
    }

    /* renamed from: h */
    public static final WindowInsetsCompat m52847h(View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g() + WindowInsetsCompat.Type.m7477a());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), c21374cM7460f.f63317b, view.getPaddingRight(), c21374cM7460f.f63319d);
        return new WindowInsetsCompat.C1653b(insets).m7486b(WindowInsetsCompat.Type.m7483g() + WindowInsetsCompat.Type.m7477a(), C21374c.f63315e).m7485a();
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.AbstractC20911a
    /* renamed from: c */
    public View mo52848c(ViewGroup parent, MixerView mixerView, C15110a widget) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widget, "widget");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        FusionContext fusionContextM20919b = AbstractC5099s0.m20919b(mixerView, null, 1, null);
        C14238b c14238bM50301c = C14238b.m50301c(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(c14238bM50301c, "inflate(...)");
        if (fusionContextM20919b != null) {
            c14238bM50301c.f42061c.setTestIdsGenerationEnabled(C19166a.m61459a());
            c14238bM50301c.f42061c.m32569j(C0211c.f508a.m694a(), fusionContextM20919b);
            c14238bM50301c.f42061c.setVisibility(0);
        }
        ErrorScreenView errorViewRoot = c14238bM50301c.f42060b;
        Intrinsics.checkNotNullExpressionValue(errorViewRoot, "errorViewRoot");
        m52845f(errorViewRoot, mixerView);
        ViewCompat.m7230R0(c14238bM50301c.getRoot(), new InterfaceC1706u() { // from class: hg.b
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return C15121d.m52847h(view, windowInsetsCompat);
            }
        });
        LinearLayout linearLayoutM50302b = c14238bM50301c.getRoot();
        Intrinsics.checkNotNullExpressionValue(linearLayoutM50302b, "with(...)");
        return linearLayoutM50302b;
    }
}
