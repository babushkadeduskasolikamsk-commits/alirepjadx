package ug;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.aer.core.network.demo.AbstractC5193g;
import com.aliexpress.aer.core.network.demo.AbstractC5194h;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: ug.a */
/* loaded from: classes4.dex */
public final class C22239a implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f65942a;

    /* renamed from: b */
    public final AutoCompleteTextView f65943b;

    /* renamed from: c */
    public final TextInputLayout f65944c;

    /* renamed from: d */
    public final MaterialButton f65945d;

    /* renamed from: e */
    public final TextView f65946e;

    /* renamed from: f */
    public final MaterialButton f65947f;

    /* renamed from: g */
    public final MaterialButton f65948g;

    /* renamed from: h */
    public final TextView f65949h;

    /* renamed from: i */
    public final MaterialButton f65950i;

    /* renamed from: j */
    public final TextView f65951j;

    public C22239a(LinearLayout linearLayout, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, MaterialButton materialButton, TextView textView, MaterialButton materialButton2, MaterialButton materialButton3, TextView textView2, MaterialButton materialButton4, TextView textView3) {
        this.f65942a = linearLayout;
        this.f65943b = autoCompleteTextView;
        this.f65944c = textInputLayout;
        this.f65945d = materialButton;
        this.f65946e = textView;
        this.f65947f = materialButton2;
        this.f65948g = materialButton3;
        this.f65949h = textView2;
        this.f65950i = materialButton4;
        this.f65951j = textView3;
    }

    /* renamed from: a */
    public static C22239a m70876a(View view) {
        int i11 = AbstractC5193g.f18027a;
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) AbstractC17430b.m56959a(view, i11);
        if (autoCompleteTextView != null) {
            i11 = AbstractC5193g.f18028b;
            TextInputLayout textInputLayout = (TextInputLayout) AbstractC17430b.m56959a(view, i11);
            if (textInputLayout != null) {
                i11 = AbstractC5193g.f18029c;
                MaterialButton materialButton = (MaterialButton) AbstractC17430b.m56959a(view, i11);
                if (materialButton != null) {
                    i11 = AbstractC5193g.f18030d;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC5193g.f18031e;
                        MaterialButton materialButton2 = (MaterialButton) AbstractC17430b.m56959a(view, i11);
                        if (materialButton2 != null) {
                            i11 = AbstractC5193g.f18032f;
                            MaterialButton materialButton3 = (MaterialButton) AbstractC17430b.m56959a(view, i11);
                            if (materialButton3 != null) {
                                i11 = AbstractC5193g.f18033g;
                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView2 != null) {
                                    i11 = AbstractC5193g.f18034h;
                                    MaterialButton materialButton4 = (MaterialButton) AbstractC17430b.m56959a(view, i11);
                                    if (materialButton4 != null) {
                                        i11 = AbstractC5193g.f18035i;
                                        TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView3 != null) {
                                            return new C22239a((LinearLayout) view, autoCompleteTextView, textInputLayout, materialButton, textView, materialButton2, materialButton3, textView2, materialButton4, textView3);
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
    public static C22239a m70877c(LayoutInflater layoutInflater) {
        return m70878d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C22239a m70878d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC5194h.f18036a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m70876a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f65942a;
    }
}
