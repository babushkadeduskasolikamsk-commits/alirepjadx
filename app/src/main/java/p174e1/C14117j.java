package p174e1;

import androidx.camera.core.InterfaceC1193w;
import androidx.camera.core.impl.AbstractC1038h2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1042i2;
import androidx.camera.core.impl.InterfaceC1081s1;
import java.util.Set;
import p174e1.C14117j;

/* renamed from: e1.j */
/* loaded from: classes3.dex */
public class C14117j implements InterfaceC1042i2 {

    /* renamed from: I */
    public final Config f41713I;

    /* renamed from: e1.j$a */
    public static final class a implements InterfaceC1193w {

        /* renamed from: a */
        public final C1085t1 f41714a = C1085t1.m4272V();

        /* renamed from: b */
        public static /* synthetic */ boolean m49880b(a aVar, Config config, Config.AbstractC0993a abstractC0993a) {
            aVar.mo3562a().mo4264k(abstractC0993a, config.mo2761K(abstractC0993a), config.mo2766a(abstractC0993a));
            return true;
        }

        /* renamed from: d */
        public static a m49881d(final Config config) {
            final a aVar = new a();
            config.mo2772l("camera2.captureRequest.option.", new Config.InterfaceC0994b() { // from class: e1.i
                @Override // androidx.camera.core.impl.Config.InterfaceC0994b
                /* renamed from: a */
                public final boolean mo3905a(Config.AbstractC0993a abstractC0993a) {
                    return C14117j.a.m49880b(this.f41711a, config, abstractC0993a);
                }
            });
            return aVar;
        }

        @Override // androidx.camera.core.InterfaceC1193w
        /* renamed from: a */
        public InterfaceC1081s1 mo3562a() {
            return this.f41714a;
        }

        /* renamed from: c */
        public C14117j m49882c() {
            return new C14117j(C1132y1.m4449U(this.f41714a));
        }
    }

    public C14117j(Config config) {
        this.f41713I = config;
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
        return this.f41713I;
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
}
