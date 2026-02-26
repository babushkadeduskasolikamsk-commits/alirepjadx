package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.C8340e;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.io.IOException;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import p309iv.C16870c;

/* renamed from: com.bumptech.glide.load.resource.bitmap.e */
/* loaded from: classes4.dex */
public final class C8401e implements InterfaceC14302f {

    /* renamed from: a */
    public final InterfaceC8339d f25943a = new C8340e();

    @Override // p197ev.InterfaceC14302f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo31646a(Object obj, C14301e c14301e) {
        return m31694d(C8399d.m31673a(obj), c14301e);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC8365s mo31647b(Object obj, int i11, int i12, C14301e c14301e) {
        return m31693c(C8399d.m31673a(obj), i11, i12, c14301e);
    }

    /* renamed from: c */
    public InterfaceC8365s m31693c(ImageDecoder.Source source, int i11, int i12, C14301e c14301e) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C16870c(i11, i12, c14301e));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new C8403f(bitmapDecodeBitmap, this.f25943a);
    }

    /* renamed from: d */
    public boolean m31694d(ImageDecoder.Source source, C14301e c14301e) {
        return true;
    }
}
