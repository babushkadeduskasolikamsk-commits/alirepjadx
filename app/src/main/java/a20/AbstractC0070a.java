package a20;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import androidx.view.BackEventCompat;
import k10.AbstractC17635c;
import p031b3.AbstractC3280a;

/* renamed from: a20.a */
/* loaded from: classes.dex */
public abstract class AbstractC0070a {

    /* renamed from: a */
    public final TimeInterpolator f114a;

    /* renamed from: b */
    public final View f115b;

    /* renamed from: c */
    public final int f116c;

    /* renamed from: d */
    public final int f117d;

    /* renamed from: e */
    public final int f118e;

    /* renamed from: f */
    public BackEventCompat f119f;

    public AbstractC0070a(View view) {
        this.f115b = view;
        Context context = view.getContext();
        this.f114a = AbstractC0078i.m218g(context, AbstractC17635c.f50856Y, AbstractC3280a.m14921a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f116c = AbstractC0078i.m217f(context, AbstractC17635c.f50845N, 300);
        this.f117d = AbstractC0078i.m217f(context, AbstractC17635c.f50849R, 150);
        this.f118e = AbstractC0078i.m217f(context, AbstractC17635c.f50848Q, 100);
    }

    /* renamed from: a */
    public float m163a(float f11) {
        return this.f114a.getInterpolation(f11);
    }

    /* renamed from: b */
    public BackEventCompat m164b() {
        BackEventCompat backEventCompat = this.f119f;
        this.f119f = null;
        return backEventCompat;
    }

    /* renamed from: c */
    public BackEventCompat m165c() {
        BackEventCompat backEventCompat = this.f119f;
        this.f119f = null;
        return backEventCompat;
    }

    /* renamed from: d */
    public void m166d(BackEventCompat backEventCompat) {
        this.f119f = backEventCompat;
    }

    /* renamed from: e */
    public BackEventCompat m167e(BackEventCompat backEventCompat) {
        BackEventCompat backEventCompat2 = this.f119f;
        this.f119f = backEventCompat;
        return backEventCompat2;
    }
}
