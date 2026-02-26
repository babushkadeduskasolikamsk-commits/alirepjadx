package com.aliexpress.aer.login.p077ui.passwordRecovery.createNewPassword;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.change.data.repositories.C4636c;
import com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordFreshViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2ViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordViewModelFactory;
import com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Parcelize
@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/passwordRecovery/createNewPassword/PasswordRecoveryCreateNewPasswordViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordViewModelFactory;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PasswordRecoveryCreateNewPasswordViewModelFactory implements CreateNewPasswordViewModelFactory {

    @NotNull
    public static final Parcelable.Creator<PasswordRecoveryCreateNewPasswordViewModelFactory> CREATOR = new C6461a();

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.createNewPassword.PasswordRecoveryCreateNewPasswordViewModelFactory$a */
    public static final class C6461a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PasswordRecoveryCreateNewPasswordViewModelFactory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PasswordRecoveryCreateNewPasswordViewModelFactory();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PasswordRecoveryCreateNewPasswordViewModelFactory[] newArray(int i11) {
            return new PasswordRecoveryCreateNewPasswordViewModelFactory[i11];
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
    public AbstractC2165o0 create(Class modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, CreateNewPasswordFreshViewModel.class)) {
            C4636c c4636c = new C4636c();
            C4603d.a aVar = C4603d.f16735t;
            return new CreateNewPasswordFreshViewModel(c4636c, new PasswordChangeExecuteRepositoryImpl(aVar.m19293p()), new PasswordRecoveryExecuteRepositoryImpl(aVar.m19293p()), new UserCredentialsChangeAnalyticsImpl());
        }
        if (!Intrinsics.areEqual(modelClass, CreateNewPasswordV2ViewModel.class)) {
            Object objNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (AbstractC2165o0) objNewInstance;
        }
        C4636c c4636c2 = new C4636c();
        C4603d.a aVar2 = C4603d.f16735t;
        return new CreateNewPasswordV2ViewModel(c4636c2, new PasswordChangeExecuteRepositoryImpl(aVar2.m19293p()), new PasswordRecoveryExecuteRepositoryImpl(aVar2.m19293p()), new UserCredentialsChangeAnalyticsImpl());
    }
}
