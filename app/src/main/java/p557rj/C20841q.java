package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.input.EditText;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.q */
/* loaded from: classes4.dex */
public final class C20841q implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f61690a;

    /* renamed from: b */
    public final ConstraintLayout f61691b;

    /* renamed from: c */
    public final EditText f61692c;

    /* renamed from: d */
    public final TextView f61693d;

    /* renamed from: e */
    public final RemoteImageView f61694e;

    public C20841q(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, EditText editText, TextView textView, RemoteImageView remoteImageView) {
        this.f61690a = constraintLayout;
        this.f61691b = constraintLayout2;
        this.f61692c = editText;
        this.f61693d = textView;
        this.f61694e = remoteImageView;
    }

    /* renamed from: a */
    public static C20841q m66722a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i11 = AbstractC17782f.f52937x;
        EditText editText = (EditText) AbstractC17430b.m56959a(view, i11);
        if (editText != null) {
            i11 = AbstractC17782f.f52882R;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC17782f.f52932u0;
                RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
                if (remoteImageView != null) {
                    return new C20841q(constraintLayout, constraintLayout, editText, textView, remoteImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20841q m66723c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52944B, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66722a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f61690a;
    }
}
