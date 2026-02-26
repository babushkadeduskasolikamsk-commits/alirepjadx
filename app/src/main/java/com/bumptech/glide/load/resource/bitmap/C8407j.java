package com.bumptech.glide.load.resource.bitmap;

import android.graphics.ImageDecoder;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import java.nio.ByteBuffer;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;

/* renamed from: com.bumptech.glide.load.resource.bitmap.j */
/* loaded from: classes4.dex */
public final class C8407j implements InterfaceC14302f {

    /* renamed from: a */
    public final C8401e f25948a = new C8401e();

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(ByteBuffer byteBuffer, int i11, int i12, C14301e c14301e) {
        return this.f25948a.m31693c(ImageDecoder.createSource(byteBuffer), i11, i12, c14301e);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(ByteBuffer byteBuffer, C14301e c14301e) {
        return true;
    }
}
