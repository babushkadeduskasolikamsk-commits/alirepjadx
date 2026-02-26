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

/* renamed from: t70.g */
/* loaded from: classes4.dex */
public final class C21794g implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64262a;

    /* renamed from: b */
    public final ImageView f64263b;

    /* renamed from: c */
    public final CashbackBadgeView f64264c;

    /* renamed from: d */
    public final ConstraintLayout f64265d;

    /* renamed from: e */
    public final View f64266e;

    /* renamed from: f */
    public final TextView f64267f;

    public C21794g(ConstraintLayout constraintLayout, ImageView imageView, CashbackBadgeView cashbackBadgeView, ConstraintLayout constraintLayout2, View view, TextView textView) {
        this.f64262a = constraintLayout;
        this.f64263b = imageView;
        this.f64264c = cashbackBadgeView;
        this.f64265d = constraintLayout2;
        this.f64266e = view;
        this.f64267f = textView;
    }

    /* renamed from: a */
    public static C21794g m69680a(View view) {
        int i11 = AbstractC21460b.f63627q;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC21460b.f63633t;
            CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
            if (cashbackBadgeView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i11 = AbstractC21460b.f63581M;
                View viewM56959a = AbstractC17430b.m56959a(view, i11);
                if (viewM56959a != null) {
                    i11 = AbstractC21460b.f63594Z;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        return new C21794g(constraintLayout, imageView, cashbackBadgeView, constraintLayout, viewM56959a, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21794g m69681c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63648g, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69680a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64262a;
    }
}
