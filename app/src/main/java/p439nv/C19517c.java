package p439nv;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.C8403f;
import mv.C19244c;
import p197ev.C14301e;

/* renamed from: nv.c */
/* loaded from: classes.dex */
public final class C19517c implements InterfaceC19519e {

    /* renamed from: a */
    public final InterfaceC8339d f57363a;

    /* renamed from: b */
    public final InterfaceC19519e f57364b;

    /* renamed from: c */
    public final InterfaceC19519e f57365c;

    public C19517c(InterfaceC8339d interfaceC8339d, InterfaceC19519e interfaceC19519e, InterfaceC19519e interfaceC19519e2) {
        this.f57363a = interfaceC8339d;
        this.f57364b = interfaceC19519e;
        this.f57365c = interfaceC19519e2;
    }

    @Override // p439nv.InterfaceC19519e
    /* renamed from: a */
    public InterfaceC8365s mo62533a(InterfaceC8365s interfaceC8365s, C14301e c14301e) {
        Drawable drawable = (Drawable) interfaceC8365s.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f57364b.mo62533a(C8403f.m31698d(((BitmapDrawable) drawable).getBitmap(), this.f57363a), c14301e);
        }
        if (drawable instanceof C19244c) {
            return this.f57365c.mo62533a(m62534b(interfaceC8365s), c14301e);
        }
        return null;
    }

    /* renamed from: b */
    public static InterfaceC8365s m62534b(InterfaceC8365s interfaceC8365s) {
        return interfaceC8365s;
    }
}
