package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.s */
/* loaded from: classes4.dex */
public final class C20221s implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59413a;

    /* renamed from: b */
    public final RecyclerView f59414b;

    /* renamed from: c */
    public final AerButton f59415c;

    /* renamed from: d */
    public final AerLinkButton f59416d;

    /* renamed from: e */
    public final TextView f59417e;

    /* renamed from: f */
    public final TextView f59418f;

    /* renamed from: g */
    public final AerLinkButton f59419g;

    /* renamed from: h */
    public final LinearLayout f59420h;

    /* renamed from: i */
    public final ConstraintLayout f59421i;

    /* renamed from: j */
    public final ErrorScreenView f59422j;

    /* renamed from: k */
    public final ProgressBar f59423k;

    /* renamed from: l */
    public final SlidingHintAerInput f59424l;

    /* renamed from: m */
    public final ScrollView f59425m;

    /* renamed from: n */
    public final TextView f59426n;

    /* renamed from: o */
    public final TextView f59427o;

    public C20221s(FrameLayout frameLayout, RecyclerView recyclerView, AerButton aerButton, AerLinkButton aerLinkButton, TextView textView, TextView textView2, AerLinkButton aerLinkButton2, LinearLayout linearLayout, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, SlidingHintAerInput slidingHintAerInput, ScrollView scrollView, TextView textView3, TextView textView4) {
        this.f59413a = frameLayout;
        this.f59414b = recyclerView;
        this.f59415c = aerButton;
        this.f59416d = aerLinkButton;
        this.f59417e = textView;
        this.f59418f = textView2;
        this.f59419g = aerLinkButton2;
        this.f59420h = linearLayout;
        this.f59421i = constraintLayout;
        this.f59422j = errorScreenView;
        this.f59423k = progressBar;
        this.f59424l = slidingHintAerInput;
        this.f59425m = scrollView;
        this.f59426n = textView3;
        this.f59427o = textView4;
    }

    /* renamed from: a */
    public static C20221s m64740a(View view) {
        int i11 = AbstractC23180b.f68909a;
        RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
        if (recyclerView != null) {
            i11 = AbstractC23180b.f68942l;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC23180b.f68972v;
                AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton != null) {
                    i11 = AbstractC23180b.f68978x;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC23180b.f68852A;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC23180b.f68883N;
                            AerLinkButton aerLinkButton2 = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                            if (aerLinkButton2 != null) {
                                i11 = AbstractC23180b.f68899V;
                                LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                                if (linearLayout != null) {
                                    i11 = AbstractC23180b.f68976w0;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                                    if (constraintLayout != null) {
                                        i11 = AbstractC23180b.f68985z0;
                                        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                                        if (errorScreenView != null) {
                                            i11 = AbstractC23180b.f68853A0;
                                            ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                                            if (progressBar != null) {
                                                i11 = AbstractC23180b.f68882M0;
                                                SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                                                if (slidingHintAerInput != null) {
                                                    i11 = AbstractC23180b.f68923e1;
                                                    ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                                    if (scrollView != null) {
                                                        i11 = AbstractC23180b.f68971u1;
                                                        TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                        if (textView3 != null) {
                                                            i11 = AbstractC23180b.f68974v1;
                                                            TextView textView4 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                            if (textView4 != null) {
                                                                return new C20221s((FrameLayout) view, recyclerView, aerButton, aerLinkButton, textView, textView2, aerLinkButton2, linearLayout, constraintLayout, errorScreenView, progressBar, slidingHintAerInput, scrollView, textView3, textView4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f59413a;
    }
}
