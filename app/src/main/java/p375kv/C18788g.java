package p375kv;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC8365s;

/* renamed from: kv.g */
/* loaded from: classes4.dex */
public final class C18788g extends AbstractC18786e {
    public C18788g(Drawable drawable) {
        super(drawable);
    }

    /* renamed from: d */
    public static InterfaceC8365s m60457d(Drawable drawable) {
        if (drawable != null) {
            return new C18788g(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return this.f54418a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return Math.max(1, this.f54418a.getIntrinsicWidth() * this.f54418a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public void mo31592l() {
    }
}
