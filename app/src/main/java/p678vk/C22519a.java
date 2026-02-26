package p678vk;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroup;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.a */
/* loaded from: classes4.dex */
public final class C22519a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66891a;

    /* renamed from: b */
    public final ValidationCodeEditText f66892b;

    /* renamed from: c */
    public final TextView f66893c;

    /* renamed from: d */
    public final ProgressBar f66894d;

    /* renamed from: e */
    public final RequestCodeAgainGroup f66895e;

    /* renamed from: f */
    public final TextView f66896f;

    /* renamed from: g */
    public final TextView f66897g;

    /* renamed from: h */
    public final AerTopNavigationBar f66898h;

    public C22519a(ConstraintLayout constraintLayout, ValidationCodeEditText validationCodeEditText, TextView textView, ProgressBar progressBar, RequestCodeAgainGroup requestCodeAgainGroup, TextView textView2, TextView textView3, AerTopNavigationBar aerTopNavigationBar) {
        this.f66891a = constraintLayout;
        this.f66892b = validationCodeEditText;
        this.f66893c = textView;
        this.f66894d = progressBar;
        this.f66895e = requestCodeAgainGroup;
        this.f66896f = textView2;
        this.f66897g = textView3;
        this.f66898h = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C22519a m71837a(View view) {
        int i11 = AbstractC21887d.f65105d;
        ValidationCodeEditText validationCodeEditText = (ValidationCodeEditText) AbstractC17430b.m56959a(view, i11);
        if (validationCodeEditText != null) {
            i11 = AbstractC21887d.f65116m;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC21887d.f65082J;
                ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                if (progressBar != null) {
                    i11 = AbstractC21887d.f65084L;
                    RequestCodeAgainGroup requestCodeAgainGroup = (RequestCodeAgainGroup) AbstractC17430b.m56959a(view, i11);
                    if (requestCodeAgainGroup != null) {
                        i11 = AbstractC21887d.f65091S;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC21887d.f65100a0;
                            TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView3 != null) {
                                i11 = AbstractC21887d.f65106d0;
                                AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                if (aerTopNavigationBar != null) {
                                    return new C22519a((ConstraintLayout) view, validationCodeEditText, textView, progressBar, requestCodeAgainGroup, textView2, textView3, aerTopNavigationBar);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f66891a;
    }
}
