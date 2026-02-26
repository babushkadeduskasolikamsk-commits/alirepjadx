package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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

/* renamed from: t70.n */
/* loaded from: classes4.dex */
public final class C21801n implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64302a;

    /* renamed from: b */
    public final TextView f64303b;

    /* renamed from: c */
    public final ImageView f64304c;

    /* renamed from: d */
    public final TextView f64305d;

    /* renamed from: e */
    public final CashbackBadgeView f64306e;

    /* renamed from: f */
    public final FrameLayout f64307f;

    /* renamed from: g */
    public final LinearLayout f64308g;

    /* renamed from: h */
    public final ImageView f64309h;

    /* renamed from: i */
    public final TextView f64310i;

    /* renamed from: j */
    public final ShimmerFrameLayout f64311j;

    public C21801n(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, CashbackBadgeView cashbackBadgeView, FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView2, TextView textView3, ShimmerFrameLayout shimmerFrameLayout) {
        this.f64302a = constraintLayout;
        this.f64303b = textView;
        this.f64304c = imageView;
        this.f64305d = textView2;
        this.f64306e = cashbackBadgeView;
        this.f64307f = frameLayout;
        this.f64308g = linearLayout;
        this.f64309h = imageView2;
        this.f64310i = textView3;
        this.f64311j = shimmerFrameLayout;
    }

    /* renamed from: a */
    public static C21801n m69697a(View view) {
        int i11 = AbstractC21460b.f63604e0;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC21460b.f63606f0;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC21460b.f63608g0;
                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView2 != null) {
                    i11 = AbstractC21460b.f63610h0;
                    CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
                    if (cashbackBadgeView != null) {
                        i11 = AbstractC21460b.f63618l0;
                        FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                        if (frameLayout != null) {
                            i11 = AbstractC21460b.f63620m0;
                            LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                            if (linearLayout != null) {
                                i11 = AbstractC21460b.f63622n0;
                                ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                                if (imageView2 != null) {
                                    i11 = AbstractC21460b.f63624o0;
                                    TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView3 != null) {
                                        i11 = AbstractC21460b.f63630r0;
                                        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) AbstractC17430b.m56959a(view, i11);
                                        if (shimmerFrameLayout != null) {
                                            return new C21801n((ConstraintLayout) view, textView, imageView, textView2, cashbackBadgeView, frameLayout, linearLayout, imageView2, textView3, shimmerFrameLayout);
                                        }
                                    }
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
    public static C21801n m69698c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63655n, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69697a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64302a;
    }
}
