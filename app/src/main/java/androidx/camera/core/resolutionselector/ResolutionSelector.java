package androidx.camera.core.resolutionselector;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p504q1.InterfaceC20343a;

/* loaded from: classes3.dex */
public final class ResolutionSelector {

    /* renamed from: a */
    public final AspectRatioStrategy f4084a;

    /* renamed from: b */
    public final ResolutionStrategy f4085b;

    /* renamed from: c */
    public final InterfaceC20343a f4086c;

    /* renamed from: d */
    public final int f4087d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AllowedResolutionMode {
    }

    public ResolutionSelector(AspectRatioStrategy aspectRatioStrategy, ResolutionStrategy resolutionStrategy, InterfaceC20343a interfaceC20343a, int i11) {
        this.f4084a = aspectRatioStrategy;
        this.f4085b = resolutionStrategy;
        this.f4086c = interfaceC20343a;
        this.f4087d = i11;
    }

    /* renamed from: a */
    public int m4692a() {
        return this.f4087d;
    }

    /* renamed from: b */
    public AspectRatioStrategy m4693b() {
        return this.f4084a;
    }

    /* renamed from: c */
    public InterfaceC20343a m4694c() {
        return this.f4086c;
    }

    /* renamed from: d */
    public ResolutionStrategy m4695d() {
        return this.f4085b;
    }

    /* renamed from: androidx.camera.core.resolutionselector.ResolutionSelector$a */
    public static final class C1180a {

        /* renamed from: a */
        public AspectRatioStrategy f4088a;

        /* renamed from: b */
        public ResolutionStrategy f4089b;

        /* renamed from: c */
        public InterfaceC20343a f4090c;

        /* renamed from: d */
        public int f4091d;

        public C1180a() {
            this.f4088a = AspectRatioStrategy.f4080c;
            this.f4089b = null;
            this.f4090c = null;
            this.f4091d = 0;
        }

        /* renamed from: b */
        public static C1180a m4696b(ResolutionSelector resolutionSelector) {
            return new C1180a(resolutionSelector);
        }

        /* renamed from: a */
        public ResolutionSelector m4697a() {
            return new ResolutionSelector(this.f4088a, this.f4089b, this.f4090c, this.f4091d);
        }

        /* renamed from: c */
        public C1180a m4698c(int i11) {
            this.f4091d = i11;
            return this;
        }

        /* renamed from: d */
        public C1180a m4699d(AspectRatioStrategy aspectRatioStrategy) {
            this.f4088a = aspectRatioStrategy;
            return this;
        }

        /* renamed from: e */
        public C1180a m4700e(InterfaceC20343a interfaceC20343a) {
            this.f4090c = interfaceC20343a;
            return this;
        }

        /* renamed from: f */
        public C1180a m4701f(ResolutionStrategy resolutionStrategy) {
            this.f4089b = resolutionStrategy;
            return this;
        }

        public C1180a(ResolutionSelector resolutionSelector) {
            this.f4088a = AspectRatioStrategy.f4080c;
            this.f4089b = null;
            this.f4090c = null;
            this.f4091d = 0;
            this.f4088a = resolutionSelector.m4693b();
            this.f4089b = resolutionSelector.m4695d();
            this.f4090c = resolutionSelector.m4694c();
            this.f4091d = resolutionSelector.m4692a();
        }
    }
}
