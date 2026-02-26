package p054c8;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.AbstractC8404g;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import p700w7.InterfaceC22685b;

/* renamed from: c8.c */
/* loaded from: classes4.dex */
public class C3626c extends AbstractC8404g {

    /* renamed from: b */
    public WeakReference f12453b;

    public C3626c(InterfaceC22685b interfaceC22685b) {
        if (interfaceC22685b == null) {
            throw new NullPointerException("PainterTransformation can not be null");
        }
        if (TextUtils.isEmpty(interfaceC22685b.m72261a())) {
            throw new IllegalArgumentException("PainterTransformation getID can not be null");
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        this.f12453b = new WeakReference(interfaceC8339d);
        throw null;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3626c) {
            throw null;
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        throw null;
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw null;
    }
}
