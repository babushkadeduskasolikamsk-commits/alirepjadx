package com.aliexpress.aer.login.p077ui.loginByEmail.confirmcode;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.C5700p0;
import com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModelFactory;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.aliexpress.service.app.AbstractC8160a;
import com.taobao.accs.common.Constants;
import hk.C15163m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p811zc.C23389d;

@Parcelize
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/confirmcode/LoginConfirmCodeViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModelFactory;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class LoginConfirmCodeViewModelFactory implements ConfirmCodeFreshViewModelFactory, Parcelable {

    @NotNull
    public static final Parcelable.Creator<LoginConfirmCodeViewModelFactory> CREATOR = new C5949a();

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.confirmcode.LoginConfirmCodeViewModelFactory$a */
    public static final class C5949a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LoginConfirmCodeViewModelFactory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new LoginConfirmCodeViewModelFactory();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LoginConfirmCodeViewModelFactory[] newArray(int i11) {
            return new LoginConfirmCodeViewModelFactory[i11];
        }
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C4603d.a aVar = C4603d.f16735t;
        ProcessRepositoryImpl processRepositoryImpl = new ProcessRepositoryImpl(aVar.m19293p());
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl = new LoginByTokenRepositoryImpl(contextM30717b, aVar.m19293p());
        C5700p0 c5700p0 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess = new ExecuteOnAuthSuccess();
        C5786a c5786aM23205e = C5753d.f19763a.m23205e();
        Context contextM30717b2 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b2, "getContext(...)");
        ProcessUseCase processUseCase = new ProcessUseCase(c5786aM23205e, c5700p0, processRepositoryImpl, loginByTokenRepositoryImpl, new LoginBySocialRepositoryImpl(contextM30717b2, aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p()), new PhoneBindRepositoryImpl(aVar.m19293p()), C23389d.f69684a.m74026i(), executeOnAuthSuccess);
        C15163m c15163m = C15163m.f44855a;
        return new LoginConfirmCodeViewModel(processUseCase, c15163m.m52966a(), c15163m.m52967b(), C5753d.m23204h());
    }
}
