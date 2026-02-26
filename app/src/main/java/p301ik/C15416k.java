package p301ik;

import android.content.Intent;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.login.p077ui.login.NeedJvRegistrationBottomSheetFragment;
import com.aliexpress.aer.login.p077ui.login.NeedJvRegistrationBottomSheetFreshFragment;
import com.aliexpress.aer.login.p077ui.passwordRecovery.confirmCode.PasswordRecoveryConfirmCodeFreshViewModelFactory;
import com.aliexpress.aer.login.p077ui.passwordRecovery.confirmCode.PasswordRecoveryConfirmCodeViewModelFactory;
import com.aliexpress.aer.login.p077ui.passwordRecovery.createNewPassword.PasswordRecoveryCreateNewPasswordViewModelFactory;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFragment;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2Fragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2ViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.Type;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import p558rk.InterfaceC20845b;
import p649uj.AbstractC22250b;
import p777yc.AbstractC23180b;

/* renamed from: ik.k */
/* loaded from: classes4.dex */
public final class C15416k implements InterfaceC20845b {

    /* renamed from: c */
    public static final a f45498c = new a(null);

    /* renamed from: d */
    public static String f45499d = "";

    /* renamed from: a */
    public final FragmentActivity f45500a;

    /* renamed from: b */
    public final int f45501b;

    /* renamed from: ik.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C15416k(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f45500a = activity;
        this.f45501b = AbstractC23180b.f68885O;
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: a */
    public void mo15265a() {
        DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066kM23494a = C17759a.m57807F() ? NeedJvRegistrationBottomSheetFreshFragment.INSTANCE.m23494a() : NeedJvRegistrationBottomSheetFragment.INSTANCE.m23487a();
        dialogInterfaceOnCancelListenerC2066kM23494a.mo75d5(this.f45500a.m9661l1(), dialogInterfaceOnCancelListenerC2066kM23494a.getClass().getCanonicalName());
    }

    @Override // p040bl.InterfaceC3415d
    /* renamed from: b */
    public void mo15268b() {
        Intent intent = new Intent();
        intent.putExtra("EMAIL_RESULT", f45499d);
        this.f45500a.setResult(-1, intent);
        this.f45500a.finish();
    }

    /* renamed from: c */
    public void m53521c(String flowSessionId) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Fragment fragmentM26253a = C17759a.m57807F() ? CreateNewPasswordFreshFragment.INSTANCE.m26253a(new CreateNewPasswordConfig(new CreateNewPasswordV2ViewModel.ViewModelConfig(flowSessionId, Type.RECOVERY_PASSWORD), new PasswordRecoveryCreateNewPasswordViewModelFactory()), this) : CreateNewPasswordV2Fragment.INSTANCE.m26319a(new CreateNewPasswordConfig(new CreateNewPasswordV2ViewModel.ViewModelConfig(flowSessionId, Type.RECOVERY_PASSWORD), new PasswordRecoveryCreateNewPasswordViewModelFactory()), this);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45500a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45501b, fragmentM26253a).mo9920i();
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: o */
    public void mo15266o(String requestKey, String flowSessionId, String credential) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(credential, "credential");
        m53521c(flowSessionId);
    }

    @Override // p558rk.InterfaceC20845b
    /* renamed from: p */
    public void mo53522p(String email, int i11) {
        Fragment fragmentM26107a;
        Intrinsics.checkNotNullParameter(email, "email");
        f45499d = email;
        if (C17759a.m57807F()) {
            ConfirmCodeFreshFragment.Companion c6872a = ConfirmCodeFreshFragment.INSTANCE;
            VerificationChannel verificationChannel = VerificationChannel.EMAIL;
            fragmentM26107a = c6872a.m26382a(new ConfirmCodeFreshConfig(new ConfirmCodeFreshViewModel.ViewModelConfig(email, verificationChannel, CollectionsKt.listOf(verificationChannel), "", 0, i11, 16, null), new PasswordRecoveryConfirmCodeFreshViewModelFactory()), this);
        } else {
            ConfirmCodeFragment.Companion c6782a = ConfirmCodeFragment.INSTANCE;
            VerificationChannel verificationChannel2 = VerificationChannel.EMAIL;
            fragmentM26107a = c6782a.m26107a(new ConfirmCodeConfig(null, new BaseConfirmCodeViewModel.ViewModelConfig(email, verificationChannel2, CollectionsKt.listOf(verificationChannel2), "", 0, i11, 16, null), new PasswordRecoveryConfirmCodeViewModelFactory(), null, PasswordRecoveryAnalyticsImpl.f21580a, 9, null), this);
        }
        AbstractC2075o0 abstractC2075o0M9794r = this.f45500a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10022g(ConfirmCodeFragment.class.getCanonicalName()).m10024p(this.f45501b, fragmentM26107a).mo9920i();
    }

    /* renamed from: q */
    public void m53523q(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        Fragment fragmentM25301a = C17759a.m57807F() ? PasswordRecoveryFreshFragment.INSTANCE.m25301a(email) : PasswordRecoveryFragment.INSTANCE.m25268a(email);
        AbstractC2075o0 abstractC2075o0M10022g = this.f45500a.m9661l1().m9794r().m10022g(fragmentM25301a.getClass().getCanonicalName());
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M10022g, "addToBackStack(...)");
        AbstractC22250b.m70891a(abstractC2075o0M10022g).m10024p(this.f45501b, fragmentM25301a).mo9920i();
    }

    @Override // p558rk.InterfaceC20845b
    /* renamed from: u */
    public void mo53524u() {
        Nav.m30740h(this.f45500a).m30750D(AbstractC5752c.m23198a("/chat/forgotten-account"));
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: y */
    public void mo15267y(String phone, VerificationResendCodeData data) {
        List<VerificationChannel> listListOf;
        Fragment fragmentM26107a;
        List<VerificationChannel> listListOf2;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f45500a.m9661l1().m9785n1(ConfirmCodeFragment.class.getCanonicalName(), 1);
        if (C17759a.m57807F()) {
            ConfirmCodeFreshFragment.Companion c6872a = ConfirmCodeFreshFragment.INSTANCE;
            VerificationChannel channel = data.getChannel();
            if (channel == null) {
                channel = VerificationChannel.CALL;
            }
            VerificationChannel verificationChannel = channel;
            ResendCodeData resendCodeData = data.getResendCodeData();
            if (resendCodeData == null || (listListOf2 = resendCodeData.getResendChannels()) == null) {
                listListOf2 = CollectionsKt.listOf(VerificationChannel.SMS);
            }
            List<VerificationChannel> list = listListOf2;
            Integer codeLength = data.getCodeLength();
            fragmentM26107a = c6872a.m26382a(new ConfirmCodeFreshConfig(new ConfirmCodeFreshViewModel.ViewModelConfig(phone, verificationChannel, list, "", 0, codeLength != null ? codeLength.intValue() : 6, 16, null), new PasswordRecoveryConfirmCodeFreshViewModelFactory()), this);
        } else {
            ConfirmCodeFragment.Companion c6782a = ConfirmCodeFragment.INSTANCE;
            VerificationChannel channel2 = data.getChannel();
            if (channel2 == null) {
                channel2 = VerificationChannel.CALL;
            }
            ResendCodeData resendCodeData2 = data.getResendCodeData();
            if (resendCodeData2 == null || (listListOf = resendCodeData2.getResendChannels()) == null) {
                listListOf = CollectionsKt.listOf(VerificationChannel.SMS);
            }
            Integer codeLength2 = data.getCodeLength();
            fragmentM26107a = c6782a.m26107a(new ConfirmCodeConfig(null, new BaseConfirmCodeViewModel.ViewModelConfig(phone, channel2, listListOf, "", 0, codeLength2 != null ? codeLength2.intValue() : 6, 16, null), new PasswordRecoveryConfirmCodeViewModelFactory(), null, PasswordRecoveryAnalyticsImpl.f21580a, 9, null), this);
        }
        AbstractC2075o0 abstractC2075o0M9794r = this.f45500a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10022g(fragmentM26107a.getClass().getCanonicalName()).m10024p(this.f45501b, fragmentM26107a).mo9920i();
    }
}
