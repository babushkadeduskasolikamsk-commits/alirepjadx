package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import p375kv.C18789h;

/* renamed from: com.bumptech.glide.load.resource.bitmap.a0 */
/* loaded from: classes.dex */
public class C8394a0 implements InterfaceC14302f {

    /* renamed from: a */
    public final C18789h f25924a;

    /* renamed from: b */
    public final InterfaceC8339d f25925b;

    public C8394a0(C18789h c18789h, InterfaceC8339d interfaceC8339d) {
        this.f25924a = c18789h;
        this.f25925b = interfaceC8339d;
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(Uri uri, int i11, int i12, C14301e c14301e) {
        InterfaceC8365s interfaceC8365sMo31647b = this.f25924a.mo31647b(uri, i11, i12, c14301e);
        if (interfaceC8365sMo31647b == null) {
            return null;
        }
        return AbstractC8415r.m31734a(this.f25925b, (Drawable) interfaceC8365sMo31647b.get(), i11, i12);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(Uri uri, C14301e c14301e) {
        return "android.resource".equals(uri.getScheme());
    }
}
