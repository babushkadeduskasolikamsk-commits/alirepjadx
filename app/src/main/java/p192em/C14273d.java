package p192em;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.notifications.onboarding.AbstractC7125a;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: em.d */
/* loaded from: classes4.dex */
public final class C14273d implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f42124a;

    /* renamed from: b */
    public final AerButton f42125b;

    /* renamed from: c */
    public final AerButton f42126c;

    /* renamed from: d */
    public final ImageView f42127d;

    /* renamed from: e */
    public final TextView f42128e;

    /* renamed from: f */
    public final TextView f42129f;

    public C14273d(ConstraintLayout constraintLayout, AerButton aerButton, AerButton aerButton2, ImageView imageView, TextView textView, TextView textView2) {
        this.f42124a = constraintLayout;
        this.f42125b = aerButton;
        this.f42126c = aerButton2;
        this.f42127d = imageView;
        this.f42128e = textView;
        this.f42129f = textView2;
    }

    /* renamed from: a */
    public static C14273d m50370a(View view) {
        int i11 = AbstractC7125a.f22442b;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC7125a.f22443c;
            AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton2 != null) {
                i11 = AbstractC7125a.f22444d;
                ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView != null) {
                    i11 = AbstractC7125a.f22445e;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC7125a.f22446f;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C14273d((ConstraintLayout) view, aerButton, aerButton2, imageView, textView, textView2);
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
        return this.f42124a;
    }
}
