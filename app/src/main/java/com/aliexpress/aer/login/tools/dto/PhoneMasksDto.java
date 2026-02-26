package com.aliexpress.aer.login.tools.dto;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/PhoneMasksDto;", "", IWaStat.KEY_VERIFY_RESULT, "", "Lcom/aliexpress/aer/login/tools/dto/PhoneMasksDto$PhoneMaskDto;", "<init>", "(Ljava/util/List;)V", "getResult", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PhoneMaskDto", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PhoneMasksDto {

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @NotNull
    private final List<PhoneMaskDto> result;

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/PhoneMasksDto$PhoneMaskDto;", "", "code", "", "mask", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMask", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class PhoneMaskDto {

        @SerializedName("code")
        @NotNull
        private final String code;

        @SerializedName("mask")
        @NotNull
        private final String mask;

        public PhoneMaskDto(@NotNull String code, @NotNull String mask) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(mask, "mask");
            this.code = code;
            this.mask = mask;
        }

        public static /* synthetic */ PhoneMaskDto copy$default(PhoneMaskDto phoneMaskDto, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = phoneMaskDto.code;
            }
            if ((i11 & 2) != 0) {
                str2 = phoneMaskDto.mask;
            }
            return phoneMaskDto.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getMask() {
            return this.mask;
        }

        @NotNull
        public final PhoneMaskDto copy(@NotNull String code, @NotNull String mask) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(mask, "mask");
            return new PhoneMaskDto(code, mask);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhoneMaskDto)) {
                return false;
            }
            PhoneMaskDto phoneMaskDto = (PhoneMaskDto) other;
            return Intrinsics.areEqual(this.code, phoneMaskDto.code) && Intrinsics.areEqual(this.mask, phoneMaskDto.mask);
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getMask() {
            return this.mask;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.mask.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneMaskDto(code=" + this.code + ", mask=" + this.mask + ")";
        }
    }

    public PhoneMasksDto(@NotNull List<PhoneMaskDto> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhoneMasksDto copy$default(PhoneMasksDto phoneMasksDto, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = phoneMasksDto.result;
        }
        return phoneMasksDto.copy(list);
    }

    @NotNull
    public final List<PhoneMaskDto> component1() {
        return this.result;
    }

    @NotNull
    public final PhoneMasksDto copy(@NotNull List<PhoneMaskDto> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new PhoneMasksDto(result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhoneMasksDto) && Intrinsics.areEqual(this.result, ((PhoneMasksDto) other).result);
    }

    @NotNull
    public final List<PhoneMaskDto> getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    @NotNull
    public String toString() {
        return "PhoneMasksDto(result=" + this.result + ")";
    }
}
