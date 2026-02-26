package com.p130vk.sdk.api.widgets.dto;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.users.dto.UsersUserFull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m57991d2 = {"Lcom/vk/sdk/api/widgets/dto/WidgetsCommentRepliesItem;", "", "cid", "", "date", "likes", "Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetLikes;", "text", "", "uid", DictionaryKeys.V2_USER, "Lcom/vk/sdk/api/users/dto/UsersUserFull;", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetLikes;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/users/dto/UsersUserFull;)V", "getCid", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate", "getLikes", "()Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetLikes;", "getText", "()Ljava/lang/String;", "getUid", "getUser", "()Lcom/vk/sdk/api/users/dto/UsersUserFull;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetLikes;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/users/dto/UsersUserFull;)Lcom/vk/sdk/api/widgets/dto/WidgetsCommentRepliesItem;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WidgetsCommentRepliesItem {

    @SerializedName("cid")
    @Nullable
    private final Integer cid;

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("likes")
    @Nullable
    private final WidgetsWidgetLikes likes;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("uid")
    @Nullable
    private final Integer uid;

    @SerializedName(DictionaryKeys.V2_USER)
    @Nullable
    private final UsersUserFull user;

    public WidgetsCommentRepliesItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ WidgetsCommentRepliesItem copy$default(WidgetsCommentRepliesItem widgetsCommentRepliesItem, Integer num, Integer num2, WidgetsWidgetLikes widgetsWidgetLikes, String str, Integer num3, UsersUserFull usersUserFull, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = widgetsCommentRepliesItem.cid;
        }
        if ((i11 & 2) != 0) {
            num2 = widgetsCommentRepliesItem.date;
        }
        if ((i11 & 4) != 0) {
            widgetsWidgetLikes = widgetsCommentRepliesItem.likes;
        }
        if ((i11 & 8) != 0) {
            str = widgetsCommentRepliesItem.text;
        }
        if ((i11 & 16) != 0) {
            num3 = widgetsCommentRepliesItem.uid;
        }
        if ((i11 & 32) != 0) {
            usersUserFull = widgetsCommentRepliesItem.user;
        }
        Integer num4 = num3;
        UsersUserFull usersUserFull2 = usersUserFull;
        return widgetsCommentRepliesItem.copy(num, num2, widgetsWidgetLikes, str, num4, usersUserFull2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getCid() {
        return this.cid;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final WidgetsWidgetLikes getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getUid() {
        return this.uid;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final UsersUserFull getUser() {
        return this.user;
    }

    @NotNull
    public final WidgetsCommentRepliesItem copy(@Nullable Integer cid, @Nullable Integer date, @Nullable WidgetsWidgetLikes likes, @Nullable String text, @Nullable Integer uid, @Nullable UsersUserFull user) {
        return new WidgetsCommentRepliesItem(cid, date, likes, text, uid, user);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetsCommentRepliesItem)) {
            return false;
        }
        WidgetsCommentRepliesItem widgetsCommentRepliesItem = (WidgetsCommentRepliesItem) other;
        return Intrinsics.areEqual(this.cid, widgetsCommentRepliesItem.cid) && Intrinsics.areEqual(this.date, widgetsCommentRepliesItem.date) && Intrinsics.areEqual(this.likes, widgetsCommentRepliesItem.likes) && Intrinsics.areEqual(this.text, widgetsCommentRepliesItem.text) && Intrinsics.areEqual(this.uid, widgetsCommentRepliesItem.uid) && Intrinsics.areEqual(this.user, widgetsCommentRepliesItem.user);
    }

    @Nullable
    public final Integer getCid() {
        return this.cid;
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    public final WidgetsWidgetLikes getLikes() {
        return this.likes;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final Integer getUid() {
        return this.uid;
    }

    @Nullable
    public final UsersUserFull getUser() {
        return this.user;
    }

    public int hashCode() {
        Integer num = this.cid;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.date;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        WidgetsWidgetLikes widgetsWidgetLikes = this.likes;
        int iHashCode3 = (iHashCode2 + (widgetsWidgetLikes == null ? 0 : widgetsWidgetLikes.hashCode())) * 31;
        String str = this.text;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.uid;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        UsersUserFull usersUserFull = this.user;
        return iHashCode5 + (usersUserFull != null ? usersUserFull.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WidgetsCommentRepliesItem(cid=" + this.cid + ", date=" + this.date + ", likes=" + this.likes + ", text=" + this.text + ", uid=" + this.uid + ", user=" + this.user + ")";
    }

    public WidgetsCommentRepliesItem(@Nullable Integer num, @Nullable Integer num2, @Nullable WidgetsWidgetLikes widgetsWidgetLikes, @Nullable String str, @Nullable Integer num3, @Nullable UsersUserFull usersUserFull) {
        this.cid = num;
        this.date = num2;
        this.likes = widgetsWidgetLikes;
        this.text = str;
        this.uid = num3;
        this.user = usersUserFull;
    }

    public /* synthetic */ WidgetsCommentRepliesItem(Integer num, Integer num2, WidgetsWidgetLikes widgetsWidgetLikes, String str, Integer num3, UsersUserFull usersUserFull, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : widgetsWidgetLikes, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : num3, (i11 & 32) != 0 ? null : usersUserFull);
    }
}
