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

/* renamed from: t70.c */
/* loaded from: classes4.dex */
public final class C21790c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64236a;

    /* renamed from: b */
    public final TextView f64237b;

    /* renamed from: c */
    public final ImageView f64238c;

    /* renamed from: d */
    public final TextView f64239d;

    /* renamed from: e */
    public final CashbackBadgeView f64240e;

    /* renamed from: f */
    public final ImageView f64241f;

    public C21790c(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, CashbackBadgeView cashbackBadgeView, ImageView imageView2) {
        this.f64236a = constraintLayout;
        this.f64237b = textView;
        this.f64238c = imageView;
        this.f64239d = textView2;
        this.f64240e = cashbackBadgeView;
        this.f64241f = imageView2;
    }

    /* renamed from: a */
    public static C21790c m69668a(View view) {
        int i11 = AbstractC21460b.f63617l;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC21460b.f63619m;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC21460b.f63621n;
                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView2 != null) {
                    i11 = AbstractC21460b.f63572D;
                    CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
                    if (cashbackBadgeView != null) {
                        i11 = AbstractC21460b.f63582N;
                        ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView2 != null) {
                            return new C21790c((ConstraintLayout) view, textView, imageView, textView2, cashbackBadgeView, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21790c m69669c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63644c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69668a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64236a;
    }
}
