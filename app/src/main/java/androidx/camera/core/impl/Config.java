package androidx.camera.core.impl;

import java.util.Set;

/* loaded from: classes3.dex */
public interface Config {

    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    /* renamed from: androidx.camera.core.impl.Config$a */
    public static abstract class AbstractC0993a {
        /* renamed from: a */
        public static AbstractC0993a m3900a(String str, Class cls) {
            return m3901b(str, cls, null);
        }

        /* renamed from: b */
        public static AbstractC0993a m3901b(String str, Class cls, Object obj) {
            return new C1019d(str, cls, obj);
        }

        /* renamed from: c */
        public abstract String mo3902c();

        /* renamed from: d */
        public abstract Object mo3903d();

        /* renamed from: e */
        public abstract Class mo3904e();
    }

    /* renamed from: androidx.camera.core.impl.Config$b */
    public interface InterfaceC0994b {
        /* renamed from: a */
        boolean mo3905a(AbstractC0993a abstractC0993a);
    }

    /* renamed from: K */
    OptionPriority mo2761K(AbstractC0993a abstractC0993a);

    /* renamed from: a */
    Object mo2766a(AbstractC0993a abstractC0993a);

    /* renamed from: b */
    boolean mo2767b(AbstractC0993a abstractC0993a);

    /* renamed from: c */
    Set mo2768c();

    /* renamed from: d */
    Object mo2769d(AbstractC0993a abstractC0993a, Object obj);

    /* renamed from: l */
    void mo2772l(String str, InterfaceC0994b interfaceC0994b);

    /* renamed from: m */
    Object mo2773m(AbstractC0993a abstractC0993a, OptionPriority optionPriority);

    /* renamed from: t */
    Set mo2777t(AbstractC0993a abstractC0993a);
}
