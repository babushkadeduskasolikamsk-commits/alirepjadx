package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yandex.pay.core.widgets.CashbackBadgeView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.d */
/* loaded from: classes4.dex */
public final class C21791d implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f64242a;

    /* renamed from: b */
    public final TextView f64243b;

    /* renamed from: c */
    public final TextView f64244c;

    /* renamed from: d */
    public final CashbackBadgeView f64245d;

    /* renamed from: e */
    public final ConstraintLayout f64246e;

    /* renamed from: f */
    public final ImageView f64247f;

    /* renamed from: g */
    public final View f64248g;

    /* renamed from: h */
    public final LinearLayout f64249h;

    public C21791d(ConstraintLayout constraintLayout, TextView textView, TextView textView2, CashbackBadgeView cashbackBadgeView, ConstraintLayout constraintLayout2, ImageView imageView, View view, LinearLayout linearLayout) {
        this.f64242a = constraintLayout;
        this.f64243b = textView;
        this.f64244c = textView2;
        this.f64245d = cashbackBadgeView;
        this.f64246e = constraintLayout2;
        this.f64247f = imageView;
        this.f64248g = view;
        this.f64249h = linearLayout;
    }

    /* renamed from: a */
    public static C21791d m69671a(View view) {
        View viewM56959a;
        int i11 = AbstractC21460b.f63640y;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC21460b.f63641z;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView2 != null) {
                i11 = AbstractC21460b.f63569A;
                CashbackBadgeView cashbackBadgeView = (CashbackBadgeView) AbstractC17430b.m56959a(view, i11);
                if (cashbackBadgeView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i11 = AbstractC21460b.f63570B;
                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                    if (imageView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC21460b.f63571C))) != null) {
                        i11 = AbstractC21460b.f63574F;
                        LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                        if (linearLayout != null) {
                            return new C21791d(constraintLayout, textView, textView2, cashbackBadgeView, constraintLayout, imageView, viewM56959a, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21791d m69672c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63645d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69671a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f64242a;
    }
}
