package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC8361o;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.f */
/* loaded from: classes.dex */
public class C8403f implements InterfaceC8365s, InterfaceC8361o {

    /* renamed from: a */
    public final Bitmap f25945a;

    /* renamed from: b */
    public final InterfaceC8339d f25946b;

    public C8403f(Bitmap bitmap, InterfaceC8339d interfaceC8339d) {
        this.f25945a = (Bitmap) AbstractC21945k.m70054e(bitmap, "Bitmap must not be null");
        this.f25946b = (InterfaceC8339d) AbstractC21945k.m70054e(interfaceC8339d, "BitmapPool must not be null");
    }

    /* renamed from: d */
    public static C8403f m31698d(Bitmap bitmap, InterfaceC8339d interfaceC8339d) {
        if (bitmap == null) {
            return null;
        }
        return new C8403f(bitmap, interfaceC8339d);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8361o
    /* renamed from: a */
    public void mo31593a() {
        this.f25945a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f25945a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return AbstractC21946l.m70063i(this.f25945a);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public void mo31592l() {
        this.f25946b.mo31455b(this.f25945a);
    }
}
