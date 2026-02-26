package i80;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yandex.pay.AbstractC13773j;
import com.yandex.pay.AbstractC13774k;
import com.yandex.pay.core.widgets.buttons.MainButton;
import com.yandex.pay.core.widgets.view.BoxLoaderView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: i80.a */
/* loaded from: classes4.dex */
public final class C15329a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f45341a;

    /* renamed from: b */
    public final MainButton f45342b;

    /* renamed from: c */
    public final ImageView f45343c;

    /* renamed from: d */
    public final BoxLoaderView f45344d;

    /* renamed from: e */
    public final TextView f45345e;

    /* renamed from: f */
    public final TextView f45346f;

    /* renamed from: g */
    public final ImageView f45347g;

    public C15329a(ConstraintLayout constraintLayout, MainButton mainButton, ImageView imageView, BoxLoaderView boxLoaderView, TextView textView, TextView textView2, ImageView imageView2) {
        this.f45341a = constraintLayout;
        this.f45342b = mainButton;
        this.f45343c = imageView;
        this.f45344d = boxLoaderView;
        this.f45345e = textView;
        this.f45346f = textView2;
        this.f45347g = imageView2;
    }

    /* renamed from: a */
    public static C15329a m53319a(View view) {
        int i11 = AbstractC13773j.f41060a;
        MainButton mainButton = (MainButton) AbstractC17430b.m56959a(view, i11);
        if (mainButton != null) {
            i11 = AbstractC13773j.f41061b;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC13773j.f41062c;
                BoxLoaderView boxLoaderView = (BoxLoaderView) AbstractC17430b.m56959a(view, i11);
                if (boxLoaderView != null) {
                    i11 = AbstractC13773j.f41063d;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC13773j.f41064e;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC13773j.f41065f;
                            ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView2 != null) {
                                return new C15329a((ConstraintLayout) view, mainButton, imageView, boxLoaderView, textView, textView2, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C15329a m53320c(LayoutInflater layoutInflater) {
        return m53321d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C15329a m53321d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC13774k.f41067a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m53319a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f45341a;
    }
}
