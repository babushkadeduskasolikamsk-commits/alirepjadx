package com.bumptech.glide.load.resource.bitmap;

import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import tv.AbstractC21935a;

/* renamed from: com.bumptech.glide.load.resource.bitmap.t */
/* loaded from: classes.dex */
public final class C8417t implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo31341a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public int mo31342b(ByteBuffer byteBuffer, InterfaceC8337b interfaceC8337b) {
        return mo31344d(AbstractC21935a.m70034g(byteBuffer), interfaceC8337b);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public ImageHeaderParser.ImageType mo31343c(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: d */
    public int mo31344d(InputStream inputStream, InterfaceC8337b interfaceC8337b) {
        int iM9396o = new ExifInterface(inputStream).m9396o("Orientation", 1);
        if (iM9396o == 0) {
            return -1;
        }
        return iM9396o;
    }
}
