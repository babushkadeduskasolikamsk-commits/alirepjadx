package vi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p624ti.AbstractC21877d;
import p624ti.AbstractC21878e;

/* renamed from: vi.c */
/* loaded from: classes4.dex */
public final class C22513c implements InterfaceC17429a {

    /* renamed from: a */
    public final View f66873a;

    /* renamed from: b */
    public final TextView f66874b;

    /* renamed from: c */
    public final ConstraintLayout f66875c;

    /* renamed from: d */
    public final TextView f66876d;

    /* renamed from: e */
    public final TextView f66877e;

    /* renamed from: f */
    public final ImageView f66878f;

    /* renamed from: g */
    public final ImageView f66879g;

    public C22513c(View view, TextView textView, ConstraintLayout constraintLayout, TextView textView2, TextView textView3, ImageView imageView, ImageView imageView2) {
        this.f66873a = view;
        this.f66874b = textView;
        this.f66875c = constraintLayout;
        this.f66876d = textView2;
        this.f66877e = textView3;
        this.f66878f = imageView;
        this.f66879g = imageView2;
    }

    /* renamed from: a */
    public static C22513c m71831a(View view) {
        int i11 = AbstractC21877d.f65006r;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC21877d.f65010v;
            ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
            if (constraintLayout != null) {
                i11 = AbstractC21877d.f65011w;
                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView2 != null) {
                    i11 = AbstractC21877d.f65012x;
                    TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView3 != null) {
                        i11 = AbstractC21877d.f65013y;
                        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView != null) {
                            i11 = AbstractC21877d.f64985J;
                            ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView2 != null) {
                                return new C22513c(view, textView, constraintLayout, textView2, textView3, imageView, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C22513c m71832b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21878e.f65018d, viewGroup);
        return m71831a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f66873a;
    }
}
