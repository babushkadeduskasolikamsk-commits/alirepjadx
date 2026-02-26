package kn;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.d */
/* loaded from: classes4.dex */
public final class C17804d implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f53143a;

    /* renamed from: b */
    public final ImageView f53144b;

    /* renamed from: c */
    public final ImageView f53145c;

    /* renamed from: d */
    public final TextView f53146d;

    /* renamed from: e */
    public final TextView f53147e;

    /* renamed from: f */
    public final TextView f53148f;

    public C17804d(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.f53143a = constraintLayout;
        this.f53144b = imageView;
        this.f53145c = imageView2;
        this.f53146d = textView;
        this.f53147e = textView2;
        this.f53148f = textView3;
    }

    /* renamed from: a */
    public static C17804d m57980a(View view) {
        int i11 = AbstractC7412e0.f23107d;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC7412e0.f23111h;
            ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView2 != null) {
                i11 = AbstractC7412e0.f23121r;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC7412e0.f23100A;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        i11 = AbstractC7412e0.f23102C;
                        TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView3 != null) {
                            return new C17804d((ConstraintLayout) view, imageView, imageView2, textView, textView2, textView3);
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
        return this.f53143a;
    }
}
