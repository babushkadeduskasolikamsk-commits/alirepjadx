package i80;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yandex.pay.AbstractC13773j;
import com.yandex.pay.AbstractC13774k;
import com.yandex.pay.wigets.button.YPayButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: i80.b */
/* loaded from: classes4.dex */
public final class C15330b implements InterfaceC17429a {

    /* renamed from: a */
    public final View f45348a;

    /* renamed from: b */
    public final YPayButton f45349b;

    public C15330b(View view, YPayButton yPayButton) {
        this.f45348a = view;
        this.f45349b = yPayButton;
    }

    /* renamed from: a */
    public static C15330b m53323a(View view) {
        int i11 = AbstractC13773j.f41066g;
        YPayButton yPayButton = (YPayButton) AbstractC17430b.m56959a(view, i11);
        if (yPayButton != null) {
            return new C15330b(view, yPayButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C15330b m53324b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC13774k.f41068b, viewGroup);
        return m53323a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f45348a;
    }
}
