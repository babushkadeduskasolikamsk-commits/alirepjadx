package androidx.camera.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.AbstractC0986h1;
import androidx.camera.core.C1149l1;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.ViewPort;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.view.AbstractC1365c;
import androidx.camera.view.PreviewView;
import androidx.camera.view.internal.ScreenFlashUiInfo;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;
import p030b2.AbstractC3276y;
import p030b2.C3273v;
import p048c2.C3569a;
import p144d2.AbstractC13948b;
import p175e2.C14119a;

/* loaded from: classes3.dex */
public final class PreviewView extends FrameLayout {

    /* renamed from: p */
    public static final ImplementationMode f4667p = ImplementationMode.PERFORMANCE;

    /* renamed from: a */
    public ImplementationMode f4668a;

    /* renamed from: b */
    public AbstractC1365c f4669b;

    /* renamed from: c */
    public final ScreenFlashView f4670c;

    /* renamed from: d */
    public final C1364b f4671d;

    /* renamed from: e */
    public boolean f4672e;

    /* renamed from: f */
    public final C2141c0 f4673f;

    /* renamed from: g */
    public final AtomicReference f4674g;

    /* renamed from: h */
    public CameraController f4675h;

    /* renamed from: i */
    public C3273v f4676i;

    /* renamed from: j */
    public final C3569a f4677j;

    /* renamed from: k */
    public InterfaceC1012b0 f4678k;

    /* renamed from: l */
    public MotionEvent f4679l;

    /* renamed from: m */
    public final C1360b f4680m;

    /* renamed from: n */
    public final View.OnLayoutChangeListener f4681n;

    /* renamed from: o */
    public final C1149l1.c f4682o;

    public enum ImplementationMode {
        PERFORMANCE(0),
        COMPATIBLE(1);

        private final int mId;

        ImplementationMode(int i11) {
            this.mId = i11;
        }

        public static ImplementationMode fromId(int i11) {
            for (ImplementationMode implementationMode : values()) {
                if (implementationMode.mId == i11) {
                    return implementationMode;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i11);
        }

        public int getId() {
            return this.mId;
        }
    }

    public enum ScaleType {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        private final int mId;

        ScaleType(int i11) {
            this.mId = i11;
        }

        public static ScaleType fromId(int i11) {
            for (ScaleType scaleType : values()) {
                if (scaleType.mId == i11) {
                    return scaleType;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i11);
        }

        public int getId() {
            return this.mId;
        }
    }

    public enum StreamState {
        IDLE,
        STREAMING
    }

    /* renamed from: androidx.camera.view.PreviewView$a */
    public class C1359a implements C1149l1.c {
        public C1359a() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m5351c(C1359a c1359a, C1363a c1363a, CameraInternal cameraInternal) {
            if (AbstractC3269r.m14909a(PreviewView.this.f4674g, c1363a, null)) {
                c1363a.m5366i(StreamState.IDLE);
            }
            c1363a.m5363f();
            cameraInternal.mo2640n().mo4224d(c1363a);
        }

        /* renamed from: d */
        public static /* synthetic */ void m5352d(C1359a c1359a, CameraInternal cameraInternal, SurfaceRequest surfaceRequest, SurfaceRequest.AbstractC0953f abstractC0953f) {
            PreviewView previewView;
            AbstractC1365c abstractC1365c;
            c1359a.getClass();
            AbstractC0967c1.m3806a("PreviewView", "Preview transformation info updated. " + abstractC0953f);
            PreviewView.this.f4671d.m5386r(abstractC0953f, surfaceRequest.m3708p(), cameraInternal.mo2634k().mo3250e() == 0);
            if (abstractC0953f.mo3729d() == -1 || ((abstractC1365c = (previewView = PreviewView.this).f4669b) != null && (abstractC1365c instanceof C1367e))) {
                PreviewView.this.f4672e = true;
            } else {
                previewView.f4672e = false;
            }
            PreviewView.this.m5346e();
        }

        @Override // androidx.camera.core.C1149l1.c
        /* renamed from: a */
        public void mo4609a(final SurfaceRequest surfaceRequest) {
            AbstractC1365c c1367e;
            if (!AbstractC1116o.m4403c()) {
                ContextCompat.m6906j(PreviewView.this.getContext()).execute(new Runnable() { // from class: b2.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.this.f4682o.mo4609a(surfaceRequest);
                    }
                });
                return;
            }
            AbstractC0967c1.m3806a("PreviewView", "Surface requested by Preview.");
            final CameraInternal cameraInternalM3704l = surfaceRequest.m3704l();
            PreviewView.this.f4678k = cameraInternalM3704l.mo2634k();
            PreviewView.this.f4676i.m14911g(cameraInternalM3704l.mo2622e().mo3330f());
            surfaceRequest.m3714v(ContextCompat.m6906j(PreviewView.this.getContext()), new SurfaceRequest.InterfaceC0954g() { // from class: b2.t
                @Override // androidx.camera.core.SurfaceRequest.InterfaceC0954g
                /* renamed from: a */
                public final void mo3732a(SurfaceRequest.AbstractC0953f abstractC0953f) {
                    PreviewView.C1359a.m5352d(this.f11676a, cameraInternalM3704l, surfaceRequest, abstractC0953f);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.m5342f(previewView.f4669b, surfaceRequest, previewView.f4668a)) {
                PreviewView previewView2 = PreviewView.this;
                if (PreviewView.m5343g(surfaceRequest, previewView2.f4668a)) {
                    PreviewView previewView3 = PreviewView.this;
                    c1367e = new C1368f(previewView3, previewView3.f4671d);
                } else {
                    PreviewView previewView4 = PreviewView.this;
                    c1367e = new C1367e(previewView4, previewView4.f4671d);
                }
                previewView2.f4669b = c1367e;
            }
            InterfaceC1012b0 interfaceC1012b0Mo2634k = cameraInternalM3704l.mo2634k();
            PreviewView previewView5 = PreviewView.this;
            final C1363a c1363a = new C1363a(interfaceC1012b0Mo2634k, previewView5.f4673f, previewView5.f4669b);
            PreviewView.this.f4674g.set(c1363a);
            cameraInternalM3704l.mo2640n().mo4223c(ContextCompat.m6906j(PreviewView.this.getContext()), c1363a);
            PreviewView.this.f4669b.mo5394g(surfaceRequest, new AbstractC1365c.a() { // from class: b2.u
                @Override // androidx.camera.view.AbstractC1365c.a
                /* renamed from: a */
                public final void mo5397a() {
                    PreviewView.C1359a.m5351c(this.f11679a, c1363a, cameraInternalM3704l);
                }
            });
            PreviewView previewView6 = PreviewView.this;
            if (previewView6.indexOfChild(previewView6.f4670c) == -1) {
                PreviewView previewView7 = PreviewView.this;
                previewView7.addView(previewView7.f4670c);
            }
            PreviewView.this.getClass();
        }
    }

    /* renamed from: androidx.camera.view.PreviewView$b */
    public class C1360b implements DisplayManager.DisplayListener {
        public C1360b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i11) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i11) {
            Display display = PreviewView.this.getDisplay();
            if (display == null || display.getDisplayId() != i11) {
                return;
            }
            PreviewView.this.m5346e();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i11) {
        }
    }

    @UiThread
    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m5340a(PreviewView previewView, C3569a.c cVar) {
        if (!(cVar instanceof C3569a.c.C23528c)) {
            previewView.getClass();
            return true;
        }
        CameraController cameraController = previewView.f4675h;
        if (cameraController == null) {
            return true;
        }
        cameraController.m5291B(((C3569a.c.C23528c) cVar).m15532a());
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ void m5341b(PreviewView previewView, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        previewView.getClass();
        if (i13 - i11 == i17 - i15 && i14 - i12 == i18 - i16) {
            return;
        }
        previewView.m5346e();
        previewView.m5344c(true);
    }

    /* renamed from: f */
    public static boolean m5342f(AbstractC1365c abstractC1365c, SurfaceRequest surfaceRequest, ImplementationMode implementationMode) {
        return (abstractC1365c instanceof C1367e) && !m5343g(surfaceRequest, implementationMode);
    }

    /* renamed from: g */
    public static boolean m5343g(SurfaceRequest surfaceRequest, ImplementationMode implementationMode) {
        boolean zEquals = surfaceRequest.m3704l().mo2634k().mo3259n().equals("androidx.camera.camera2.legacy");
        boolean z11 = (AbstractC13948b.m49387b(SurfaceViewStretchedQuirk.class) == null && AbstractC13948b.m49387b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (Build.VERSION.SDK_INT <= 24 || zEquals || z11) {
            return true;
        }
        int iOrdinal = implementationMode.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + implementationMode);
    }

    @Nullable
    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    @Nullable
    @UiThread
    private ImageCapture.InterfaceC0943i getScreenFlashInternal() {
        return this.f4670c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i11 = 1;
        if (iOrdinal != 1) {
            i11 = 2;
            if (iOrdinal != 2) {
                i11 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i11;
    }

    private void setScreenFlashUiInfo(ImageCapture.InterfaceC0943i interfaceC0943i) {
        CameraController cameraController = this.f4675h;
        if (cameraController == null) {
            AbstractC0967c1.m3806a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
        } else {
            cameraController.m5298I(new ScreenFlashUiInfo(ScreenFlashUiInfo.ProviderType.PREVIEW_VIEW, interfaceC0943i));
        }
    }

    /* renamed from: c */
    public final void m5344c(boolean z11) {
        AbstractC1116o.m4401a();
        ViewPort viewPort = getViewPort();
        if (this.f4675h == null || viewPort == null || !isAttachedToWindow()) {
            return;
        }
        try {
            this.f4675h.m5316d(getSurfaceProvider(), viewPort);
        } catch (IllegalStateException e11) {
            if (!z11) {
                throw e11;
            }
            AbstractC0967c1.m3809d("PreviewView", e11.toString(), e11);
        }
    }

    /* renamed from: d */
    public ViewPort m5345d(int i11) {
        AbstractC1116o.m4401a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new ViewPort.C0956a(new Rational(getWidth(), getHeight()), i11).m3779c(getViewPortScaleType()).m3778b(getLayoutDirection()).m3777a();
    }

    /* renamed from: e */
    public void m5346e() {
        AbstractC1116o.m4401a();
        if (this.f4669b != null) {
            m5349j();
            this.f4669b.m5395h();
        }
        this.f4676i.m14910f(new Size(getWidth(), getHeight()), getLayoutDirection());
        CameraController cameraController = this.f4675h;
        if (cameraController != null) {
            cameraController.m5314Y(getSensorToViewTransform());
        }
    }

    @Nullable
    @UiThread
    public Bitmap getBitmap() {
        AbstractC1116o.m4401a();
        AbstractC1365c abstractC1365c = this.f4669b;
        if (abstractC1365c == null) {
            return null;
        }
        return abstractC1365c.m5388a();
    }

    @Nullable
    @UiThread
    public CameraController getController() {
        AbstractC1116o.m4401a();
        return this.f4675h;
    }

    @NonNull
    @UiThread
    public ImplementationMode getImplementationMode() {
        AbstractC1116o.m4401a();
        return this.f4668a;
    }

    @NonNull
    @UiThread
    public AbstractC0986h1 getMeteringPointFactory() {
        AbstractC1116o.m4401a();
        return this.f4676i;
    }

    @Nullable
    @TransformExperimental
    public C14119a getOutputTransform() {
        Matrix matrixM5379j;
        AbstractC1116o.m4401a();
        try {
            matrixM5379j = this.f4671d.m5379j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixM5379j = null;
        }
        Rect rectM5378i = this.f4671d.m5378i();
        if (matrixM5379j == null || rectM5378i == null) {
            AbstractC0967c1.m3806a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixM5379j.preConcat(AbstractC1117p.m4406b(rectM5378i));
        if (this.f4669b instanceof C1368f) {
            matrixM5379j.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            AbstractC0967c1.m3817l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new C14119a(matrixM5379j, new Size(rectM5378i.width(), rectM5378i.height()));
    }

    @NonNull
    public LiveData getPreviewStreamState() {
        return this.f4673f;
    }

    @NonNull
    @UiThread
    public ScaleType getScaleType() {
        AbstractC1116o.m4401a();
        return this.f4671d.m5376g();
    }

    @Nullable
    @ExperimentalPreviewViewScreenFlash
    @UiThread
    public ImageCapture.InterfaceC0943i getScreenFlash() {
        return getScreenFlashInternal();
    }

    @Nullable
    @UiThread
    public Matrix getSensorToViewTransform() {
        AbstractC1116o.m4401a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f4671d.m5377h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    @NonNull
    @UiThread
    public C1149l1.c getSurfaceProvider() {
        AbstractC1116o.m4401a();
        return this.f4682o;
    }

    @Nullable
    @UiThread
    public ViewPort getViewPort() {
        AbstractC1116o.m4401a();
        if (getDisplay() == null) {
            return null;
        }
        return m5345d(getDisplay().getRotation());
    }

    /* renamed from: h */
    public final void m5347h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f4680m, new Handler(Looper.getMainLooper()));
    }

    /* renamed from: i */
    public final void m5348i() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f4680m);
    }

    /* renamed from: j */
    public void m5349j() {
        Display display;
        InterfaceC1012b0 interfaceC1012b0;
        if (!this.f4672e || (display = getDisplay()) == null || (interfaceC1012b0 = this.f4678k) == null) {
            return;
        }
        this.f4671d.m5384o(interfaceC1012b0.mo3260o(display.getRotation()), display.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m5347h();
        addOnLayoutChangeListener(this.f4681n);
        AbstractC1365c abstractC1365c = this.f4669b;
        if (abstractC1365c != null) {
            abstractC1365c.mo5391d();
        }
        m5344c(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f4681n);
        AbstractC1365c abstractC1365c = this.f4669b;
        if (abstractC1365c != null) {
            abstractC1365c.mo5392e();
        }
        CameraController cameraController = this.f4675h;
        if (cameraController != null) {
            cameraController.m5318f();
        }
        m5348i();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f4675h == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z11 = motionEvent.getPointerCount() == 1;
        boolean z12 = motionEvent.getAction() == 1;
        boolean z13 = motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z11 || !z12 || !z13) {
            return this.f4677j.m15531f(motionEvent) || super.onTouchEvent(motionEvent);
        }
        this.f4679l = motionEvent;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f4675h != null) {
            MotionEvent motionEvent = this.f4679l;
            float x11 = motionEvent != null ? motionEvent.getX() : getWidth() / 2.0f;
            MotionEvent motionEvent2 = this.f4679l;
            this.f4675h.m5292C(this.f4676i, x11, motionEvent2 != null ? motionEvent2.getY() : getHeight() / 2.0f);
        }
        this.f4679l = null;
        return super.performClick();
    }

    @UiThread
    public void setController(@Nullable CameraController cameraController) {
        AbstractC1116o.m4401a();
        CameraController cameraController2 = this.f4675h;
        if (cameraController2 != null && cameraController2 != cameraController) {
            cameraController2.m5318f();
            setScreenFlashUiInfo(null);
        }
        this.f4675h = cameraController;
        m5344c(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    @UiThread
    public void setImplementationMode(@NonNull ImplementationMode implementationMode) {
        AbstractC1116o.m4401a();
        this.f4668a = implementationMode;
        ImplementationMode implementationMode2 = ImplementationMode.PERFORMANCE;
    }

    @UiThread
    public void setScaleType(@NonNull ScaleType scaleType) {
        AbstractC1116o.m4401a();
        this.f4671d.m5385q(scaleType);
        m5346e();
        m5344c(false);
    }

    @ExperimentalPreviewViewScreenFlash
    public void setScreenFlashOverlayColor(@ColorInt int i11) {
        this.f4670c.setBackgroundColor(i11);
    }

    @UiThread
    public void setScreenFlashWindow(@Nullable Window window) {
        AbstractC1116o.m4401a();
        this.f4670c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    @UiThread
    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        ImplementationMode implementationMode = f4667p;
        this.f4668a = implementationMode;
        C1364b c1364b = new C1364b();
        this.f4671d = c1364b;
        this.f4672e = true;
        this.f4673f = new C2141c0(StreamState.IDLE);
        this.f4674g = new AtomicReference();
        this.f4676i = new C3273v(c1364b);
        this.f4680m = new C1360b();
        this.f4681n = new View.OnLayoutChangeListener() { // from class: b2.p
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
                PreviewView.m5341b(this.f11672a, view, i13, i14, i15, i16, i17, i18, i19, i21);
            }
        };
        this.f4682o = new C1359a();
        AbstractC1116o.m4401a();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC3276y.f11687a, i11, i12);
        ViewCompat.m7302y0(this, context, AbstractC3276y.f11687a, attributeSet, typedArrayObtainStyledAttributes, i11, i12);
        try {
            setScaleType(ScaleType.fromId(typedArrayObtainStyledAttributes.getInteger(AbstractC3276y.f11689c, c1364b.m5376g().getId())));
            setImplementationMode(ImplementationMode.fromId(typedArrayObtainStyledAttributes.getInteger(AbstractC3276y.f11688b, implementationMode.getId())));
            typedArrayObtainStyledAttributes.recycle();
            this.f4677j = new C3569a(context, new C3569a.b() { // from class: b2.q
                @Override // p048c2.C3569a.b
                /* renamed from: a */
                public final boolean mo14908a(C3569a.c cVar) {
                    return PreviewView.m5340a(this.f11673a, cVar);
                }
            });
            if (getBackground() == null) {
                setBackgroundColor(ContextCompat.m6900d(getContext(), R.color.black));
            }
            ScreenFlashView screenFlashView = new ScreenFlashView(context);
            this.f4670c = screenFlashView;
            screenFlashView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
