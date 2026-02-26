package p678vk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;
import tk.AbstractC21888e;

/* renamed from: vk.n */
/* loaded from: classes4.dex */
public final class C22532n implements InterfaceC17429a {

    /* renamed from: a */
    public final View f67003a;

    /* renamed from: b */
    public final ConstraintLayout f67004b;

    /* renamed from: c */
    public final Flow f67005c;

    /* renamed from: d */
    public final TextView f67006d;

    public C22532n(View view, ConstraintLayout constraintLayout, Flow flow, TextView textView) {
        this.f67003a = view;
        this.f67004b = constraintLayout;
        this.f67005c = flow;
        this.f67006d = textView;
    }

    /* renamed from: a */
    public static C22532n m71863a(View view) {
        int i11 = AbstractC21887d.f65101b;
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
        if (constraintLayout != null) {
            i11 = AbstractC21887d.f65103c;
            Flow flow = (Flow) AbstractC17430b.m56959a(view, i11);
            if (flow != null) {
                i11 = AbstractC21887d.f65118o;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    return new C22532n(view, constraintLayout, flow, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C22532n m71864b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21888e.f65146q, viewGroup);
        return m71863a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f67003a;
    }
}
