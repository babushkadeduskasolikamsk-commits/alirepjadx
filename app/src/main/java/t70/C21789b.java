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

/* renamed from: t70.b */
/* loaded from: classes4.dex */
public final class C21789b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64230a;

    /* renamed from: b */
    public final CashbackBadgeView f64231b;

    /* renamed from: c */
    public final ImageView f64232c;

    /* renamed from: d */
    public final ImageView f64233d;

    /* renamed from: e */
    public final TextView f64234e;

    /* renamed from: f */
    public final TextView f64235f;

    public C21789b(ConstraintLayout constraintLayout, CashbackBadgeView cashbackBadgeView, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        this.f64230a = constraintLayout;
        this.f64231b = cashbackBadgeView;
        this.f64232c = imageView;
        this.f64233d = imageView2;
        this.f64234e = textView;
        this.f64235f = textView2;
    }

    /* renamed from: a */
    public static C21789b m69665a(View view) {
        int i11 = AbstractC21460b.f63583O;
        CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
        if (cashbackBadgeView != null) {
            i11 = AbstractC21460b.f63584P;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC21460b.f63585Q;
                ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView2 != null) {
                    i11 = AbstractC21460b.f63586R;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC21460b.f63587S;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C21789b((ConstraintLayout) view, cashbackBadgeView, imageView, imageView2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21789b m69666c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63643b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69665a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64230a;
    }
}
