package com.aliexpress.aer.login.tools.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody;", "", "processState", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessState;", "<init>", "(Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessState;)V", "getProcessState", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessState;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ProcessState", "ProcessType", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProcessStateRequestBody {

    @NotNull
    private final ProcessState processState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "RECOVER_PASSWORD", "LOGIN_BY_EMAIL", "ENTRY_BY_SNS", "REGISTER_BY_PHONE", "LOGIN_BY_PHONE", "RELOGIN_BY_PHONE", "RELOGIN_BY_SNS", "RELOGIN_BY_EMAIL", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ProcessType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ProcessType[] $VALUES;
        public static final ProcessType DEFAULT = new ProcessType("DEFAULT", 0);
        public static final ProcessType RECOVER_PASSWORD = new ProcessType("RECOVER_PASSWORD", 1);
        public static final ProcessType LOGIN_BY_EMAIL = new ProcessType("LOGIN_BY_EMAIL", 2);
        public static final ProcessType ENTRY_BY_SNS = new ProcessType("ENTRY_BY_SNS", 3);
        public static final ProcessType REGISTER_BY_PHONE = new ProcessType("REGISTER_BY_PHONE", 4);
        public static final ProcessType LOGIN_BY_PHONE = new ProcessType("LOGIN_BY_PHONE", 5);
        public static final ProcessType RELOGIN_BY_PHONE = new ProcessType("RELOGIN_BY_PHONE", 6);
        public static final ProcessType RELOGIN_BY_SNS = new ProcessType("RELOGIN_BY_SNS", 7);
        public static final ProcessType RELOGIN_BY_EMAIL = new ProcessType("RELOGIN_BY_EMAIL", 8);

        private static final /* synthetic */ ProcessType[] $values() {
            return new ProcessType[]{DEFAULT, RECOVER_PASSWORD, LOGIN_BY_EMAIL, ENTRY_BY_SNS, REGISTER_BY_PHONE, LOGIN_BY_PHONE, RELOGIN_BY_PHONE, RELOGIN_BY_SNS, RELOGIN_BY_EMAIL};
        }

        static {
            ProcessType[] processTypeArr$values = $values();
            $VALUES = processTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(processTypeArr$values);
        }

        private ProcessType(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ProcessType> getEntries() {
            return $ENTRIES;
        }

        public static ProcessType valueOf(String str) {
            return (ProcessType) Enum.valueOf(ProcessType.class, str);
        }

        public static ProcessType[] values() {
            return (ProcessType[]) $VALUES.clone();
        }
    }

    public ProcessStateRequestBody(@NotNull ProcessState processState) {
        Intrinsics.checkNotNullParameter(processState, "processState");
        this.processState = processState;
    }

    public static /* synthetic */ ProcessStateRequestBody copy$default(ProcessStateRequestBody processStateRequestBody, ProcessState processState, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            processState = processStateRequestBody.processState;
        }
        return processStateRequestBody.copy(processState);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ProcessState getProcessState() {
        return this.processState;
    }

    @NotNull
    public final ProcessStateRequestBody copy(@NotNull ProcessState processState) {
        Intrinsics.checkNotNullParameter(processState, "processState");
        return new ProcessStateRequestBody(processState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProcessStateRequestBody) && Intrinsics.areEqual(this.processState, ((ProcessStateRequestBody) other).processState);
    }

    @NotNull
    public final ProcessState getProcessState() {
        return this.processState;
    }

    public int hashCode() {
        return this.processState.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProcessStateRequestBody(processState=" + this.processState + ")";
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessState;", "", "processType", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessType;", "email", "", "snsType", "phone", "<init>", "(Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProcessType", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateRequestBody$ProcessType;", "getEmail", "()Ljava/lang/String;", "getSnsType", "getPhone", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ProcessState {

        @Nullable
        private final String email;

        @Nullable
        private final String phone;

        @NotNull
        private final ProcessType processType;

        @Nullable
        private final String snsType;

        public ProcessState(@NotNull ProcessType processType, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(processType, "processType");
            this.processType = processType;
            this.email = str;
            this.snsType = str2;
            this.phone = str3;
        }

        public static /* synthetic */ ProcessState copy$default(ProcessState processState, ProcessType processType, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                processType = processState.processType;
            }
            if ((i11 & 2) != 0) {
                str = processState.email;
            }
            if ((i11 & 4) != 0) {
                str2 = processState.snsType;
            }
            if ((i11 & 8) != 0) {
                str3 = processState.phone;
            }
            return processState.copy(processType, str, str2, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ProcessType getProcessType() {
            return this.processType;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getSnsType() {
            return this.snsType;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getPhone() {
            return this.phone;
        }

        @NotNull
        public final ProcessState copy(@NotNull ProcessType processType, @Nullable String email, @Nullable String snsType, @Nullable String phone) {
            Intrinsics.checkNotNullParameter(processType, "processType");
            return new ProcessState(processType, email, snsType, phone);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProcessState)) {
                return false;
            }
            ProcessState processState = (ProcessState) other;
            return this.processType == processState.processType && Intrinsics.areEqual(this.email, processState.email) && Intrinsics.areEqual(this.snsType, processState.snsType) && Intrinsics.areEqual(this.phone, processState.phone);
        }

        @Nullable
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        public final String getPhone() {
            return this.phone;
        }

        @NotNull
        public final ProcessType getProcessType() {
            return this.processType;
        }

        @Nullable
        public final String getSnsType() {
            return this.snsType;
        }

        public int hashCode() {
            int iHashCode = this.processType.hashCode() * 31;
            String str = this.email;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.snsType;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.phone;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProcessState(processType=" + this.processType + ", email=" + this.email + ", snsType=" + this.snsType + ", phone=" + this.phone + ")";
        }

        public /* synthetic */ ProcessState(ProcessType processType, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(processType, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
        }
    }
}
