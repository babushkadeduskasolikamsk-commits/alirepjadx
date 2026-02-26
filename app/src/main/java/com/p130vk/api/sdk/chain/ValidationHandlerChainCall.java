package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.InterfaceC13329k;
import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.VKApiException;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ValidationHandlerChainCall extends AbstractC13313g {

    /* renamed from: c */
    public final AbstractC13308b f39645c;

    /* renamed from: d */
    public final InterfaceC13329k.d f39646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidationHandlerChainCall(VKApiManager manager, int i11, AbstractC13308b chain, InterfaceC13329k.d validationLock) {
        super(manager, i11);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(validationLock, "validationLock");
        this.f39645c = chain;
        this.f39646d = validationLock;
    }

    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) throws InterruptedException, VKApiException {
        Intrinsics.checkNotNullParameter(args, "args");
        int iM47537e = m47537e();
        if (iM47537e >= 0) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                try {
                    this.f39646d.m47569b();
                    return this.f39645c.mo47515a(args);
                } catch (VKApiExecutionException e11) {
                    m47519h(e11, args);
                    if (i11 == iM47537e) {
                        break;
                    }
                    i11 = i12;
                }
            }
        }
        throw new VKApiException("Can't confirm validation due to retry limit!");
    }

    /* renamed from: f */
    public final Object m47517f(String extra, Object obj, Function3 handlerMethod) throws InterruptedException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(handlerMethod, "handlerMethod");
        if (obj == null || !this.f39646d.m47568a()) {
            return null;
        }
        InterfaceC13329k.a aVar = new InterfaceC13329k.a(this.f39646d);
        handlerMethod.invoke(obj, extra, aVar);
        this.f39646d.m47569b();
        return aVar.m47560b();
    }

    /* renamed from: g */
    public final void m47518g(VKApiExecutionException vKApiExecutionException, C13307a c13307a) throws VKApiExecutionException {
        String str = (String) m47517f(vKApiExecutionException.getCaptchaImg(), m47530b().m47504j(), ValidationHandlerChainCall$handleCaptcha$captcha$1.INSTANCE);
        if (str == null) {
            throw vKApiExecutionException;
        }
        c13307a.m47528f(vKApiExecutionException.getCaptchaSid());
        c13307a.m47527e(str);
    }

    /* renamed from: h */
    public final void m47519h(VKApiExecutionException vKApiExecutionException, C13307a c13307a) throws VKApiExecutionException {
        Unit unit;
        if (vKApiExecutionException.isCaptchaError()) {
            m47518g(vKApiExecutionException, c13307a);
            return;
        }
        if (vKApiExecutionException.isValidationRequired()) {
            m47521j(vKApiExecutionException);
            return;
        }
        if (vKApiExecutionException.isUserConfirmRequired()) {
            m47520i(vKApiExecutionException, c13307a);
            return;
        }
        InterfaceC13329k interfaceC13329kM47504j = m47530b().m47504j();
        if (interfaceC13329kM47504j == null) {
            unit = null;
        } else {
            interfaceC13329kM47504j.mo47557c(vKApiExecutionException, m47530b());
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            throw vKApiExecutionException;
        }
    }

    /* renamed from: i */
    public final void m47520i(VKApiExecutionException vKApiExecutionException, C13307a c13307a) throws VKApiExecutionException {
        Boolean bool = (Boolean) m47517f(vKApiExecutionException.getUserConfirmText(), m47530b().m47504j(), ValidationHandlerChainCall$handleUserConfirmation$confirmation$1.INSTANCE);
        if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
            throw vKApiExecutionException;
        }
        c13307a.m47529g(bool.booleanValue());
    }

    /* renamed from: j */
    public final void m47521j(VKApiExecutionException vKApiExecutionException) throws VKApiExecutionException {
        m47522k((InterfaceC13329k.b) m47517f(vKApiExecutionException.getValidationUrl(), m47530b().m47504j(), ValidationHandlerChainCall$handleValidation$credentials$1.INSTANCE), vKApiExecutionException);
    }

    /* renamed from: k */
    public final void m47522k(InterfaceC13329k.b bVar, VKApiExecutionException ex2) throws VKApiExecutionException {
        Intrinsics.checkNotNullParameter(ex2, "ex");
        if (Intrinsics.areEqual(bVar, InterfaceC13329k.b.f39683e.m47566a())) {
            return;
        }
        if (bVar == null || !bVar.m47565d()) {
            throw ex2;
        }
        VKApiManager vKApiManagerM47530b = m47530b();
        String strM47564c = bVar.m47564c();
        Intrinsics.checkNotNull(strM47564c);
        vKApiManagerM47530b.m47505k(strM47564c, bVar.m47563b());
    }
}
