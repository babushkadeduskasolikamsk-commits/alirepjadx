package com.aliexpress.aer.change.p068ui.changePhone;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.change.data.repositories.ChangePhoneAttemptNewRepository;
import com.aliexpress.aer.change.data.repositories.ChangePhoneAttemptOldRepository;
import com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository;
import com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyNewRepository;
import com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModel;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeViewModelFactory;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneViewModel;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl;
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

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changePhone/ChangePhoneViewModelFactory;", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodViewModelFactory;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "ConfirmCodeOldViewModelFactory", "ConfirmCodeNewViewModelFactory", "EnterPhoneViewModelFactory", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ChangePhoneViewModelFactory implements ChooseVerificationMethodViewModelFactory {

    @Parcelize
    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changePhone/ChangePhoneViewModelFactory$ConfirmCodeNewViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ConfirmCodeNewViewModelFactory implements ConfirmCodeViewModelFactory {

        @NotNull
        public static final Parcelable.Creator<ConfirmCodeNewViewModelFactory> CREATOR = new C4645a();

        /* renamed from: com.aliexpress.aer.change.ui.changePhone.ChangePhoneViewModelFactory$ConfirmCodeNewViewModelFactory$a */
        public static final class C4645a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConfirmCodeNewViewModelFactory createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new ConfirmCodeNewViewModelFactory();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConfirmCodeNewViewModelFactory[] newArray(int i11) {
                return new ConfirmCodeNewViewModelFactory[i11];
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
            if (Intrinsics.areEqual(modelClass, ConfirmCodeViewModel.class)) {
                C4603d.a aVar = C4603d.f16735t;
                return new ConfirmCodeViewModel(new ProcessUseCase(new ProcessRepositoryImpl(aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p())), new ChangePhoneAttemptNewRepository(aVar.m19293p()), new VerificationResendCodeRepositoryImpl(aVar.m19293p()), C5753d.m23204h());
            }
            Object objNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (AbstractC2165o0) objNewInstance;
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changePhone/ChangePhoneViewModelFactory$ConfirmCodeOldViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "<init>", "()V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ConfirmCodeOldViewModelFactory implements ConfirmCodeViewModelFactory {

        @NotNull
        public static final Parcelable.Creator<ConfirmCodeOldViewModelFactory> CREATOR = new C4646a();

        /* renamed from: com.aliexpress.aer.change.ui.changePhone.ChangePhoneViewModelFactory$ConfirmCodeOldViewModelFactory$a */
        public static final class C4646a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConfirmCodeOldViewModelFactory createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new ConfirmCodeOldViewModelFactory();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConfirmCodeOldViewModelFactory[] newArray(int i11) {
                return new ConfirmCodeOldViewModelFactory[i11];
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
            if (Intrinsics.areEqual(modelClass, ConfirmCodeViewModel.class)) {
                C4603d.a aVar = C4603d.f16735t;
                return new ConfirmCodeViewModel(new ProcessUseCase(new ProcessRepositoryImpl(aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p())), new ChangePhoneAttemptOldRepository(aVar.m19293p()), new VerificationResendCodeRepositoryImpl(aVar.m19293p()), C5753d.m23204h());
            }
            Object objNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (AbstractC2165o0) objNewInstance;
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changePhone/ChangePhoneViewModelFactory$EnterPhoneViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel$Factory;", "", "flowSessionId", "<init>", "(Ljava/lang/String;)V", "Landroidx/lifecycle/o0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/o0;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "Ljava/lang/String;", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class EnterPhoneViewModelFactory implements EnterPhoneViewModel.Factory {

        @NotNull
        public static final Parcelable.Creator<EnterPhoneViewModelFactory> CREATOR = new C4647a();

        /* renamed from: a, reason: from kotlin metadata */
        public final String flowSessionId;

        /* renamed from: com.aliexpress.aer.change.ui.changePhone.ChangePhoneViewModelFactory$EnterPhoneViewModelFactory$a */
        public static final class C4647a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnterPhoneViewModelFactory createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EnterPhoneViewModelFactory(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EnterPhoneViewModelFactory[] newArray(int i11) {
                return new EnterPhoneViewModelFactory[i11];
            }
        }

        public EnterPhoneViewModelFactory(String flowSessionId) {
            Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
            this.flowSessionId = flowSessionId;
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
            dest.writeString(this.flowSessionId);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            String str = this.flowSessionId;
            C4603d.a aVar = C4603d.f16735t;
            return new EnterPhoneViewModel(str, new GetPhoneMasksRepositoryImpl(aVar.m19293p()), new ChangePhoneInitVerifyNewRepository(aVar.m19293p()), new UserCredentialsChangeAnalyticsImpl());
        }
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory, androidx.view.C2169q0.b
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC2165o0 create(@NotNull Class cls, @NotNull AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory, androidx.view.C2169q0.b
    @NotNull
    public <T extends AbstractC2165o0> T create(@NotNull Class<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, ChooseVerificationMethodViewModel.class)) {
            C4603d.a aVar = C4603d.f16735t;
            return new ChooseVerificationMethodViewModel(new InitVerifyConfigRepositoryImpl(aVar.m19293p()), new ChangePhoneInitVerifyAccountRepository(aVar.m19293p()));
        }
        T tNewInstance = modelClass.newInstance();
        Intrinsics.checkNotNullExpressionValue(tNewInstance, "newInstance(...)");
        return tNewInstance;
    }
}
