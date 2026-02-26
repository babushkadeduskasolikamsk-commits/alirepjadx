package eg;

import ag.AbstractC0214f;
import ag.AbstractC0215g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.fusion.engine.FusionView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: eg.b */
/* loaded from: classes4.dex */
public final class C14238b implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f42059a;

    /* renamed from: b */
    public final ErrorScreenView f42060b;

    /* renamed from: c */
    public final FusionView f42061c;

    public C14238b(LinearLayout linearLayout, ErrorScreenView errorScreenView, FusionView fusionView) {
        this.f42059a = linearLayout;
        this.f42060b = errorScreenView;
        this.f42061c = fusionView;
    }

    /* renamed from: a */
    public static C14238b m50300a(View view) {
        int i11 = AbstractC0214f.f517b;
        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
        if (errorScreenView != null) {
            i11 = AbstractC0214f.f518c;
            FusionView fusionView = (FusionView) AbstractC17430b.m56959a(view, i11);
            if (fusionView != null) {
                return new C14238b((LinearLayout) view, errorScreenView, fusionView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C14238b m50301c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC0215g.f521c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m50300a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f42059a;
    }
}
