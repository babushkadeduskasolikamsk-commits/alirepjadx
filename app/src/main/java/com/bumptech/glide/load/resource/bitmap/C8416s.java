package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.security.MessageDigest;
import p197ev.InterfaceC14304h;

/* renamed from: com.bumptech.glide.load.resource.bitmap.s */
/* loaded from: classes.dex */
public class C8416s implements InterfaceC14304h {

    /* renamed from: b */
    public final InterfaceC14304h f25967b;

    /* renamed from: c */
    public final boolean f25968c;

    public C8416s(InterfaceC14304h interfaceC14304h, boolean z11) {
        this.f25967b = interfaceC14304h;
        this.f25968c = z11;
    }

    @Override // p197ev.InterfaceC14304h
    /* renamed from: a */
    public InterfaceC8365s mo31700a(Context context, InterfaceC8365s interfaceC8365s, int i11, int i12) {
        InterfaceC8339d interfaceC8339dM31217f = ComponentCallbacks2C8299c.m31203c(context).m31217f();
        Drawable drawable = (Drawable) interfaceC8365s.get();
        InterfaceC8365s interfaceC8365sM31734a = AbstractC8415r.m31734a(interfaceC8339dM31217f, drawable, i11, i12);
        if (interfaceC8365sM31734a != null) {
            InterfaceC8365s interfaceC8365sMo31700a = this.f25967b.mo31700a(context, interfaceC8365sM31734a, i11, i12);
            if (!interfaceC8365sMo31700a.equals(interfaceC8365sM31734a)) {
                return m31737c(context, interfaceC8365sMo31700a);
            }
            interfaceC8365sMo31700a.mo31592l();
            return interfaceC8365s;
        }
        if (!this.f25968c) {
            return interfaceC8365s;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    /* renamed from: c */
    public final InterfaceC8365s m31737c(Context context, InterfaceC8365s interfaceC8365s) {
        return C8422y.m31753d(context.getResources(), interfaceC8365s);
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C8416s) {
            return this.f25967b.equals(((C8416s) obj).f25967b);
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return this.f25967b.hashCode();
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f25967b.updateDiskCacheKey(messageDigest);
    }

    /* renamed from: b */
    public InterfaceC14304h m31736b() {
        return this;
    }
}
