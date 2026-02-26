package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.yandex.pay.core.widgets.CashbackBadgeView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.o */
/* loaded from: classes4.dex */
public final class C21802o implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64312a;

    /* renamed from: b */
    public final View f64313b;

    /* renamed from: c */
    public final CashbackBadgeView f64314c;

    /* renamed from: d */
    public final LinearLayout f64315d;

    /* renamed from: e */
    public final ConstraintLayout f64316e;

    /* renamed from: f */
    public final ImageView f64317f;

    /* renamed from: g */
    public final TextView f64318g;

    /* renamed from: h */
    public final TextView f64319h;

    /* renamed from: i */
    public final ShimmerFrameLayout f64320i;

    public C21802o(ConstraintLayout constraintLayout, View view, CashbackBadgeView cashbackBadgeView, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, TextView textView2, ShimmerFrameLayout shimmerFrameLayout) {
        this.f64312a = constraintLayout;
        this.f64313b = view;
        this.f64314c = cashbackBadgeView;
        this.f64315d = linearLayout;
        this.f64316e = constraintLayout2;
        this.f64317f = imageView;
        this.f64318g = textView;
        this.f64319h = textView2;
        this.f64320i = shimmerFrameLayout;
    }

    /* renamed from: a */
    public static C21802o m69700a(View view) {
        int i11 = AbstractC21460b.f63575G;
        View viewM56959a = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a != null) {
            i11 = AbstractC21460b.f63576H;
            CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
            if (cashbackBadgeView != null) {
                i11 = AbstractC21460b.f63577I;
                LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                if (linearLayout != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i11 = AbstractC21460b.f63578J;
                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                    if (imageView != null) {
                        i11 = AbstractC21460b.f63579K;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            i11 = AbstractC21460b.f63580L;
                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView2 != null) {
                                i11 = AbstractC21460b.f63589U;
                                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) AbstractC17430b.m56959a(view, i11);
                                if (shimmerFrameLayout != null) {
                                    return new C21802o(constraintLayout, viewM56959a, cashbackBadgeView, linearLayout, constraintLayout, imageView, textView, textView2, shimmerFrameLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21802o m69701c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63656o, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69700a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64312a;
    }
}
