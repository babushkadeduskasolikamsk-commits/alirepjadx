package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import android.os.Handler;
import android.os.Looper;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2ViewModel;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5756a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p040bl.InterfaceC3415d;
import p160dl.InterfaceC14065e;
import p221fl.AbstractC14509c;
import p221fl.C14508b;
import uk.InterfaceC22259d;
import uk.InterfaceC22260e;

/* loaded from: classes4.dex */
public final class CreateNewPasswordFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC22260e f21746d;

    /* renamed from: e */
    public final InterfaceC22259d f21747e;

    /* renamed from: f */
    public final InterfaceC5756a f21748f;

    /* renamed from: g */
    public final InterfaceC14065e f21749g;

    /* renamed from: h */
    public final InterfaceC18369w0 f21750h;

    /* renamed from: i */
    public final InterfaceC18308h1 f21751i;

    /* renamed from: j */
    public final Handler f21752j;

    /* renamed from: k */
    public String f21753k;

    /* renamed from: l */
    public Type f21754l;

    /* renamed from: m */
    public C14508b f21755m;

    public CreateNewPasswordFreshViewModel(InterfaceC22260e passwordValidationRulesRepository, InterfaceC22259d passwordChangeExecuteRepository, InterfaceC5756a createNewPasswordRepository, InterfaceC14065e userCredentialsChangeAnalytics) {
        Intrinsics.checkNotNullParameter(passwordValidationRulesRepository, "passwordValidationRulesRepository");
        Intrinsics.checkNotNullParameter(passwordChangeExecuteRepository, "passwordChangeExecuteRepository");
        Intrinsics.checkNotNullParameter(createNewPasswordRepository, "createNewPasswordRepository");
        Intrinsics.checkNotNullParameter(userCredentialsChangeAnalytics, "userCredentialsChangeAnalytics");
        this.f21746d = passwordValidationRulesRepository;
        this.f21747e = passwordChangeExecuteRepository;
        this.f21748f = createNewPasswordRepository;
        this.f21749g = userCredentialsChangeAnalytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new CreateNewPasswordUiState(null, false, false, false, null, null, null, 127, null));
        this.f21750h = interfaceC18369w0M58842a;
        this.f21751i = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f21752j = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public final void m26264a0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, false, false, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
        this.f21749g.mo25994e();
        m26268e0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordFreshViewModel.m26265b0((InterfaceC3415d) obj);
            }
        });
    }

    /* renamed from: b0 */
    public static final Unit m26265b0(InterfaceC3415d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15268b();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public final void m26266c0(String str) {
        Object value;
        Object value2;
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, false, false, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
        this.f21749g.mo25993d(str);
        InterfaceC18369w0 interfaceC18369w02 = this.f21750h;
        do {
            value2 = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value2, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value2, null, false, false, false, new CreateNewPasswordUiState.AbstractC6857a.a(str), null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, null)));
    }

    /* renamed from: d0 */
    public static /* synthetic */ void m26267d0(CreateNewPasswordFreshViewModel createNewPasswordFreshViewModel, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        createNewPasswordFreshViewModel.m26266c0(str);
    }

    /* renamed from: e0 */
    private final void m26268e0(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, false, false, null, null, function12, 63, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: f0 */
    private final InterfaceC18512v1 m26269f0(String str) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new CreateNewPasswordFreshViewModel$executeSavePassword$1(this, str, null), 3, null);
    }

    /* renamed from: k0 */
    private final void m26270k0(final String str) {
        this.f21752j.removeCallbacksAndMessages(null);
        this.f21752j.postDelayed(new Runnable() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.h
            @Override // java.lang.Runnable
            public final void run() {
                CreateNewPasswordFreshViewModel.m26271l0(this.f21858a, str);
            }
        }, 200L);
    }

    /* renamed from: l0 */
    public static final void m26271l0(CreateNewPasswordFreshViewModel createNewPasswordFreshViewModel, String str) {
        Object value;
        CreateNewPasswordUiState createNewPasswordUiState;
        C14508b c14508b;
        InterfaceC18369w0 interfaceC18369w0 = createNewPasswordFreshViewModel.f21750h;
        do {
            value = interfaceC18369w0.getValue();
            createNewPasswordUiState = (CreateNewPasswordUiState) value;
            c14508b = createNewPasswordFreshViewModel.f21755m;
            if (c14508b == null) {
                Intrinsics.throwUninitializedPropertyAccessException("validator");
                c14508b = null;
            }
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b(createNewPasswordUiState, null, false, false, false, null, c14508b.m51058c(str), null, 95, null)));
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, false, false, null, null, null, 47, null)));
    }

    /* renamed from: g0 */
    public final void m26272g0(CreateNewPasswordV2ViewModel.ViewModelConfig viewModelConfig) {
        Object value;
        CreateNewPasswordUiState createNewPasswordUiState;
        C14508b c14508b;
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        this.f21753k = viewModelConfig.getFlowSessionId();
        this.f21754l = viewModelConfig.getType();
        this.f21755m = new C14508b(this.f21746d.execute());
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
            createNewPasswordUiState = (CreateNewPasswordUiState) value;
            c14508b = this.f21755m;
            if (c14508b == null) {
                Intrinsics.throwUninitializedPropertyAccessException("validator");
                c14508b = null;
            }
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b(createNewPasswordUiState, null, false, false, false, null, c14508b.m51058c(""), null, 95, null)));
    }

    /* renamed from: h0 */
    public final void m26273h0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, false, false, null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null)));
    }

    /* renamed from: i0 */
    public final void m26274i0(String password) {
        Object value;
        Intrinsics.checkNotNullParameter(password, "password");
        m26270k0(password);
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, password.length() > 0, false, null, null, null, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, null)));
    }

    /* renamed from: j0 */
    public final void m26275j0(String password, String confirmPassword) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(confirmPassword, "confirmPassword");
        C14508b c14508b = this.f21755m;
        if (c14508b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("validator");
            c14508b = null;
        }
        List listM51056a = c14508b.m51056a(password);
        InterfaceC18369w0 interfaceC18369w0 = this.f21750h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value, null, false, false, false, null, listM51056a, null, 95, null)));
        if (AbstractC14509c.m51061a(listM51056a)) {
            return;
        }
        if (Intrinsics.areEqual(password, confirmPassword)) {
            m26269f0(password);
            return;
        }
        InterfaceC18369w0 interfaceC18369w02 = this.f21750h;
        do {
            value2 = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value2, CreateNewPasswordUiState.m26277b((CreateNewPasswordUiState) value2, null, false, false, true, null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null)));
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m26276s() {
        return this.f21751i;
    }
}
