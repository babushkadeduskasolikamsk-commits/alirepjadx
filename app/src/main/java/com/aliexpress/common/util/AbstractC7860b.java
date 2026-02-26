package com.aliexpress.common.util;

import com.aliexpress.service.utils.AbstractC8190i;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.aliexpress.common.util.b */
/* loaded from: classes4.dex */
public abstract class AbstractC7860b {
    /* renamed from: a */
    public static boolean m29430a(File file) {
        try {
            return new DefaultImageHeaderParser().mo31343c(new FileInputStream(file)) == ImageHeaderParser.ImageType.WEBP;
        } catch (FileNotFoundException e11) {
            AbstractC8190i.m30865c("BitmapUtil", e11.getMessage(), new Object[0]);
            return false;
        } catch (IOException e12) {
            AbstractC8190i.m30865c("BitmapUtil", e12.getMessage(), new Object[0]);
            return false;
        }
    }
}
