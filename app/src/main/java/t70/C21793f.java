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

/* renamed from: t70.f */
/* loaded from: classes4.dex */
public final class C21793f implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64257a;

    /* renamed from: b */
    public final CashbackBadgeView f64258b;

    /* renamed from: c */
    public final View f64259c;

    /* renamed from: d */
    public final ImageView f64260d;

    /* renamed from: e */
    public final TextView f64261e;

    public C21793f(ConstraintLayout constraintLayout, CashbackBadgeView cashbackBadgeView, View view, ImageView imageView, TextView textView) {
        this.f64257a = constraintLayout;
        this.f64258b = cashbackBadgeView;
        this.f64259c = view;
        this.f64260d = imageView;
        this.f64261e = textView;
    }

    /* renamed from: a */
    public static C21793f m69677a(View view) {
        View viewM56959a;
        int i11 = AbstractC21460b.f63635u;
        CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
        if (cashbackBadgeView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC21460b.f63637v))) != null) {
            i11 = AbstractC21460b.f63638w;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC21460b.f63639x;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    return new C21793f((ConstraintLayout) view, cashbackBadgeView, viewM56959a, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21793f m69678c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63647f, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69677a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64257a;
    }
}
