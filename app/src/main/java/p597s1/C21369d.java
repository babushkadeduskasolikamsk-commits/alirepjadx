package p597s1;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.AbstractC1038h2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1042i2;
import java.util.Set;

/* renamed from: s1.d */
/* loaded from: classes3.dex */
public class C21369d implements InterfaceC1042i2 {

    /* renamed from: I */
    public Config f63304I;

    /* renamed from: s1.d$b */
    public static class b {

        /* renamed from: a */
        public C1085t1 f63305a = C1085t1.m4272V();

        /* renamed from: a */
        public C21369d m68567a() {
            return new C21369d(C1132y1.m4449U(this.f63305a));
        }

        /* renamed from: b */
        public b m68568b(CaptureRequest.Key key, Object obj) {
            this.f63305a.mo4265o(C21369d.m68566S(key), obj);
            return this;
        }
    }

    /* renamed from: S */
    public static Config.AbstractC0993a m68566S(CaptureRequest.Key key) {
        return Config.AbstractC0993a.m3901b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: K */
    public /* synthetic */ Config.OptionPriority mo2761K(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4104c(this, abstractC0993a);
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

    @Override // androidx.camera.core.impl.InterfaceC1042i2
    public Config getConfig() {
        return this.f63304I;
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

    @Override // androidx.camera.core.impl.Config
    /* renamed from: t */
    public /* synthetic */ Set mo2777t(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4105d(this, abstractC0993a);
    }

    public C21369d(Config config) {
        this.f63304I = config;
    }
}
