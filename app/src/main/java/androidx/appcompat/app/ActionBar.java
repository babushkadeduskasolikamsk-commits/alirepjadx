package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p378l0.AbstractC18824j;
import p503q0.AbstractC20332b;

/* loaded from: classes3.dex */
public abstract class ActionBar {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DisplayOptions {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NavigationMode {
    }

    /* renamed from: A */
    public abstract void mo1277A(CharSequence charSequence);

    /* renamed from: B */
    public abstract void mo1278B();

    /* renamed from: C */
    public AbstractC20332b mo1279C(AbstractC20332b.a aVar) {
        return null;
    }

    /* renamed from: f */
    public boolean mo1280f() {
        return false;
    }

    /* renamed from: g */
    public abstract boolean mo1281g();

    /* renamed from: h */
    public abstract void mo1282h(boolean z11);

    /* renamed from: i */
    public abstract int mo1283i();

    /* renamed from: j */
    public abstract Context mo1284j();

    /* renamed from: k */
    public abstract void mo1285k();

    /* renamed from: l */
    public boolean mo1286l() {
        return false;
    }

    /* renamed from: m */
    public void mo1287m(Configuration configuration) {
    }

    /* renamed from: n */
    public void mo1288n() {
    }

    /* renamed from: o */
    public abstract boolean mo1289o(int i11, KeyEvent keyEvent);

    /* renamed from: p */
    public boolean mo1290p(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: q */
    public boolean mo1291q() {
        return false;
    }

    /* renamed from: r */
    public abstract void mo1292r(Drawable drawable);

    /* renamed from: s */
    public abstract void mo1293s(boolean z11);

    /* renamed from: t */
    public abstract void mo1294t(boolean z11);

    /* renamed from: u */
    public abstract void mo1295u(boolean z11);

    /* renamed from: v */
    public abstract void mo1296v(Drawable drawable);

    /* renamed from: w */
    public abstract void mo1297w(boolean z11);

    /* renamed from: x */
    public abstract void mo1298x(CharSequence charSequence);

    /* renamed from: y */
    public abstract void mo1299y(int i11);

    /* renamed from: z */
    public abstract void mo1300z(CharSequence charSequence);

    /* renamed from: androidx.appcompat.app.ActionBar$a */
    public static class C0479a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f1260a;

        public C0479a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1260a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54873t);
            this.f1260a = typedArrayObtainStyledAttributes.getInt(AbstractC18824j.f54878u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0479a(int i11, int i12) {
            super(i11, i12);
            this.f1260a = 8388627;
        }

        public C0479a(C0479a c0479a) {
            super((ViewGroup.MarginLayoutParams) c0479a);
            this.f1260a = 0;
            this.f1260a = c0479a.f1260a;
        }

        public C0479a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1260a = 0;
        }
    }
}
