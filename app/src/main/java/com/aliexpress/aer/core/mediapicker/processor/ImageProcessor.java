package com.aliexpress.aer.core.mediapicker.processor;

import android.graphics.Bitmap;
import com.p125uc.webview.export.extension.UCCore;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class ImageProcessor implements InterfaceC4932a {

    /* renamed from: a */
    public static final C4930a f17460a = new C4930a(null);

    /* renamed from: b */
    public static final Bitmap.CompressFormat f17461b = Bitmap.CompressFormat.JPEG;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/processor/ImageProcessor$FileToCompressWrongFormatException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "fileName", "", "<init>", "(Ljava/lang/String;)V", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class FileToCompressWrongFormatException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileToCompressWrongFormatException(@NotNull String fileName) {
            super("File \"" + fileName + "\" to be compressed is not an image");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/processor/ImageProcessor$ImageIsTooLargeForCompressException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "imageSizeInKByte", "", "<init>", "(I)V", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ImageIsTooLargeForCompressException extends Exception {
        public ImageIsTooLargeForCompressException(int i11) {
            super("Can not compress image, because image is too large, imageSizeInKBytes = " + i11);
        }
    }

    /* renamed from: com.aliexpress.aer.core.mediapicker.processor.ImageProcessor$a */
    public static final class C4930a {
        public /* synthetic */ C4930a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4930a() {
        }
    }

    @Override // com.aliexpress.aer.core.mediapicker.processor.InterfaceC4932a
    /* renamed from: a */
    public Object mo20438a(File file, int i11, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new ImageProcessor$compressImage$2(file, this, i11, null), continuation);
    }

    /* renamed from: e */
    public final int m20439e(int i11) {
        return i11 * UCCore.VERIFY_POLICY_WITH_MD5;
    }

    /* renamed from: f */
    public final String m20440f(String str, Bitmap.CompressFormat compressFormat) {
        String str2 = StringsKt.substringBeforeLast(str, '.', "") + "_compressed";
        String lowerCase = compressFormat.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return str2 + "." + lowerCase;
    }
}
