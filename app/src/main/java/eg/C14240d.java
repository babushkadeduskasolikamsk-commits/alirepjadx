package eg;

import ag.AbstractC0214f;
import ag.AbstractC0215g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.fusion.engine.FusionView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: eg.d */
/* loaded from: classes.dex */
public final class C14240d implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f42064a;

    /* renamed from: b */
    public final FusionView f42065b;

    public C14240d(LinearLayout linearLayout, FusionView fusionView) {
        this.f42064a = linearLayout;
        this.f42065b = fusionView;
    }

    /* renamed from: a */
    public static C14240d m50306a(View view) {
        int i11 = AbstractC0214f.f518c;
        FusionView fusionView = (FusionView) AbstractC17430b.m56959a(view, i11);
        if (fusionView != null) {
            return new C14240d((LinearLayout) view, fusionView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C14240d m50307c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC0215g.f523e, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m50306a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f42064a;
    }
}
