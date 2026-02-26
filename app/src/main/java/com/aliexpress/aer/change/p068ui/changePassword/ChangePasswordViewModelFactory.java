package com.aliexpress.aer.change.p068ui.changePassword;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.change.data.repositories.C4636c;
import com.aliexpress.aer.change.data.repositories.ChangePasswordAttemptRepository;
import com.aliexpress.aer.change.data.repositories.ChangePasswordInitRepository;
import com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl;
import com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModel;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModelFactory;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordFreshViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2ViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordViewModelFactory;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import com.aliexpress.aer.login.tools.domain.ProcessUseCase;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Parcelize
@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changePassword/ChangePasswordViewModelFactory;", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordViewModelFactory;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ChangePasswordViewModelFactory implements ChooseVerificationMethodViewModelFactory, ConfirmCodeViewModelFactory, CreateNewPasswordViewModelFactory {

    @NotNull
    public static final Parcelable.Creator<ChangePasswordViewModelFactory> CREATOR = new C4643a();

    /* renamed from: com.aliexpress.aer.change.ui.changePassword.ChangePasswordViewModelFactory$a */
    public static final class C4643a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChangePasswordViewModelFactory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ChangePasswordViewModelFactory();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChangePasswordViewModelFactory[] newArray(int i11) {
            return new ChangePasswordViewModelFactory[i11];
        }
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory, androidx.view.C2169q0.b
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC2165o0 create(@NotNull Class cls, @NotNull AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory, androidx.view.C2169q0.b
    @NotNull
    public <T extends AbstractC2165o0> T create(@NotNull Class<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, ChooseVerificationMethodViewModel.class)) {
            C4603d.a aVar = C4603d.f16735t;
            return new ChooseVerificationMethodViewModel(new InitVerifyConfigRepositoryImpl(aVar.m19293p()), new ChangePasswordInitRepository(aVar.m19293p()));
        }
        if (Intrinsics.areEqual(modelClass, ConfirmCodeViewModel.class)) {
            C4603d.a aVar2 = C4603d.f16735t;
            return new ConfirmCodeViewModel(new ProcessUseCase(new ProcessRepositoryImpl(aVar2.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p())), new ChangePasswordAttemptRepository(aVar2.m19293p()), new VerificationResendCodeRepositoryImpl(aVar2.m19293p()), C5753d.m23204h());
        }
        if (Intrinsics.areEqual(modelClass, CreateNewPasswordFreshViewModel.class)) {
            C4636c c4636c = new C4636c();
            C4603d.a aVar3 = C4603d.f16735t;
            return new CreateNewPasswordFreshViewModel(c4636c, new PasswordChangeExecuteRepositoryImpl(aVar3.m19293p()), new PasswordRecoveryExecuteRepositoryImpl(aVar3.m19293p()), new UserCredentialsChangeAnalyticsImpl());
        }
        if (!Intrinsics.areEqual(modelClass, CreateNewPasswordV2ViewModel.class)) {
            T tNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNullExpressionValue(tNewInstance, "newInstance(...)");
            return tNewInstance;
        }
        C4636c c4636c2 = new C4636c();
        C4603d.a aVar4 = C4603d.f16735t;
        return new CreateNewPasswordV2ViewModel(c4636c2, new PasswordChangeExecuteRepositoryImpl(aVar4.m19293p()), new PasswordRecoveryExecuteRepositoryImpl(aVar4.m19293p()), new UserCredentialsChangeAnalyticsImpl());
    }
}
