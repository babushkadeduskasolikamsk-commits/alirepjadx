package cl;

import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;
import ru.mail.libverify.controls.VerificationListener;

/* renamed from: cl.c */
/* loaded from: classes4.dex */
public abstract class AbstractC3709c {

    /* renamed from: a */
    public static final VerificationApi.InterfaceC21038j f12638a = new VerificationApi.InterfaceC21038j() { // from class: cl.b
        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21038j
        /* renamed from: a */
        public final void mo16010a(String str) {
            AbstractC3709c.m16023m(str);
        }
    };

    /* renamed from: b */
    public static final void m16012b(VerificationListener verificationListener, VerificationApi.C21030b c21030b) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: c */
    public static final void m16013c(VerificationListener verificationListener, VerificationApi.C21031c c21031c) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: d */
    public static final void m16014d(VerificationListener verificationListener, String phoneNumber, String sessionId, String userId) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    /* renamed from: e */
    public static final void m16015e(VerificationListener verificationListener, boolean z11) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: f */
    public static final void m16016f(VerificationListener verificationListener) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: g */
    public static final void m16017g(VerificationListener verificationListener, VerificationApi.C21033e c21033e) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: h */
    public static final void m16018h(VerificationListener verificationListener, VerificationApi.C21034f c21034f) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: i */
    public static final void m16019i(VerificationListener verificationListener, String phoneNumber) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
    }

    /* renamed from: j */
    public static final void m16020j(VerificationListener verificationListener, String code) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
        Intrinsics.checkNotNullParameter(code, "code");
    }

    /* renamed from: k */
    public static final void m16021k(VerificationListener verificationListener, VerificationController.State state) {
        Intrinsics.checkNotNullParameter(verificationListener, "<this>");
    }

    /* renamed from: l */
    public static final VerificationApi.InterfaceC21038j m16022l() {
        return f12638a;
    }

    /* renamed from: m */
    public static final void m16023m(String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
    }
}
