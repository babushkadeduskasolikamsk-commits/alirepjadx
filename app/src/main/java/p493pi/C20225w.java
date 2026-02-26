package p493pi;

import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.p077ui.snsList.SnsListHorizontalView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.AgreementTextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.w */
/* loaded from: classes4.dex */
public final class C20225w implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59463a;

    /* renamed from: b */
    public final AgreementTextView f59464b;

    /* renamed from: c */
    public final AerButton f59465c;

    /* renamed from: d */
    public final AerButton f59466d;

    /* renamed from: e */
    public final SlidingHintAerInput f59467e;

    /* renamed from: f */
    public final View f59468f;

    /* renamed from: g */
    public final RecyclerView f59469g;

    /* renamed from: h */
    public final ErrorScreenView f59470h;

    /* renamed from: i */
    public final EditText f59471i;

    /* renamed from: j */
    public final AerLinkButton f59472j;

    /* renamed from: k */
    public final ProgressBar f59473k;

    /* renamed from: l */
    public final ScrollView f59474l;

    /* renamed from: m */
    public final TextView f59475m;

    /* renamed from: n */
    public final SnsListHorizontalView f59476n;

    /* renamed from: o */
    public final TextView f59477o;

    public C20225w(ConstraintLayout constraintLayout, AgreementTextView agreementTextView, AerButton aerButton, AerButton aerButton2, SlidingHintAerInput slidingHintAerInput, View view, RecyclerView recyclerView, ErrorScreenView errorScreenView, EditText editText, AerLinkButton aerLinkButton, ProgressBar progressBar, ScrollView scrollView, TextView textView, SnsListHorizontalView snsListHorizontalView, TextView textView2) {
        this.f59463a = constraintLayout;
        this.f59464b = agreementTextView;
        this.f59465c = aerButton;
        this.f59466d = aerButton2;
        this.f59467e = slidingHintAerInput;
        this.f59468f = view;
        this.f59469g = recyclerView;
        this.f59470h = errorScreenView;
        this.f59471i = editText;
        this.f59472j = aerLinkButton;
        this.f59473k = progressBar;
        this.f59474l = scrollView;
        this.f59475m = textView;
        this.f59476n = snsListHorizontalView;
        this.f59477o = textView2;
    }

    /* renamed from: a */
    public static C20225w m64748a(View view) {
        View viewM56959a;
        int i11 = AbstractC23180b.f68912b;
        AgreementTextView agreementTextView = (AgreementTextView) AbstractC17430b.m56959a(view, i11);
        if (agreementTextView != null) {
            i11 = AbstractC23180b.f68960r;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC23180b.f68972v;
                AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                if (aerButton2 != null) {
                    i11 = AbstractC23180b.f68975w;
                    SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                    if (slidingHintAerInput != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC23180b.f68855B))) != null) {
                        i11 = AbstractC23180b.f68858C;
                        RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
                        if (recyclerView != null) {
                            i11 = AbstractC23180b.f68873I;
                            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                            if (errorScreenView != null) {
                                i11 = AbstractC23180b.f68879L;
                                EditText editText = (EditText) AbstractC17430b.m56959a(view, i11);
                                if (editText != null) {
                                    i11 = AbstractC23180b.f68889Q;
                                    AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                                    if (aerLinkButton != null) {
                                        i11 = AbstractC23180b.f68901W;
                                        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                                        if (progressBar != null) {
                                            i11 = AbstractC23180b.f68859C0;
                                            ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                            if (scrollView != null) {
                                                i11 = AbstractC23180b.f68874I0;
                                                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView != null) {
                                                    i11 = AbstractC23180b.f68941k1;
                                                    SnsListHorizontalView snsListHorizontalView = (SnsListHorizontalView) AbstractC17430b.m56959a(view, i11);
                                                    if (snsListHorizontalView != null) {
                                                        i11 = AbstractC23180b.f68968t1;
                                                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                        if (textView2 != null) {
                                                            return new C20225w((ConstraintLayout) view, agreementTextView, aerButton, aerButton2, slidingHintAerInput, viewM56959a, recyclerView, errorScreenView, editText, aerLinkButton, progressBar, scrollView, textView, snsListHorizontalView, textView2);
                                                        }
                                                    }
                                                }
                                            }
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

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f59463a;
    }
}
