package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import p197ev.InterfaceC14304h;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.g */
/* loaded from: classes.dex */
public abstract class AbstractC8404g implements InterfaceC14304h {
    @Override // p197ev.InterfaceC14304h
    /* renamed from: a */
    public final InterfaceC8365s mo31700a(Context context, InterfaceC8365s interfaceC8365s, int i11, int i12) {
        if (!AbstractC21946l.m70076v(i11, i12)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i11 + " or height: " + i12 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        InterfaceC8339d interfaceC8339dM31217f = ComponentCallbacks2C8299c.m31203c(context).m31217f();
        Bitmap bitmap = (Bitmap) interfaceC8365s.get();
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getWidth();
        }
        if (i12 == Integer.MIN_VALUE) {
            i12 = bitmap.getHeight();
        }
        Bitmap bitmapMo15775b = mo15775b(interfaceC8339dM31217f, bitmap, i11, i12);
        return bitmap.equals(bitmapMo15775b) ? interfaceC8365s : C8403f.m31698d(bitmapMo15775b, interfaceC8339dM31217f);
    }

    /* renamed from: b */
    public abstract Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12);
}
