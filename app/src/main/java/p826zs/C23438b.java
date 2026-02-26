package p826zs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.cells.AerCell;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p756xs.AbstractC23035a;
import p756xs.AbstractC23036b;

/* renamed from: zs.b */
/* loaded from: classes4.dex */
public final class C23438b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f69849a;

    /* renamed from: b */
    public final CardView f69850b;

    /* renamed from: c */
    public final AppCompatImageView f69851c;

    /* renamed from: d */
    public final AppCompatTextView f69852d;

    /* renamed from: e */
    public final AppCompatTextView f69853e;

    /* renamed from: f */
    public final TextView f69854f;

    /* renamed from: g */
    public final AerCell f69855g;

    /* renamed from: h */
    public final AerCell f69856h;

    /* renamed from: i */
    public final AerCell f69857i;

    /* renamed from: j */
    public final AerCell f69858j;

    /* renamed from: k */
    public final ScrollView f69859k;

    /* renamed from: l */
    public final AerTopNavigationBar f69860l;

    /* renamed from: m */
    public final AerButton f69861m;

    /* renamed from: n */
    public final AerCell f69862n;

    public C23438b(ConstraintLayout constraintLayout, CardView cardView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextView textView, AerCell aerCell, AerCell aerCell2, AerCell aerCell3, AerCell aerCell4, ScrollView scrollView, AerTopNavigationBar aerTopNavigationBar, AerButton aerButton, AerCell aerCell5) {
        this.f69849a = constraintLayout;
        this.f69850b = cardView;
        this.f69851c = appCompatImageView;
        this.f69852d = appCompatTextView;
        this.f69853e = appCompatTextView2;
        this.f69854f = textView;
        this.f69855g = aerCell;
        this.f69856h = aerCell2;
        this.f69857i = aerCell3;
        this.f69858j = aerCell4;
        this.f69859k = scrollView;
        this.f69860l = aerTopNavigationBar;
        this.f69861m = aerButton;
        this.f69862n = aerCell5;
    }

    /* renamed from: a */
    public static C23438b m74184a(View view) {
        int i11 = AbstractC23035a.f68377a;
        CardView cardView = (CardView) AbstractC17430b.m56959a(view, i11);
        if (cardView != null) {
            i11 = AbstractC23035a.f68378b;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
            if (appCompatImageView != null) {
                i11 = AbstractC23035a.f68379c;
                AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView != null) {
                    i11 = AbstractC23035a.f68380d;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                    if (appCompatTextView2 != null) {
                        i11 = AbstractC23035a.f68381e;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            i11 = AbstractC23035a.f68384h;
                            AerCell aerCell = (AerCell) AbstractC17430b.m56959a(view, i11);
                            if (aerCell != null) {
                                i11 = AbstractC23035a.f68385i;
                                AerCell aerCell2 = (AerCell) AbstractC17430b.m56959a(view, i11);
                                if (aerCell2 != null) {
                                    i11 = AbstractC23035a.f68387k;
                                    AerCell aerCell3 = (AerCell) AbstractC17430b.m56959a(view, i11);
                                    if (aerCell3 != null) {
                                        i11 = AbstractC23035a.f68389m;
                                        AerCell aerCell4 = (AerCell) AbstractC17430b.m56959a(view, i11);
                                        if (aerCell4 != null) {
                                            i11 = AbstractC23035a.f68390n;
                                            ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                            if (scrollView != null) {
                                                i11 = AbstractC23035a.f68391o;
                                                AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                                if (aerTopNavigationBar != null) {
                                                    i11 = AbstractC23035a.f68392p;
                                                    AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                                                    if (aerButton != null) {
                                                        i11 = AbstractC23035a.f68393q;
                                                        AerCell aerCell5 = (AerCell) AbstractC17430b.m56959a(view, i11);
                                                        if (aerCell5 != null) {
                                                            return new C23438b((ConstraintLayout) view, cardView, appCompatImageView, appCompatTextView, appCompatTextView2, textView, aerCell, aerCell2, aerCell3, aerCell4, scrollView, aerTopNavigationBar, aerButton, aerCell5);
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

    /* renamed from: c */
    public static C23438b m74185c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC23036b.f68395b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m74184a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f69849a;
    }
}
