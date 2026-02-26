package p540r1;

import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.UUID;
import p285i1.InterfaceC15248l;

/* renamed from: r1.g */
/* loaded from: classes3.dex */
public class C20594g implements InterfaceC1010a3.a {

    /* renamed from: a */
    public final C1085t1 f60671a;

    public C20594g() {
        this(C1085t1.m4272V());
    }

    @Override // androidx.camera.core.InterfaceC1193w
    /* renamed from: a */
    public InterfaceC1081s1 mo3562a() {
        return this.f60671a;
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C20595h mo3566e() {
        return new C20595h(C1132y1.m4449U(this.f60671a));
    }

    /* renamed from: c */
    public C20594g m65868c(UseCaseConfigFactory.CaptureType captureType) {
        mo3562a().mo4265o(InterfaceC1010a3.f3617B, captureType);
        return this;
    }

    /* renamed from: d */
    public C20594g m65869d(Class cls) {
        mo3562a().mo4265o(InterfaceC15248l.f45166G, cls);
        if (mo3562a().mo2769d(InterfaceC15248l.f45165F, null) == null) {
            m65870f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    /* renamed from: f */
    public C20594g m65870f(String str) {
        mo3562a().mo4265o(InterfaceC15248l.f45165F, str);
        return this;
    }

    public C20594g(C1085t1 c1085t1) {
        this.f60671a = c1085t1;
        Class cls = (Class) c1085t1.mo2769d(InterfaceC15248l.f45166G, null);
        if (cls == null || cls.equals(C20593f.class)) {
            m65868c(UseCaseConfigFactory.CaptureType.STREAM_SHARING);
            m65869d(C20593f.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
