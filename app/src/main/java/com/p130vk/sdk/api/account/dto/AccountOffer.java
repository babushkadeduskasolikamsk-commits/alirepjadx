package com.p130vk.sdk.api.account.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u00018B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010(\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0005HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017¨\u00069"}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountOffer;", "", "description", "", "id", "", "img", "instruction", "instructionHtml", "price", "shortDescription", "tag", ShareConstants.SHARE_TITLE, "currencyAmount", "", "linkId", "linkType", "Lcom/vk/sdk/api/account/dto/AccountOffer$LinkType;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Lcom/vk/sdk/api/account/dto/AccountOffer$LinkType;)V", "getCurrencyAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDescription", "()Ljava/lang/String;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImg", "getInstruction", "getInstructionHtml", "getLinkId", "getLinkType", "()Lcom/vk/sdk/api/account/dto/AccountOffer$LinkType;", "getPrice", "getShortDescription", "getTag", "getTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Lcom/vk/sdk/api/account/dto/AccountOffer$LinkType;)Lcom/vk/sdk/api/account/dto/AccountOffer;", "equals", "", "other", "hashCode", "toString", "LinkType", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AccountOffer {

    @SerializedName("currency_amount")
    @Nullable
    private final Float currencyAmount;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("img")
    @Nullable
    private final String img;

    @SerializedName("instruction")
    @Nullable
    private final String instruction;

    @SerializedName("instruction_html")
    @Nullable
    private final String instructionHtml;

    @SerializedName("link_id")
    @Nullable
    private final Integer linkId;

    @SerializedName("link_type")
    @Nullable
    private final LinkType linkType;

    @SerializedName("price")
    @Nullable
    private final Integer price;

    @SerializedName("short_description")
    @Nullable
    private final String shortDescription;

    @SerializedName("tag")
    @Nullable
    private final String tag;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountOffer$LinkType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PROFILE", "GROUP", "APP", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum LinkType {
        PROFILE("profile"),
        GROUP("group"),
        APP("app");


        @NotNull
        private final String value;

        LinkType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public AccountOffer() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ AccountOffer copy$default(AccountOffer accountOffer, String str, Integer num, String str2, String str3, String str4, Integer num2, String str5, String str6, String str7, Float f11, Integer num3, LinkType linkType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountOffer.description;
        }
        if ((i11 & 2) != 0) {
            num = accountOffer.id;
        }
        if ((i11 & 4) != 0) {
            str2 = accountOffer.img;
        }
        if ((i11 & 8) != 0) {
            str3 = accountOffer.instruction;
        }
        if ((i11 & 16) != 0) {
            str4 = accountOffer.instructionHtml;
        }
        if ((i11 & 32) != 0) {
            num2 = accountOffer.price;
        }
        if ((i11 & 64) != 0) {
            str5 = accountOffer.shortDescription;
        }
        if ((i11 & 128) != 0) {
            str6 = accountOffer.tag;
        }
        if ((i11 & 256) != 0) {
            str7 = accountOffer.title;
        }
        if ((i11 & 512) != 0) {
            f11 = accountOffer.currencyAmount;
        }
        if ((i11 & 1024) != 0) {
            num3 = accountOffer.linkId;
        }
        if ((i11 & 2048) != 0) {
            linkType = accountOffer.linkType;
        }
        Integer num4 = num3;
        LinkType linkType2 = linkType;
        String str8 = str7;
        Float f12 = f11;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        Integer num5 = num2;
        return accountOffer.copy(str, num, str2, str3, str11, num5, str9, str10, str8, f12, num4, linkType2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Float getCurrencyAmount() {
        return this.currencyAmount;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getLinkId() {
        return this.linkId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final LinkType getLinkType() {
        return this.linkType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getInstruction() {
        return this.instruction;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getInstructionHtml() {
        return this.instructionHtml;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getPrice() {
        return this.price;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final AccountOffer copy(@Nullable String description, @Nullable Integer id2, @Nullable String img, @Nullable String instruction, @Nullable String instructionHtml, @Nullable Integer price, @Nullable String shortDescription, @Nullable String tag, @Nullable String title, @Nullable Float currencyAmount, @Nullable Integer linkId, @Nullable LinkType linkType) {
        return new AccountOffer(description, id2, img, instruction, instructionHtml, price, shortDescription, tag, title, currencyAmount, linkId, linkType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountOffer)) {
            return false;
        }
        AccountOffer accountOffer = (AccountOffer) other;
        return Intrinsics.areEqual(this.description, accountOffer.description) && Intrinsics.areEqual(this.id, accountOffer.id) && Intrinsics.areEqual(this.img, accountOffer.img) && Intrinsics.areEqual(this.instruction, accountOffer.instruction) && Intrinsics.areEqual(this.instructionHtml, accountOffer.instructionHtml) && Intrinsics.areEqual(this.price, accountOffer.price) && Intrinsics.areEqual(this.shortDescription, accountOffer.shortDescription) && Intrinsics.areEqual(this.tag, accountOffer.tag) && Intrinsics.areEqual(this.title, accountOffer.title) && Intrinsics.areEqual((Object) this.currencyAmount, (Object) accountOffer.currencyAmount) && Intrinsics.areEqual(this.linkId, accountOffer.linkId) && this.linkType == accountOffer.linkType;
    }

    @Nullable
    public final Float getCurrencyAmount() {
        return this.currencyAmount;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getImg() {
        return this.img;
    }

    @Nullable
    public final String getInstruction() {
        return this.instruction;
    }

    @Nullable
    public final String getInstructionHtml() {
        return this.instructionHtml;
    }

    @Nullable
    public final Integer getLinkId() {
        return this.linkId;
    }

    @Nullable
    public final LinkType getLinkType() {
        return this.linkType;
    }

    @Nullable
    public final Integer getPrice() {
        return this.price;
    }

    @Nullable
    public final String getShortDescription() {
        return this.shortDescription;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.id;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.img;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instruction;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instructionHtml;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.price;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.shortDescription;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tag;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f11 = this.currencyAmount;
        int iHashCode10 = (iHashCode9 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Integer num3 = this.linkId;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        LinkType linkType = this.linkType;
        return iHashCode11 + (linkType != null ? linkType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccountOffer(description=" + this.description + ", id=" + this.id + ", img=" + this.img + ", instruction=" + this.instruction + ", instructionHtml=" + this.instructionHtml + ", price=" + this.price + ", shortDescription=" + this.shortDescription + ", tag=" + this.tag + ", title=" + this.title + ", currencyAmount=" + this.currencyAmount + ", linkId=" + this.linkId + ", linkType=" + this.linkType + ")";
    }

    public AccountOffer(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Float f11, @Nullable Integer num3, @Nullable LinkType linkType) {
        this.description = str;
        this.id = num;
        this.img = str2;
        this.instruction = str3;
        this.instructionHtml = str4;
        this.price = num2;
        this.shortDescription = str5;
        this.tag = str6;
        this.title = str7;
        this.currencyAmount = f11;
        this.linkId = num3;
        this.linkType = linkType;
    }

    public /* synthetic */ AccountOffer(String str, Integer num, String str2, String str3, String str4, Integer num2, String str5, String str6, String str7, Float f11, Integer num3, LinkType linkType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : num2, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? null : f11, (i11 & 1024) != 0 ? null : num3, (i11 & 2048) != 0 ? null : linkType);
    }
}
