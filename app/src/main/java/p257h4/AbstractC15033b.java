package p257h4;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* renamed from: h4.b */
/* loaded from: classes3.dex */
public abstract class AbstractC15033b {

    /* renamed from: a */
    public Animatable2.AnimationCallback f44471a;

    /* renamed from: h4.b$a */
    public class a extends Animatable2.AnimationCallback {
        public a() {
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            AbstractC15033b.this.mo38465b(drawable);
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            AbstractC15033b.this.mo38466c(drawable);
        }
    }

    /* renamed from: a */
    public Animatable2.AnimationCallback m52519a() {
        if (this.f44471a == null) {
            this.f44471a = new a();
        }
        return this.f44471a;
    }

    /* renamed from: b */
    public void mo38465b(Drawable drawable) {
    }

    /* renamed from: c */
    public void mo38466c(Drawable drawable) {
    }
}
