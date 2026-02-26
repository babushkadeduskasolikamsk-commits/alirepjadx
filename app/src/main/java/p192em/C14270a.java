package p192em;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.notifications.onboarding.AbstractC7125a;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: em.a */
/* loaded from: classes4.dex */
public final class C14270a implements InterfaceC17429a {

    /* renamed from: a */
    public final RelativeLayout f42114a;

    /* renamed from: b */
    public final CheckBox f42115b;

    /* renamed from: c */
    public final AerButton f42116c;

    /* renamed from: d */
    public final ImageView f42117d;

    /* renamed from: e */
    public final TextView f42118e;

    /* renamed from: f */
    public final TextView f42119f;

    public C14270a(RelativeLayout relativeLayout, CheckBox checkBox, AerButton aerButton, ImageView imageView, TextView textView, TextView textView2) {
        this.f42114a = relativeLayout;
        this.f42115b = checkBox;
        this.f42116c = aerButton;
        this.f42117d = imageView;
        this.f42118e = textView;
        this.f42119f = textView2;
    }

    /* renamed from: a */
    public static C14270a m50360a(View view) {
        int i11 = AbstractC7125a.f22441a;
        CheckBox checkBox = (CheckBox) AbstractC17430b.m56959a(view, i11);
        if (checkBox != null) {
            i11 = AbstractC7125a.f22442b;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC7125a.f22444d;
                ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView != null) {
                    i11 = AbstractC7125a.f22445e;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC7125a.f22446f;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C14270a((RelativeLayout) view, checkBox, aerButton, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f42114a;
    }
}
