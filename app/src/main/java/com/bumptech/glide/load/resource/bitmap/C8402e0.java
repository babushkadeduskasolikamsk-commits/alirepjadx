package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.e0 */
/* loaded from: classes.dex */
public final class C8402e0 implements InterfaceC14302f {

    /* renamed from: com.bumptech.glide.load.resource.bitmap.e0$a */
    /* loaded from: classes4.dex */
    public static final class a implements InterfaceC8365s {

        /* renamed from: a */
        public final Bitmap f25944a;

        public a(Bitmap bitmap) {
            this.f25944a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f25944a;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        /* renamed from: b */
        public Class mo31588b() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        public int getSize() {
            return AbstractC21946l.m70063i(this.f25944a);
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        /* renamed from: l */
        public void mo31592l() {
        }
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(Bitmap bitmap, int i11, int i12, C14301e c14301e) {
        return new a(bitmap);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(Bitmap bitmap, C14301e c14301e) {
        return true;
    }
}
