package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.h */
/* loaded from: classes4.dex */
public final class C20832h implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61637a;

    /* renamed from: b */
    public final ImageButton f61638b;

    /* renamed from: c */
    public final TextView f61639c;

    /* renamed from: d */
    public final AppCompatEditText f61640d;

    /* renamed from: e */
    public final ConstraintLayout f61641e;

    /* renamed from: f */
    public final TextView f61642f;

    public C20832h(View view, ImageButton imageButton, TextView textView, AppCompatEditText appCompatEditText, ConstraintLayout constraintLayout, TextView textView2) {
        this.f61637a = view;
        this.f61638b = imageButton;
        this.f61639c = textView;
        this.f61640d = appCompatEditText;
        this.f61641e = constraintLayout;
        this.f61642f = textView2;
    }

    /* renamed from: a */
    public static C20832h m66701a(View view) {
        int i11 = AbstractC17782f.f52891a;
        ImageButton imageButton = (ImageButton) AbstractC17430b.m56959a(view, i11);
        if (imageButton != null) {
            i11 = AbstractC17782f.f52919o;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC17782f.f52941z;
                AppCompatEditText appCompatEditText = (AppCompatEditText) AbstractC17430b.m56959a(view, i11);
                if (appCompatEditText != null) {
                    i11 = AbstractC17782f.f52851A;
                    ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                    if (constraintLayout != null) {
                        i11 = AbstractC17782f.f52881Q;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C20832h(view, imageButton, textView, appCompatEditText, constraintLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20832h m66702b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52963p, viewGroup);
        return m66701a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61637a;
    }
}
