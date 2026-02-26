package p743xf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.core.mediapicker.AbstractC4933q;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: xf.c */
/* loaded from: classes4.dex */
public final class C22982c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f68257a;

    /* renamed from: b */
    public final ImageView f68258b;

    /* renamed from: c */
    public final TextView f68259c;

    public C22982c(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.f68257a = constraintLayout;
        this.f68258b = imageView;
        this.f68259c = textView;
    }

    /* renamed from: a */
    public static C22982c m72839a(View view) {
        int i11 = AbstractC4933q.f17468g;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC4933q.f17476o;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                return new C22982c((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68257a;
    }
}
