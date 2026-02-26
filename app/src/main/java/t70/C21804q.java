package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yandex.pay.core.widgets.SwitchToggle;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.q */
/* loaded from: classes4.dex */
public final class C21804q implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f64324a;

    /* renamed from: b */
    public final SwitchToggle f64325b;

    /* renamed from: c */
    public final ImageView f64326c;

    /* renamed from: d */
    public final ImageView f64327d;

    /* renamed from: e */
    public final TextView f64328e;

    public C21804q(LinearLayout linearLayout, SwitchToggle switchToggle, ImageView imageView, ImageView imageView2, TextView textView) {
        this.f64324a = linearLayout;
        this.f64325b = switchToggle;
        this.f64326c = imageView;
        this.f64327d = imageView2;
        this.f64328e = textView;
    }

    /* renamed from: a */
    public static C21804q m69705a(View view) {
        int i11 = AbstractC21460b.f63601d;
        SwitchToggle switchToggle = (SwitchToggle) AbstractC17430b.m56959a(view, i11);
        if (switchToggle != null) {
            i11 = AbstractC21460b.f63614j0;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC21460b.f63616k0;
                ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView2 != null) {
                    i11 = AbstractC21460b.f63628q0;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        return new C21804q((LinearLayout) view, switchToggle, imageView, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21804q m69706c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63658q, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69705a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f64324a;
    }
}
