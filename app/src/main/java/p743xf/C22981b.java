package p743xf;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.core.mediapicker.AbstractC4933q;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: xf.b */
/* loaded from: classes4.dex */
public final class C22981b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f68252a;

    /* renamed from: b */
    public final ConstraintLayout f68253b;

    /* renamed from: c */
    public final TextView f68254c;

    /* renamed from: d */
    public final TextView f68255d;

    /* renamed from: e */
    public final TextView f68256e;

    public C22981b(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f68252a = constraintLayout;
        this.f68253b = constraintLayout2;
        this.f68254c = textView;
        this.f68255d = textView2;
        this.f68256e = textView3;
    }

    /* renamed from: a */
    public static C22981b m72837a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i11 = AbstractC4933q.f17472k;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC4933q.f17473l;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView2 != null) {
                i11 = AbstractC4933q.f17474m;
                TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView3 != null) {
                    return new C22981b(constraintLayout, constraintLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68252a;
    }
}
