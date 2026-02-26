package md;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewKt;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.C6805g0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.controls.VerificationController;

/* renamed from: md.b */
/* loaded from: classes4.dex */
public abstract class AbstractC19102b extends BaseConfirmCodeViewModel {

    /* renamed from: r */
    public final InterfaceC19101a f55802r;

    /* renamed from: md.b$a */
    public static final class a implements InterfaceC19101a, InterfaceC6812n, InterfaceC5310h {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6812n f55803a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5310h f55804b;

        public a(AbstractC19102b abstractC19102b) {
            this.f55803a = BaseConfirmCodeViewKt.m26040a(abstractC19102b);
            this.f55804b = AbstractC5312j.m21604a(abstractC19102b);
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: D */
        public Function0 mo26027D() {
            return this.f55803a.mo26027D();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: E */
        public AbstractC6803f0 mo26029E() {
            return this.f55803a.mo26029E();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: S */
        public void mo26033S(C6805g0 c6805g0) {
            this.f55803a.mo26033S(c6805g0);
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: b */
        public Function1 mo26034b() {
            return this.f55803a.mo26034b();
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
        public Function1 getExecuteNavigation() {
            return this.f55804b.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: h0 */
        public C6805g0 mo26035h0() {
            return this.f55803a.mo26035h0();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: r */
        public AbstractC6819u mo26036r() {
            return this.f55803a.mo26036r();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: t0 */
        public void mo26037t0(AbstractC6819u abstractC6819u) {
            Intrinsics.checkNotNullParameter(abstractC6819u, "<set-?>");
            this.f55803a.mo26037t0(abstractC6819u);
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: y */
        public Function0 mo26038y() {
            return this.f55803a.mo26038y();
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
        /* renamed from: y1 */
        public void mo26039y1(AbstractC6803f0 abstractC6803f0) {
            Intrinsics.checkNotNullParameter(abstractC6803f0, "<set-?>");
            this.f55803a.mo26039y1(abstractC6803f0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19102b(InterfaceC5769n verificationResendCodeRepository, VerificationController libverifyController) {
        super(verificationResendCodeRepository, libverifyController);
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f55802r = new a(this);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public InterfaceC19101a mo19562h() {
        return this.f55802r;
    }
}
