package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yandex.pay.core.widgets.CashbackBadgeView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.e */
/* loaded from: classes4.dex */
public final class C21792e implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64250a;

    /* renamed from: b */
    public final ConstraintLayout f64251b;

    /* renamed from: c */
    public final View f64252c;

    /* renamed from: d */
    public final CashbackBadgeView f64253d;

    /* renamed from: e */
    public final ImageView f64254e;

    /* renamed from: f */
    public final TextView f64255f;

    /* renamed from: g */
    public final TextView f64256g;

    public C21792e(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, CashbackBadgeView cashbackBadgeView, ImageView imageView, TextView textView, TextView textView2) {
        this.f64250a = constraintLayout;
        this.f64251b = constraintLayout2;
        this.f64252c = view;
        this.f64253d = cashbackBadgeView;
        this.f64254e = imageView;
        this.f64255f = textView;
        this.f64256g = textView2;
    }

    /* renamed from: a */
    public static C21792e m69674a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i11 = AbstractC21460b.f63623o;
        View viewM56959a = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a != null) {
            i11 = AbstractC21460b.f63625p;
            CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
            if (cashbackBadgeView != null) {
                i11 = AbstractC21460b.f63627q;
                ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView != null) {
                    i11 = AbstractC21460b.f63629r;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC21460b.f63631s;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C21792e(constraintLayout, constraintLayout, viewM56959a, cashbackBadgeView, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21792e m69675c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63646e, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69674a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64250a;
    }
}
