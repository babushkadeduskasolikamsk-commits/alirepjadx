package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.j */
/* loaded from: classes4.dex */
public final class C20834j implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f61646a;

    /* renamed from: b */
    public final AerButton f61647b;

    /* renamed from: c */
    public final LinearLayout f61648c;

    /* renamed from: d */
    public final TextView f61649d;

    public C20834j(ConstraintLayout constraintLayout, AerButton aerButton, LinearLayout linearLayout, TextView textView) {
        this.f61646a = constraintLayout;
        this.f61647b = aerButton;
        this.f61648c = linearLayout;
        this.f61649d = textView;
    }

    /* renamed from: a */
    public static C20834j m66706a(View view) {
        int i11 = AbstractC17782f.f52897d;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC17782f.f52899e;
            LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
            if (linearLayout != null) {
                i11 = AbstractC17782f.f52905h;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    return new C20834j((ConstraintLayout) view, aerButton, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20834j m66707c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52965r, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66706a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f61646a;
    }
}
