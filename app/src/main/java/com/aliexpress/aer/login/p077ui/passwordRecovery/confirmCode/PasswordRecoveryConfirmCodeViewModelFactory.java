package com.aliexpress.aer.login.p077ui.passwordRecovery.confirmCode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModelFactory;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.domain.ProcessUseCase;
import com.taobao.accs.common.Constants;
import hk.C15163m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Parcelize
@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/passwordRecovery/confirmCode/PasswordRecoveryConfirmCodeViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PasswordRecoveryConfirmCodeViewModelFactory implements ConfirmCodeViewModelFactory {

    @NotNull
    public static final Parcelable.Creator<PasswordRecoveryConfirmCodeViewModelFactory> CREATOR = new C6460a();

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.confirmCode.PasswordRecoveryConfirmCodeViewModelFactory$a */
    public static final class C6460a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PasswordRecoveryConfirmCodeViewModelFactory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PasswordRecoveryConfirmCodeViewModelFactory();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PasswordRecoveryConfirmCodeViewModelFactory[] newArray(int i11) {
            return new PasswordRecoveryConfirmCodeViewModelFactory[i11];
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
        ProcessUseCase processUseCase = new ProcessUseCase(new ProcessRepositoryImpl(aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p()));
        C15163m c15163m = C15163m.f44855a;
        return new ConfirmCodeViewModel(processUseCase, c15163m.m52966a(), c15163m.m52967b(), C5753d.m23204h());
    }
}
