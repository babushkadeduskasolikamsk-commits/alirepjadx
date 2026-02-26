package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5756a;
import com.taobao.accs.common.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3415d;
import p160dl.InterfaceC14065e;
import p221fl.AbstractC14509c;
import p221fl.C14508b;
import p334ji.AbstractC17521a;
import uk.InterfaceC22259d;
import uk.InterfaceC22260e;

/* loaded from: classes4.dex */
public final class CreateNewPasswordV2ViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC22260e f21781i;

    /* renamed from: j */
    public final InterfaceC22259d f21782j;

    /* renamed from: k */
    public final InterfaceC5756a f21783k;

    /* renamed from: l */
    public final InterfaceC14065e f21784l;

    /* renamed from: m */
    public final InterfaceC6903s f21785m;

    /* renamed from: n */
    public final Handler f21786n;

    /* renamed from: o */
    public String f21787o;

    /* renamed from: p */
    public Type f21788p;

    /* renamed from: q */
    public C14508b f21789q;

    @Parcelize
    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2ViewModel$ViewModelConfig;", "Landroid/os/Parcelable;", "", "flowSessionId", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/Type;", "type", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/Type;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/Type;", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/Type;", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ViewModelConfig implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<ViewModelConfig> CREATOR = new C6863a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String flowSessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Type type;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$ViewModelConfig$a */
        public static final class C6863a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ViewModelConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ViewModelConfig(parcel.readString(), Type.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewModelConfig[] newArray(int i11) {
                return new ViewModelConfig[i11];
            }
        }

        public ViewModelConfig(String flowSessionId, Type type) {
            Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
            Intrinsics.checkNotNullParameter(type, "type");
            this.flowSessionId = flowSessionId;
            this.type = type;
        }

        /* renamed from: a, reason: from getter */
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        /* renamed from: b, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewModelConfig)) {
                return false;
            }
            ViewModelConfig viewModelConfig = (ViewModelConfig) other;
            return Intrinsics.areEqual(this.flowSessionId, viewModelConfig.flowSessionId) && this.type == viewModelConfig.type;
        }

        public int hashCode() {
            return (this.flowSessionId.hashCode() * 31) + this.type.hashCode();
        }

        public String toString() {
            return "ViewModelConfig(flowSessionId=" + this.flowSessionId + ", type=" + this.type + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.flowSessionId);
            dest.writeString(this.type.name());
        }
    }

    public CreateNewPasswordV2ViewModel(InterfaceC22260e passwordValidationRulesRepository, InterfaceC22259d passwordChangeExecuteRepository, InterfaceC5756a createNewPasswordRepository, InterfaceC14065e userCredentialsChangeAnalytics) {
        Intrinsics.checkNotNullParameter(passwordValidationRulesRepository, "passwordValidationRulesRepository");
        Intrinsics.checkNotNullParameter(passwordChangeExecuteRepository, "passwordChangeExecuteRepository");
        Intrinsics.checkNotNullParameter(createNewPasswordRepository, "createNewPasswordRepository");
        Intrinsics.checkNotNullParameter(userCredentialsChangeAnalytics, "userCredentialsChangeAnalytics");
        this.f21781i = passwordValidationRulesRepository;
        this.f21782j = passwordChangeExecuteRepository;
        this.f21783k = createNewPasswordRepository;
        this.f21784l = userCredentialsChangeAnalytics;
        this.f21785m = new CreateNewPasswordV2ViewModel$viewProxy$1(this);
        this.f21786n = new Handler(Looper.getMainLooper());
    }

    /* renamed from: k0 */
    public static final Unit m26328k0(InterfaceC3415d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15268b();
        return Unit.INSTANCE;
    }

    /* renamed from: m0 */
    public static /* synthetic */ void m26329m0(CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        createNewPasswordV2ViewModel.m26332l0(str);
    }

    /* renamed from: u0 */
    public static final void m26330u0(CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel, String str) {
        InterfaceC6903s interfaceC6903sMo19562h = createNewPasswordV2ViewModel.mo19562h();
        C14508b c14508b = createNewPasswordV2ViewModel.f21789q;
        if (c14508b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("validator");
            c14508b = null;
        }
        interfaceC6903sMo19562h.mo26313b0(c14508b.m51058c(str));
    }

    /* renamed from: j0 */
    public final void m26331j0() {
        this.f21784l.mo25994e();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2ViewModel.m26328k0((InterfaceC3415d) obj);
            }
        });
    }

    /* renamed from: l0 */
    public final void m26332l0(String str) {
        this.f21784l.mo25993d(str);
        mo19562h().getDisplayToastError().invoke(str);
    }

    /* renamed from: n0 */
    public final InterfaceC18512v1 m26333n0(String str) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new CreateNewPasswordV2ViewModel$executeSavePassword$1(this, str, null), 3, null);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6903s mo19562h() {
        return this.f21785m;
    }

    /* renamed from: p0 */
    public final void m26335p0(ViewModelConfig viewModelConfig) {
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        this.f21787o = viewModelConfig.getFlowSessionId();
        this.f21788p = viewModelConfig.getType();
        this.f21789q = new C14508b(this.f21781i.execute());
        InterfaceC6903s interfaceC6903sMo19562h = mo19562h();
        C14508b c14508b = this.f21789q;
        if (c14508b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("validator");
            c14508b = null;
        }
        interfaceC6903sMo19562h.mo26313b0(c14508b.m51058c(""));
    }

    /* renamed from: q0 */
    public final void m26336q0(String pass) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        mo19562h().mo26311K1(false);
    }

    /* renamed from: r0 */
    public final void m26337r0(String pass) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        m26339t0(pass);
        mo19562h().mo26314f1(pass.length() > 0);
    }

    /* renamed from: s0 */
    public final void m26338s0(String pass, String confirmPass) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        Intrinsics.checkNotNullParameter(confirmPass, "confirmPass");
        C14508b c14508b = this.f21789q;
        if (c14508b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("validator");
            c14508b = null;
        }
        List listM51056a = c14508b.m51056a(pass);
        mo19562h().mo26313b0(listM51056a);
        if (AbstractC14509c.m51061a(listM51056a)) {
            return;
        }
        if (Intrinsics.areEqual(pass, confirmPass)) {
            m26333n0(pass);
        } else {
            mo19562h().mo26311K1(true);
        }
    }

    /* renamed from: t0 */
    public final void m26339t0(final String str) {
        this.f21786n.removeCallbacksAndMessages(null);
        this.f21786n.postDelayed(new Runnable() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.u
            @Override // java.lang.Runnable
            public final void run() {
                CreateNewPasswordV2ViewModel.m26330u0(this.f21870a, str);
            }
        }, 200L);
    }
}
