package com.aliexpress.aer.core.mediapicker.processor;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.exifinterface.media.ExifInterface;
import com.aliexpress.aer.core.mediapicker.processor.ImageProcessor;
import hc0.AbstractC15098b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.TimeoutKt;
import p271hi.AbstractC15140d;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/io/File;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mediapicker.processor.ImageProcessor$compressImage$2", m58029f = "ImageProcessor.kt", m58030i = {}, m58031l = {17}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ImageProcessor$compressImage$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super File>, Object> {
    final /* synthetic */ File $file;
    final /* synthetic */ int $maxFileSizeInMb;
    int label;
    final /* synthetic */ ImageProcessor this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/io/File;"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.mediapicker.processor.ImageProcessor$compressImage$2$1", m58029f = "ImageProcessor.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.mediapicker.processor.ImageProcessor$compressImage$2$1 */
    public static final class C49311 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super File>, Object> {
        final /* synthetic */ File $file;
        final /* synthetic */ int $maxFileSizeInMb;
        int label;
        final /* synthetic */ ImageProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C49311(File file, ImageProcessor imageProcessor, int i11, Continuation<? super C49311> continuation) {
            super(2, continuation);
            this.$file = file;
            this.this$0 = imageProcessor;
            this.$maxFileSizeInMb = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C49311(this.$file, this.this$0, this.$maxFileSizeInMb, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!AbstractC15140d.m52872a(this.$file)) {
                C21415i c21415iM68740b = C21415i.m68740b();
                String name = this.$file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                c21415iM68740b.m68743e(new ImageProcessor.FileToCompressWrongFormatException(name));
                return null;
            }
            String strM9393m = new ExifInterface(this.$file).m9393m("Orientation");
            int iM20439e = this.this$0.m20439e(this.$maxFileSizeInMb);
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.$file.getAbsolutePath());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i11 = 100;
            bitmapDecodeFile.compress(ImageProcessor.f17461b, 100, byteArrayOutputStream);
            while (byteArrayOutputStream.size() > iM20439e) {
                int size = byteArrayOutputStream.size() / iM20439e;
                int i12 = (4 > size || size > Integer.MAX_VALUE) ? (2 > size || size >= 4) ? 5 : 10 : 80;
                i11 -= (i11 <= 0 || i11 - i12 >= 0) ? i12 : 5;
                if (i11 <= 0) {
                    C21415i.m68740b().m68743e(new ImageProcessor.ImageIsTooLargeForCompressException(byteArrayOutputStream.size() / 1024));
                    bitmapDecodeFile.recycle();
                    AbstractC15098b.m52762j(byteArrayOutputStream);
                    return null;
                }
                byteArrayOutputStream.reset();
                bitmapDecodeFile.compress(ImageProcessor.f17461b, i11, byteArrayOutputStream);
            }
            bitmapDecodeFile.recycle();
            AbstractC15098b.m52762j(byteArrayOutputStream);
            ImageProcessor imageProcessor = this.this$0;
            String name2 = this.$file.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            File file = new File(this.$file.getParent(), imageProcessor.m20440f(name2, ImageProcessor.f17461b));
            this.$file.renameTo(file);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            FilesKt.writeBytes(file, byteArray);
            if (strM9393m != null) {
                ExifInterface exifInterface = new ExifInterface(file);
                exifInterface.m9386i0("Orientation", strM9393m);
                exifInterface.m9380d0();
            }
            return file;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super File> continuation) {
            return ((C49311) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageProcessor$compressImage$2(File file, ImageProcessor imageProcessor, int i11, Continuation<? super ImageProcessor$compressImage$2> continuation) {
        super(2, continuation);
        this.$file = file;
        this.this$0 = imageProcessor;
        this.$maxFileSizeInMb = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageProcessor$compressImage$2(this.$file, this.this$0, this.$maxFileSizeInMb, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        C49311 c49311 = new C49311(this.$file, this.this$0, this.$maxFileSizeInMb, null);
        this.label = 1;
        Object objM58310e = TimeoutKt.m58310e(5000L, c49311, this);
        return objM58310e == coroutine_suspended ? coroutine_suspended : objM58310e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super File> continuation) {
        return ((ImageProcessor$compressImage$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
