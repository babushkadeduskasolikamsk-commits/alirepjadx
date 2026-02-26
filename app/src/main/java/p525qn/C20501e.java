package p525qn;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.AbstractC0979f0;
import androidx.camera.core.AbstractC1178r0;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.view.InterfaceC2178v;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import com.google.zxing.C12601e;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p030b2.C3259j;
import p525qn.C20501e;
import pn.C20255d;
import q50.C20368a;

/* renamed from: qn.e */
/* loaded from: classes4.dex */
public final class C20501e {

    /* renamed from: h */
    public static final a f60275h = new a(null);

    /* renamed from: a */
    public final Context f60276a;

    /* renamed from: b */
    public final C20255d f60277b;

    /* renamed from: c */
    public final Lazy f60278c;

    /* renamed from: d */
    public ExecutorService f60279d;

    /* renamed from: e */
    public long f60280e;

    /* renamed from: f */
    public boolean f60281f;

    /* renamed from: g */
    public final C20497a f60282g;

    /* renamed from: qn.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: qn.e$b */
    public static final class b implements ImageCapture.InterfaceC0940f {

        /* renamed from: a */
        public final /* synthetic */ Function1 f60283a;

        public b(Function1 function1) {
            this.f60283a = function1;
        }

        /* renamed from: f */
        public static final void m65524f(Function1 function1, Uri uri) {
            function1.invoke(uri);
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0940f
        /* renamed from: a */
        public /* synthetic */ void mo3644a(Bitmap bitmap) {
            AbstractC1178r0.m4689c(this, bitmap);
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0940f
        /* renamed from: b */
        public /* synthetic */ void mo3645b() {
            AbstractC1178r0.m4688b(this);
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0940f
        /* renamed from: c */
        public void mo3646c(ImageCaptureException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            Log.e("CameraControllerTag", "Take picture failed", exception);
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0940f
        /* renamed from: d */
        public void mo3647d(ImageCapture.C0942h outputFileResults) {
            Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
            final Uri uriM3655a = outputFileResults.m3655a();
            if (uriM3655a != null) {
                final Function1 function1 = this.f60283a;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: qn.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20501e.b.m65524f(function1, uriM3655a);
                    }
                });
            }
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0940f
        public /* synthetic */ void onCaptureProcessProgressed(int i11) {
            AbstractC1178r0.m4687a(this, i11);
        }
    }

    public C20501e(Context context, C20255d qrResultHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qrResultHandler, "qrResultHandler");
        this.f60276a = context;
        this.f60277b = qrResultHandler;
        this.f60278c = LazyKt.lazy(new Function0() { // from class: qn.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20501e.m65512c(this.f60273a);
            }
        });
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f60279d = executorServiceNewSingleThreadExecutor;
        this.f60282g = new C20497a();
    }

    /* renamed from: c */
    public static final C3259j m65512c(C20501e c20501e) {
        return new C3259j(c20501e.f60276a);
    }

    /* renamed from: j */
    public static final void m65513j(C20501e c20501e, InterfaceC1197x0 imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        Image imageMo3781J1 = imageProxy.mo3781J1();
        if (imageMo3781J1 == null) {
            return;
        }
        InputImage inputImageM44913a = InputImage.m44913a(imageMo3781J1, imageProxy.mo3780A1().mo3793c());
        Intrinsics.checkNotNullExpressionValue(inputImageM44913a, "fromMediaImage(...)");
        try {
            try {
                if (SystemClock.elapsedRealtime() - c20501e.f60280e > 1000 && !c20501e.f60281f) {
                    c20501e.f60281f = true;
                    Bitmap bitmapM65208e = C20368a.m65199d().m65208e(inputImageM44913a);
                    Intrinsics.checkNotNullExpressionValue(bitmapM65208e, "getUpRightBitmap(...)");
                    C12601e c12601eM65507c = c20501e.f60282g.m65507c(bitmapM65208e);
                    c20501e.f60277b.m64821c(c20501e.f60276a, c12601eM65507c != null ? c12601eM65507c.m45742b() : null);
                    c20501e.f60280e = SystemClock.elapsedRealtime();
                    c20501e.f60281f = false;
                }
                imageProxy.close();
            } catch (MlKitException e11) {
                Log.e("CameraControllerTag", "Could not get bitmap from input image", e11);
                imageProxy.close();
            }
        } catch (Throwable th2) {
            imageProxy.close();
            throw th2;
        }
    }

    /* renamed from: d */
    public final C3259j m65514d() {
        return (C3259j) this.f60278c.getValue();
    }

    /* renamed from: e */
    public final boolean m65515e() {
        return m65514d().m5327o() == 1;
    }

    /* renamed from: f */
    public final void m65516f() {
        this.f60279d.shutdown();
        m65514d().m5317e();
    }

    /* renamed from: g */
    public final void m65517g(boolean z11) {
        m65514d().m5296G(z11 ? 2 : 1);
    }

    /* renamed from: h */
    public final void m65518h(boolean z11) {
        m65514d().m5296G(z11 ? 1 : 2);
    }

    /* renamed from: i */
    public final void m65519i(InterfaceC2178v viewLifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        m65514d().m5295F(this.f60279d, new ImageAnalysis.InterfaceC0932a() { // from class: qn.d
            @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
            /* renamed from: a */
            public /* synthetic */ Size mo3557a() {
                return AbstractC0979f0.m3844a(this);
            }

            @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
            /* renamed from: b */
            public /* synthetic */ int mo3558b() {
                return AbstractC0979f0.m3845b(this);
            }

            @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
            /* renamed from: c */
            public /* synthetic */ void mo3559c(Matrix matrix) {
                AbstractC0979f0.m3846c(this, matrix);
            }

            @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
            /* renamed from: d */
            public final void mo3560d(InterfaceC1197x0 interfaceC1197x0) {
                C20501e.m65513j(this.f60274a, interfaceC1197x0);
            }
        });
        m65514d().m14903a0(viewLifecycleOwner);
        m65514d().m5296G(2);
        m65514d().m5294E(CameraSelector.f3283d);
    }

    /* renamed from: k */
    public final void m65520k(FocusMeteringAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        CameraControl cameraControlM5326n = m65514d().m5326n();
        if (cameraControlM5326n != null) {
            cameraControlM5326n.mo3338j(action);
        }
    }

    /* renamed from: l */
    public final void m65521l(Function1 onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        String str = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/jpeg");
        if (Build.VERSION.SDK_INT > 28) {
            contentValues.put("relative_path", "Pictures/AliexpressRu");
        }
        ImageCapture.C0941g c0941gM3654a = new ImageCapture.C0941g.a(this.f60276a.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues).m3654a();
        Intrinsics.checkNotNullExpressionValue(c0941gM3654a, "build(...)");
        m65514d().m5306Q(c0941gM3654a, this.f60279d, new b(onResult));
    }

    /* renamed from: m */
    public final void m65522m() {
        m65514d().m14904b0();
    }
}
