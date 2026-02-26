package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.InterfaceC8361o;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.y */
/* loaded from: classes.dex */
public final class C8422y implements InterfaceC8365s, InterfaceC8361o {

    /* renamed from: a */
    public final Resources f25988a;

    /* renamed from: b */
    public final InterfaceC8365s f25989b;

    public C8422y(Resources resources, InterfaceC8365s interfaceC8365s) {
        this.f25988a = (Resources) AbstractC21945k.m70053d(resources);
        this.f25989b = (InterfaceC8365s) AbstractC21945k.m70053d(interfaceC8365s);
    }

    /* renamed from: d */
    public static InterfaceC8365s m31753d(Resources resources, InterfaceC8365s interfaceC8365s) {
        if (interfaceC8365s == null) {
            return null;
        }
        return new C8422y(resources, interfaceC8365s);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8361o
    /* renamed from: a */
    public void mo31593a() {
        InterfaceC8365s interfaceC8365s = this.f25989b;
        if (interfaceC8365s instanceof InterfaceC8361o) {
            ((InterfaceC8361o) interfaceC8365s).mo31593a();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f25988a, (Bitmap) this.f25989b.get());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return this.f25989b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public void mo31592l() {
        this.f25989b.mo31592l();
    }
}
