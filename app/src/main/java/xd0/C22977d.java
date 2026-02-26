package xd0;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fusion.p228ds.atom.laimonFresh.LFRadioButtonView;
import fusion.p228ds.atom.laimonFresh.RadioView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import wd0.AbstractC22735c;

/* renamed from: xd0.d */
/* loaded from: classes6.dex */
public final class C22977d implements InterfaceC17429a {

    /* renamed from: a */
    public final LFRadioButtonView f68239a;

    /* renamed from: b */
    public final TextView f68240b;

    /* renamed from: c */
    public final RadioView f68241c;

    /* renamed from: d */
    public final ConstraintLayout f68242d;

    /* renamed from: e */
    public final LinearLayout f68243e;

    /* renamed from: f */
    public final TextView f68244f;

    public C22977d(LFRadioButtonView lFRadioButtonView, TextView textView, RadioView radioView, ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView2) {
        this.f68239a = lFRadioButtonView;
        this.f68240b = textView;
        this.f68241c = radioView;
        this.f68242d = constraintLayout;
        this.f68243e = linearLayout;
        this.f68244f = textView2;
    }

    /* renamed from: a */
    public static C22977d m72828a(View view) {
        int i11 = AbstractC22735c.f67545f;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC22735c.f67548i;
            RadioView radioView = (RadioView) AbstractC17430b.m56959a(view, i11);
            if (radioView != null) {
                i11 = AbstractC22735c.f67551l;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC22735c.f67554o;
                    LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                    if (linearLayout != null) {
                        i11 = AbstractC22735c.f67555p;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C22977d((LFRadioButtonView) view, textView, radioView, constraintLayout, linearLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LFRadioButtonView getRoot() {
        return this.f68239a;
    }
}
