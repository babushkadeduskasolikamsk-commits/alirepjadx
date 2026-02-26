package androidx.camera.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.view.ScreenFlashView;
import androidx.camera.view.internal.ScreenFlashUiInfo;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public final class ScreenFlashView extends View {

    /* renamed from: a */
    public CameraController f4685a;

    /* renamed from: b */
    public Window f4686b;

    /* renamed from: c */
    public ImageCapture.InterfaceC0943i f4687c;

    /* renamed from: androidx.camera.view.ScreenFlashView$a */
    public class C1361a implements ImageCapture.InterfaceC0943i {

        /* renamed from: a */
        public float f4688a;

        /* renamed from: b */
        public ValueAnimator f4689b;

        public C1361a() {
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0943i
        /* renamed from: a */
        public void mo3656a(long j11, final ImageCapture.InterfaceC0944j interfaceC0944j) {
            AbstractC0967c1.m3806a("ScreenFlashView", "ScreenFlash#apply");
            this.f4688a = ScreenFlashView.this.getBrightness();
            ScreenFlashView.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f4689b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ScreenFlashView screenFlashView = ScreenFlashView.this;
            Objects.requireNonNull(interfaceC0944j);
            this.f4689b = screenFlashView.m5357e(new Runnable() { // from class: b2.b0
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0944j.mo3210a();
                }
            });
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0943i
        public void clear() {
            AbstractC0967c1.m3806a("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
            ValueAnimator valueAnimator = this.f4689b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f4689b = null;
            }
            ScreenFlashView.this.setAlpha(0.0f);
            ScreenFlashView.this.setBrightness(this.f4688a);
        }
    }

    /* renamed from: androidx.camera.view.ScreenFlashView$b */
    public class C1362b implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ Runnable f4691a;

        public C1362b(Runnable runnable) {
            this.f4691a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC0967c1.m3806a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f4691a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public ScreenFlashView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m5353a(ScreenFlashView screenFlashView, ValueAnimator valueAnimator) {
        screenFlashView.getClass();
        AbstractC0967c1.m3806a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        screenFlashView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f4686b;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        AbstractC0967c1.m3808c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f11) {
        if (this.f4686b == null) {
            AbstractC0967c1.m3808c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f11)) {
            AbstractC0967c1.m3808c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f4686b.getAttributes();
        attributes.screenBrightness = f11;
        this.f4686b.setAttributes(attributes);
        AbstractC0967c1.m3806a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(ImageCapture.InterfaceC0943i interfaceC0943i) {
        CameraController cameraController = this.f4685a;
        if (cameraController == null) {
            AbstractC0967c1.m3806a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
        } else {
            cameraController.m5298I(new ScreenFlashUiInfo(ScreenFlashUiInfo.ProviderType.SCREEN_FLASH_VIEW, interfaceC0943i));
        }
    }

    /* renamed from: e */
    public final ValueAnimator m5357e(Runnable runnable) {
        AbstractC0967c1.m3806a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b2.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScreenFlashView.m5353a(this.f11637a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C1362b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    /* renamed from: f */
    public final void m5358f(Window window) {
        if (this.f4686b != window) {
            this.f4687c = window == null ? null : new C1361a();
        }
    }

    @Nullable
    @UiThread
    public ImageCapture.InterfaceC0943i getScreenFlash() {
        return this.f4687c;
    }

    @RestrictTo
    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    @UiThread
    public void setController(@Nullable CameraController cameraController) {
        AbstractC1116o.m4401a();
        CameraController cameraController2 = this.f4685a;
        if (cameraController2 != null && cameraController2 != cameraController) {
            setScreenFlashUiInfo(null);
        }
        this.f4685a = cameraController;
        if (cameraController == null) {
            return;
        }
        if (cameraController.m5327o() == 3 && this.f4686b == null) {
            throw new IllegalStateException("No window set despite setting FLASH_MODE_SCREEN in CameraController");
        }
        setScreenFlashUiInfo(getScreenFlash());
    }

    @UiThread
    public void setScreenFlashWindow(@Nullable Window window) {
        AbstractC1116o.m4401a();
        m5358f(window);
        this.f4686b = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public ScreenFlashView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @UiThread
    public ScreenFlashView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public ScreenFlashView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }
}
