package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import tk.AbstractC21889f;
import tk.AbstractC21890g;

@Parcelize
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0014\u0015\u0016\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$TextConfig;", "<init>", "()V", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "S1", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "", "S", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)I", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "SmsTexts", "CallTexts", "EmailTexts", "LibverifyTexts", "TelegramTexts", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ConfirmCodeTextConfig implements ConfirmCodeConfig.TextConfig {

    @NotNull
    public static final Parcelable.Creator<ConfirmCodeTextConfig> CREATOR = new C6789a();

    @Parcelize
    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig$CallTexts;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "<init>", "()V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "I", "s", "getTitleText$annotations", "titleText", "b", "G1", "getSubTitleText$annotations", "subTitleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class CallTexts implements ConfirmCodeConfig.Texts {

        @NotNull
        public static final Parcelable.Creator<CallTexts> CREATOR = new C6784a();

        /* renamed from: a, reason: from kotlin metadata */
        public final int titleText = AbstractC21889f.f65149a;

        /* renamed from: b, reason: from kotlin metadata */
        public final int subTitleText = AbstractC21890g.f65162M;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$CallTexts$a */
        public static final class C6784a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CallTexts createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new CallTexts();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CallTexts[] newArray(int i11) {
                return new CallTexts[i11];
            }
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: G1, reason: from getter */
        public int getSubTitleText() {
            return this.subTitleText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: s, reason: from getter */
        public int getTitleText() {
            return this.titleText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig$EmailTexts;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "<init>", "()V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "I", "s", "getTitleText$annotations", "titleText", "b", "G1", "getSubTitleText$annotations", "subTitleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class EmailTexts implements ConfirmCodeConfig.Texts {

        @NotNull
        public static final Parcelable.Creator<EmailTexts> CREATOR = new C6785a();

        /* renamed from: a, reason: from kotlin metadata */
        public final int titleText = AbstractC21890g.f65164O;

        /* renamed from: b, reason: from kotlin metadata */
        public final int subTitleText = AbstractC21890g.f65163N;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$EmailTexts$a */
        public static final class C6785a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EmailTexts createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new EmailTexts();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EmailTexts[] newArray(int i11) {
                return new EmailTexts[i11];
            }
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: G1, reason: from getter */
        public int getSubTitleText() {
            return this.subTitleText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: s, reason: from getter */
        public int getTitleText() {
            return this.titleText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig$LibverifyTexts;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "<init>", "()V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "I", "s", "getTitleText$annotations", "titleText", "b", "G1", "getSubTitleText$annotations", "subTitleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class LibverifyTexts implements ConfirmCodeConfig.Texts {

        @NotNull
        public static final Parcelable.Creator<LibverifyTexts> CREATOR = new C6786a();

        /* renamed from: a, reason: from kotlin metadata */
        public final int titleText = AbstractC21890g.f65175Z;

        /* renamed from: b, reason: from kotlin metadata */
        public final int subTitleText = AbstractC21890g.f65165P;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$LibverifyTexts$a */
        public static final class C6786a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LibverifyTexts createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new LibverifyTexts();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LibverifyTexts[] newArray(int i11) {
                return new LibverifyTexts[i11];
            }
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: G1, reason: from getter */
        public int getSubTitleText() {
            return this.subTitleText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: s, reason: from getter */
        public int getTitleText() {
            return this.titleText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig$SmsTexts;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "<init>", "()V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "I", "s", "getTitleText$annotations", "titleText", "b", "G1", "getSubTitleText$annotations", "subTitleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class SmsTexts implements ConfirmCodeConfig.Texts {

        @NotNull
        public static final Parcelable.Creator<SmsTexts> CREATOR = new C6787a();

        /* renamed from: a, reason: from kotlin metadata */
        public final int titleText = AbstractC21890g.f65172W;

        /* renamed from: b, reason: from kotlin metadata */
        public final int subTitleText = AbstractC21890g.f65171V;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$SmsTexts$a */
        public static final class C6787a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SmsTexts createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new SmsTexts();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SmsTexts[] newArray(int i11) {
                return new SmsTexts[i11];
            }
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: G1, reason: from getter */
        public int getSubTitleText() {
            return this.subTitleText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: s, reason: from getter */
        public int getTitleText() {
            return this.titleText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig$TelegramTexts;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "<init>", "()V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "I", "s", "getTitleText$annotations", "titleText", "b", "G1", "getSubTitleText$annotations", "subTitleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class TelegramTexts implements ConfirmCodeConfig.Texts {

        @NotNull
        public static final Parcelable.Creator<TelegramTexts> CREATOR = new C6788a();

        /* renamed from: a, reason: from kotlin metadata */
        public final int titleText = AbstractC21890g.f65175Z;

        /* renamed from: b, reason: from kotlin metadata */
        public final int subTitleText = AbstractC21890g.f65173X;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$TelegramTexts$a */
        public static final class C6788a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TelegramTexts createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new TelegramTexts();
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TelegramTexts[] newArray(int i11) {
                return new TelegramTexts[i11];
            }
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: G1, reason: from getter */
        public int getSubTitleText() {
            return this.subTitleText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.Texts
        /* renamed from: s, reason: from getter */
        public int getTitleText() {
            return this.titleText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$a */
    public static final class C6789a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeTextConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ConfirmCodeTextConfig();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeTextConfig[] newArray(int i11) {
            return new ConfirmCodeTextConfig[i11];
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeTextConfig$b */
    public /* synthetic */ class C6790b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21641a;

        static {
            int[] iArr = new int[VerificationChannel.values().length];
            try {
                iArr[VerificationChannel.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationChannel.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationChannel.CALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VerificationChannel.SMS_SMART_DELIVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VerificationChannel.CALL_SMART_DELIVERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VerificationChannel.LIBVERIFY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VerificationChannel.TELEGRAM_VERIFY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f21641a = iArr;
        }
    }

    @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.TextConfig
    /* renamed from: S */
    public int mo26090S(VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        switch (C6790b.f21641a[channel.ordinal()]) {
            case 1:
                return AbstractC21890g.f65167R;
            case 2:
                return AbstractC21890g.f65169T;
            case 3:
                return AbstractC21890g.f65166Q;
            case 4:
                return AbstractC21890g.f65169T;
            case 5:
                return AbstractC21890g.f65166Q;
            case 6:
                return AbstractC21890g.f65168S;
            case 7:
                return AbstractC21890g.f65170U;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig.TextConfig
    /* renamed from: S1 */
    public ConfirmCodeConfig.Texts mo26091S1(VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        switch (C6790b.f21641a[channel.ordinal()]) {
            case 1:
                return new EmailTexts();
            case 2:
                return new SmsTexts();
            case 3:
                return new CallTexts();
            case 4:
                return new SmsTexts();
            case 5:
                return new CallTexts();
            case 6:
                return new LibverifyTexts();
            case 7:
                return new TelegramTexts();
            default:
                throw new NoWhenBranchMatchedException();
        }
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
}
