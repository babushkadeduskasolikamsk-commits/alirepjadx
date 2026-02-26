package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModel;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.domain.ProcessUseCase;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p040bl.InterfaceC3414c;
import ru.mail.libverify.controls.VerificationController;
import uk.InterfaceC22261f;

/* loaded from: classes4.dex */
public final class ConfirmCodeViewModel extends BaseConfirmCodeViewModel {

    /* renamed from: r */
    public final ProcessUseCase f21642r;

    /* renamed from: s */
    public final InterfaceC22261f f21643s;

    /* renamed from: t */
    public final InterfaceC6824z f21644t;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeViewModel$a */
    public static final class C6791a implements InterfaceC6824z, InterfaceC6812n, InterfaceC5310h {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6812n f21645a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5310h f21646b;

        /* renamed from: c */
        public final Function0 f21647c;

        public C6791a(ConfirmCodeViewModel confirmCodeViewModel) {
            this.f21645a = BaseConfirmCodeViewKt.m26040a(confirmCodeViewModel);
            this.f21646b = AbstractC5312j.m21604a(confirmCodeViewModel);
            this.f21647c = (Function0) confirmCodeViewModel.m69322T(confirmCodeViewModel.m69323U(confirmCodeViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConfirmCodeViewModel.C6791a.m26129e((InterfaceC6824z) obj);
                }
            })));
        }

        /* renamed from: e */
        public static final Function0 m26129e(InterfaceC6824z it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo26106g();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: D */
        public Function0 mo26027D() {
            return this.f21645a.mo26027D();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: E */
        public AbstractC6803f0 mo26029E() {
            return this.f21645a.mo26029E();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: S */
        public void mo26033S(C6805g0 c6805g0) {
            this.f21645a.mo26033S(c6805g0);
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: b */
        public Function1 mo26034b() {
            return this.f21645a.mo26034b();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6824z
        /* renamed from: g */
        public Function0 mo26106g() {
            return this.f21647c;
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
        public Function1 getExecuteNavigation() {
            return this.f21646b.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: h0 */
        public C6805g0 mo26035h0() {
            return this.f21645a.mo26035h0();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: r */
        public AbstractC6819u mo26036r() {
            return this.f21645a.mo26036r();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: t0 */
        public void mo26037t0(AbstractC6819u abstractC6819u) {
            Intrinsics.checkNotNullParameter(abstractC6819u, "<set-?>");
            this.f21645a.mo26037t0(abstractC6819u);
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: y */
        public Function0 mo26038y() {
            return this.f21645a.mo26038y();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: y1 */
        public void mo26039y1(AbstractC6803f0 abstractC6803f0) {
            Intrinsics.checkNotNullParameter(abstractC6803f0, "<set-?>");
            this.f21645a.mo26039y1(abstractC6803f0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmCodeViewModel(ProcessUseCase processUseCase, InterfaceC22261f verifyCodeRepository, InterfaceC5769n verificationResendCodeRepository, VerificationController libverifyController) {
        super(verificationResendCodeRepository, libverifyController);
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(verifyCodeRepository, "verifyCodeRepository");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f21642r = processUseCase;
        this.f21643s = verifyCodeRepository;
        this.f21644t = new C6791a(this);
    }

    /* renamed from: H0 */
    public static final Unit m26124H0(InterfaceC3414c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15265a();
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6824z mo19562h() {
        return this.f21644t;
    }

    /* renamed from: G0 */
    public final void m26126G0(InterfaceC22261f.b.a.AbstractC23843a abstractC23843a) {
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.g) {
            mo19562h().mo26037t0(AbstractC6819u.a.f21670a);
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConfirmCodeViewModel.m26124H0((InterfaceC3414c) obj);
                }
            });
            return;
        }
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.C23845b) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22261f.b.a.AbstractC23843a.C23845b) abstractC23843a).mo70917a()));
            return;
        }
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.d) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22261f.b.a.AbstractC23843a.d) abstractC23843a).mo70917a()));
            m26076x0();
            return;
        }
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.C23844a) {
            mo19562h().mo26037t0(AbstractC6819u.a.f21670a);
            mo19562h().mo26034b().invoke(((InterfaceC22261f.b.a.AbstractC23843a.C23844a) abstractC23843a).mo70917a());
            return;
        }
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.i) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22261f.b.a.AbstractC23843a.i) abstractC23843a).mo70917a()));
            return;
        }
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.e) {
            mo19562h().mo26037t0(AbstractC6819u.a.f21670a);
            mo19562h().mo26034b().invoke(((InterfaceC22261f.b.a.AbstractC23843a.e) abstractC23843a).mo70917a());
        } else if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.f) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22261f.b.a.AbstractC23843a.f) abstractC23843a).mo70917a()));
            m26076x0();
        } else if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.c) {
            mo19562h().mo26034b().invoke(((InterfaceC22261f.b.a.AbstractC23843a.c) abstractC23843a).mo70917a());
        } else {
            if (!(abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.h)) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().mo26034b().invoke(((InterfaceC22261f.b.a.AbstractC23843a.h) abstractC23843a).mo70917a());
        }
    }

    /* renamed from: o */
    public final void m26127o() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ConfirmCodeViewModel$onBackClick$1(this, null), 3, null);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel
    /* renamed from: z0 */
    public void mo19364z0(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        mo19562h().mo26037t0(AbstractC6819u.b.f21671a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ConfirmCodeViewModel$verifyCode$1(this, code, null), 3, null);
        if (Intrinsics.areEqual(mo19562h().mo26029E(), AbstractC6803f0.b.f21657a)) {
            mo19562h().mo26039y1(m26062h0());
        }
    }
}
