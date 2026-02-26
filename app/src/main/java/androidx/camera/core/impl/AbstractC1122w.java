package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

/* renamed from: androidx.camera.core.impl.w */
/* loaded from: classes3.dex */
public abstract class AbstractC1122w {

    /* renamed from: a */
    public static final CameraConfig f3931a = new a();

    /* renamed from: androidx.camera.core.impl.w$a */
    public static final class a implements CameraConfig {

        /* renamed from: I */
        public final AbstractC1021d1 f3932I = AbstractC1021d1.m4062a(new Object());

        @Override // androidx.camera.core.impl.CameraConfig
        /* renamed from: I */
        public /* synthetic */ boolean mo3891I() {
            return AbstractC1079s.m4263e(this);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: K */
        public /* synthetic */ Config.OptionPriority mo2761K(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4104c(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        /* renamed from: M */
        public AbstractC1021d1 mo3892M() {
            return this.f3932I;
        }

        @Override // androidx.camera.core.impl.CameraConfig
        /* renamed from: N */
        public /* synthetic */ boolean mo3893N() {
            return AbstractC1079s.m4262d(this);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        /* renamed from: R */
        public /* synthetic */ InterfaceC1062n2 mo3894R(InterfaceC1062n2 interfaceC1062n2) {
            AbstractC1079s.m4259a(this, interfaceC1062n2);
            return null;
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: a */
        public /* synthetic */ Object mo2766a(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4107f(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: b */
        public /* synthetic */ boolean mo2767b(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4102a(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: c */
        public /* synthetic */ Set mo2768c() {
            return AbstractC1038h2.m4106e(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: d */
        public /* synthetic */ Object mo2769d(Config.AbstractC0993a abstractC0993a, Object obj) {
            return AbstractC1038h2.m4108g(this, abstractC0993a, obj);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        /* renamed from: f */
        public /* synthetic */ UseCaseConfigFactory mo3895f() {
            return AbstractC1079s.m4261c(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2
        public Config getConfig() {
            return C1132y1.m4448T();
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: l */
        public /* synthetic */ void mo2772l(String str, Config.InterfaceC0994b interfaceC0994b) {
            AbstractC1038h2.m4103b(this, str, interfaceC0994b);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: m */
        public /* synthetic */ Object mo2773m(Config.AbstractC0993a abstractC0993a, Config.OptionPriority optionPriority) {
            return AbstractC1038h2.m4109h(this, abstractC0993a, optionPriority);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        /* renamed from: s */
        public /* synthetic */ int mo3896s() {
            return AbstractC1079s.m4260b(this);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: t */
        public /* synthetic */ Set mo2777t(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4105d(this, abstractC0993a);
        }
    }

    /* renamed from: a */
    public static CameraConfig m4431a() {
        return f3931a;
    }
}
