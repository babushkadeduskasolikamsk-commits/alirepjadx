package p680vm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.helper.widget.Flow;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

/* renamed from: vm.c */
/* loaded from: classes4.dex */
public final class C22547c implements InterfaceC17429a {

    /* renamed from: a */
    public final View f67036a;

    /* renamed from: b */
    public final AppCompatTextView f67037b;

    /* renamed from: c */
    public final Flow f67038c;

    /* renamed from: d */
    public final FrameLayout f67039d;

    /* renamed from: e */
    public final FrameLayout f67040e;

    /* renamed from: f */
    public final Flow f67041f;

    /* renamed from: g */
    public final AppCompatTextView f67042g;

    /* renamed from: h */
    public final AppCompatTextView f67043h;

    /* renamed from: i */
    public final AppCompatTextView f67044i;

    public C22547c(View view, AppCompatTextView appCompatTextView, Flow flow, FrameLayout frameLayout, FrameLayout frameLayout2, Flow flow2, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.f67036a = view;
        this.f67037b = appCompatTextView;
        this.f67038c = flow;
        this.f67039d = frameLayout;
        this.f67040e = frameLayout2;
        this.f67041f = flow2;
        this.f67042g = appCompatTextView2;
        this.f67043h = appCompatTextView3;
        this.f67044i = appCompatTextView4;
    }

    /* renamed from: a */
    public static C22547c m71893a(View view) {
        int i11 = AbstractC22266d.f66079t;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
        if (appCompatTextView != null) {
            i11 = AbstractC22266d.f66038Q;
            Flow flow = (Flow) AbstractC17430b.m56959a(view, i11);
            if (flow != null) {
                i11 = AbstractC22266d.f66040S;
                FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                if (frameLayout != null) {
                    i11 = AbstractC22266d.f66041T;
                    FrameLayout frameLayout2 = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                    if (frameLayout2 != null) {
                        i11 = AbstractC22266d.f66042U;
                        Flow flow2 = (Flow) AbstractC17430b.m56959a(view, i11);
                        if (flow2 != null) {
                            i11 = AbstractC22266d.f66043V;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                            if (appCompatTextView2 != null) {
                                i11 = AbstractC22266d.f66044W;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                if (appCompatTextView3 != null) {
                                    i11 = AbstractC22266d.f66045X;
                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                    if (appCompatTextView4 != null) {
                                        return new C22547c(view, appCompatTextView, flow, frameLayout, frameLayout2, flow2, appCompatTextView2, appCompatTextView3, appCompatTextView4);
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

    /* renamed from: b */
    public static C22547c m71894b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC22267e.f66093h, viewGroup);
        return m71893a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f67036a;
    }
}
