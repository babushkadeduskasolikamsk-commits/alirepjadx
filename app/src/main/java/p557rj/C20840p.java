package p557rj;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.input.EditText;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;

/* renamed from: rj.p */
/* loaded from: classes4.dex */
public final class C20840p implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f61685a;

    /* renamed from: b */
    public final ConstraintLayout f61686b;

    /* renamed from: c */
    public final EditText f61687c;

    /* renamed from: d */
    public final TextView f61688d;

    /* renamed from: e */
    public final RemoteImageView f61689e;

    public C20840p(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, EditText editText, TextView textView, RemoteImageView remoteImageView) {
        this.f61685a = constraintLayout;
        this.f61686b = constraintLayout2;
        this.f61687c = editText;
        this.f61688d = textView;
        this.f61689e = remoteImageView;
    }

    /* renamed from: a */
    public static C20840p m66720a(View view) {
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
                    return new C20840p(constraintLayout, constraintLayout, editText, textView, remoteImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f61685a;
    }
}
