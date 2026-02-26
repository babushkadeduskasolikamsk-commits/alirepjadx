package xd0;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fusion.p228ds.atom.laimonFresh.CheckView;
import fusion.p228ds.atom.laimonFresh.LFCheckBoxView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import wd0.AbstractC22735c;

/* renamed from: xd0.c */
/* loaded from: classes6.dex */
public final class C22976c implements InterfaceC17429a {

    /* renamed from: a */
    public final LFCheckBoxView f68234a;

    /* renamed from: b */
    public final TextView f68235b;

    /* renamed from: c */
    public final CheckView f68236c;

    /* renamed from: d */
    public final ConstraintLayout f68237d;

    /* renamed from: e */
    public final TextView f68238e;

    public C22976c(LFCheckBoxView lFCheckBoxView, TextView textView, CheckView checkView, ConstraintLayout constraintLayout, TextView textView2) {
        this.f68234a = lFCheckBoxView;
        this.f68235b = textView;
        this.f68236c = checkView;
        this.f68237d = constraintLayout;
        this.f68238e = textView2;
    }

    /* renamed from: a */
    public static C22976c m72826a(View view) {
        int i11 = AbstractC22735c.f67545f;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC22735c.f67548i;
            CheckView checkView = (CheckView) AbstractC17430b.m56959a(view, i11);
            if (checkView != null) {
                i11 = AbstractC22735c.f67551l;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC22735c.f67555p;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        return new C22976c((LFCheckBoxView) view, textView, checkView, constraintLayout, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LFCheckBoxView getRoot() {
        return this.f68234a;
    }
}
