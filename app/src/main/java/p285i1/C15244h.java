package p285i1;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ImageCapture;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i1.h */
/* loaded from: classes3.dex */
public final class C15244h implements ImageCapture.InterfaceC0943i {

    /* renamed from: e */
    public static final a f45151e = new a(null);

    /* renamed from: a */
    public final ImageCapture.InterfaceC0943i f45152a;

    /* renamed from: b */
    public final Object f45153b;

    /* renamed from: c */
    public boolean f45154c;

    /* renamed from: d */
    public ImageCapture.InterfaceC0944j f45155d;

    /* renamed from: i1.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C15244h m53118a(ImageCapture.InterfaceC0943i interfaceC0943i) {
            return new C15244h(interfaceC0943i, null);
        }

        public a() {
        }
    }

    public /* synthetic */ C15244h(ImageCapture.InterfaceC0943i interfaceC0943i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0943i);
    }

    /* renamed from: c */
    public static final void m53112c(C15244h this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f45153b) {
            try {
                if (this$0.f45155d == null) {
                    AbstractC0967c1.m3817l("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                this$0.m53115e();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public static final C15244h m53113g(ImageCapture.InterfaceC0943i interfaceC0943i) {
        return f45151e.m53118a(interfaceC0943i);
    }

    @Override // androidx.camera.core.ImageCapture.InterfaceC0943i
    /* renamed from: a */
    public void mo3656a(long j11, ImageCapture.InterfaceC0944j screenFlashListener) {
        Unit unit;
        Intrinsics.checkNotNullParameter(screenFlashListener, "screenFlashListener");
        synchronized (this.f45153b) {
            this.f45154c = true;
            this.f45155d = screenFlashListener;
            Unit unit2 = Unit.INSTANCE;
        }
        ImageCapture.InterfaceC0943i interfaceC0943i = this.f45152a;
        if (interfaceC0943i != null) {
            interfaceC0943i.mo3656a(j11, new ImageCapture.InterfaceC0944j() { // from class: i1.g
                @Override // androidx.camera.core.ImageCapture.InterfaceC0944j
                /* renamed from: a */
                public final void mo3210a() {
                    C15244h.m53112c(this.f45150a);
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            AbstractC0967c1.m3808c("ScreenFlashWrapper", "apply: screenFlash is null!");
            m53115e();
        }
    }

    @Override // androidx.camera.core.ImageCapture.InterfaceC0943i
    public void clear() {
        m53114d();
    }

    /* renamed from: d */
    public final void m53114d() {
        Unit unit;
        synchronized (this.f45153b) {
            try {
                if (this.f45154c) {
                    ImageCapture.InterfaceC0943i interfaceC0943i = this.f45152a;
                    if (interfaceC0943i != null) {
                        interfaceC0943i.clear();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        AbstractC0967c1.m3808c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    AbstractC0967c1.m3817l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f45154c = false;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public final void m53115e() {
        synchronized (this.f45153b) {
            try {
                ImageCapture.InterfaceC0944j interfaceC0944j = this.f45155d;
                if (interfaceC0944j != null) {
                    interfaceC0944j.mo3210a();
                }
                this.f45155d = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final void m53116f() {
        m53115e();
        m53114d();
    }

    /* renamed from: h */
    public final ImageCapture.InterfaceC0943i m53117h() {
        return this.f45152a;
    }

    public C15244h(ImageCapture.InterfaceC0943i interfaceC0943i) {
        this.f45152a = interfaceC0943i;
        this.f45153b = new Object();
    }
}
