package p678vk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import p321j4.InterfaceC17429a;
import tk.AbstractC21888e;

/* renamed from: vk.f */
/* loaded from: classes4.dex */
public final class C22524f implements InterfaceC17429a {

    /* renamed from: a */
    public final TextView f66942a;

    /* renamed from: b */
    public final TextView f66943b;

    public C22524f(TextView textView, TextView textView2) {
        this.f66942a = textView;
        this.f66943b = textView2;
    }

    /* renamed from: a */
    public static C22524f m71847a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new C22524f(textView, textView);
    }

    /* renamed from: c */
    public static C22524f m71848c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21888e.f65135f, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m71847a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextView getRoot() {
        return this.f66942a;
    }
}
