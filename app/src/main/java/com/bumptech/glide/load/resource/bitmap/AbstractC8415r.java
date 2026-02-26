package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.C8340e;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.util.concurrent.locks.Lock;

/* renamed from: com.bumptech.glide.load.resource.bitmap.r */
/* loaded from: classes.dex */
public abstract class AbstractC8415r {

    /* renamed from: a */
    public static final InterfaceC8339d f25966a = new a();

    /* renamed from: com.bumptech.glide.load.resource.bitmap.r$a */
    public class a extends C8340e {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C8340e, com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
        /* renamed from: b */
        public void mo31455b(Bitmap bitmap) {
        }
    }

    /* renamed from: a */
    public static InterfaceC8365s m31734a(InterfaceC8339d interfaceC8339d, Drawable drawable, int i11, int i12) {
        Bitmap bitmapM31735b;
        Drawable current = drawable.getCurrent();
        boolean z11 = false;
        if (current instanceof BitmapDrawable) {
            bitmapM31735b = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapM31735b = null;
        } else {
            bitmapM31735b = m31735b(interfaceC8339d, current, i11, i12);
            z11 = true;
        }
        if (!z11) {
            interfaceC8339d = f25966a;
        }
        return C8403f.m31698d(bitmapM31735b, interfaceC8339d);
    }

    /* renamed from: b */
    public static Bitmap m31735b(InterfaceC8339d interfaceC8339d, Drawable drawable, int i11, int i12) {
        if (i11 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                drawable.toString();
            }
            return null;
        }
        if (i12 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                drawable.toString();
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i11 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i12 = drawable.getIntrinsicHeight();
        }
        Lock lockM31682i = AbstractC8400d0.m31682i();
        lockM31682i.lock();
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(i11, i12, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo31456c);
            drawable.setBounds(0, 0, i11, i12);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo31456c;
        } finally {
            lockM31682i.unlock();
        }
    }
}
