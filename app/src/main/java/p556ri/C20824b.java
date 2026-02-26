package p556ri;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p520qi.AbstractC20486a;
import p520qi.AbstractC20487b;

/* renamed from: ri.b */
/* loaded from: classes4.dex */
public final class C20824b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f61596a;

    /* renamed from: b */
    public final TextView f61597b;

    /* renamed from: c */
    public final TextView f61598c;

    /* renamed from: d */
    public final SwitchCompat f61599d;

    /* renamed from: e */
    public final TextView f61600e;

    /* renamed from: f */
    public final TextView f61601f;

    /* renamed from: g */
    public final ImageView f61602g;

    public C20824b(ConstraintLayout constraintLayout, TextView textView, TextView textView2, SwitchCompat switchCompat, TextView textView3, TextView textView4, ImageView imageView) {
        this.f61596a = constraintLayout;
        this.f61597b = textView;
        this.f61598c = textView2;
        this.f61599d = switchCompat;
        this.f61600e = textView3;
        this.f61601f = textView4;
        this.f61602g = imageView;
    }

    /* renamed from: a */
    public static C20824b m66681a(View view) {
        int i11 = AbstractC20486a.f60226b;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC20486a.f60228d;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView2 != null) {
                i11 = AbstractC20486a.f60229e;
                SwitchCompat switchCompat = (SwitchCompat) AbstractC17430b.m56959a(view, i11);
                if (switchCompat != null) {
                    i11 = AbstractC20486a.f60230f;
                    TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView3 != null) {
                        i11 = AbstractC20486a.f60231g;
                        TextView textView4 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView4 != null) {
                            i11 = AbstractC20486a.f60237m;
                            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView != null) {
                                return new C20824b((ConstraintLayout) view, textView, textView2, switchCompat, textView3, textView4, imageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20824b m66682c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC20487b.f60241b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66681a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f61596a;
    }
}
