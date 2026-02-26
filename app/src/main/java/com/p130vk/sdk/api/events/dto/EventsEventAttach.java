package com.p130vk.sdk.api.events.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFullMemberStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001cJj\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, m57991d2 = {"Lcom/vk/sdk/api/events/dto/EventsEventAttach;", "", "buttonText", "", "friends", "", "", "id", "isFavorite", "", "text", "address", "memberStatus", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;", "time", "(Ljava/lang/String;Ljava/util/List;IZLjava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;Ljava/lang/Integer;)V", "getAddress", "()Ljava/lang/String;", "getButtonText", "getFriends", "()Ljava/util/List;", "getId", "()I", "()Z", "getMemberStatus", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;", "getText", "getTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/util/List;IZLjava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;Ljava/lang/Integer;)Lcom/vk/sdk/api/events/dto/EventsEventAttach;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EventsEventAttach {

    @SerializedName("address")
    @Nullable
    private final String address;

    @SerializedName("button_text")
    @NotNull
    private final String buttonText;

    @SerializedName("friends")
    @NotNull
    private final List<Integer> friends;

    @SerializedName("id")
    private final int id;

    @SerializedName("is_favorite")
    private final boolean isFavorite;

    @SerializedName("member_status")
    @Nullable
    private final GroupsGroupFullMemberStatus memberStatus;

    @SerializedName("text")
    @NotNull
    private final String text;

    @SerializedName("time")
    @Nullable
    private final Integer time;

    public EventsEventAttach(@NotNull String buttonText, @NotNull List<Integer> friends, int i11, boolean z11, @NotNull String text, @Nullable String str, @Nullable GroupsGroupFullMemberStatus groupsGroupFullMemberStatus, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(friends, "friends");
        Intrinsics.checkNotNullParameter(text, "text");
        this.buttonText = buttonText;
        this.friends = friends;
        this.id = i11;
        this.isFavorite = z11;
        this.text = text;
        this.address = str;
        this.memberStatus = groupsGroupFullMemberStatus;
        this.time = num;
    }

    public static /* synthetic */ EventsEventAttach copy$default(EventsEventAttach eventsEventAttach, String str, List list, int i11, boolean z11, String str2, String str3, GroupsGroupFullMemberStatus groupsGroupFullMemberStatus, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = eventsEventAttach.buttonText;
        }
        if ((i12 & 2) != 0) {
            list = eventsEventAttach.friends;
        }
        if ((i12 & 4) != 0) {
            i11 = eventsEventAttach.id;
        }
        if ((i12 & 8) != 0) {
            z11 = eventsEventAttach.isFavorite;
        }
        if ((i12 & 16) != 0) {
            str2 = eventsEventAttach.text;
        }
        if ((i12 & 32) != 0) {
            str3 = eventsEventAttach.address;
        }
        if ((i12 & 64) != 0) {
            groupsGroupFullMemberStatus = eventsEventAttach.memberStatus;
        }
        if ((i12 & 128) != 0) {
            num = eventsEventAttach.time;
        }
        GroupsGroupFullMemberStatus groupsGroupFullMemberStatus2 = groupsGroupFullMemberStatus;
        Integer num2 = num;
        String str4 = str2;
        String str5 = str3;
        return eventsEventAttach.copy(str, list, i11, z11, str4, str5, groupsGroupFullMemberStatus2, num2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.friends;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final GroupsGroupFullMemberStatus getMemberStatus() {
        return this.memberStatus;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getTime() {
        return this.time;
    }

    @NotNull
    public final EventsEventAttach copy(@NotNull String buttonText, @NotNull List<Integer> friends, int id2, boolean isFavorite, @NotNull String text, @Nullable String address, @Nullable GroupsGroupFullMemberStatus memberStatus, @Nullable Integer time) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(friends, "friends");
        Intrinsics.checkNotNullParameter(text, "text");
        return new EventsEventAttach(buttonText, friends, id2, isFavorite, text, address, memberStatus, time);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventsEventAttach)) {
            return false;
        }
        EventsEventAttach eventsEventAttach = (EventsEventAttach) other;
        return Intrinsics.areEqual(this.buttonText, eventsEventAttach.buttonText) && Intrinsics.areEqual(this.friends, eventsEventAttach.friends) && this.id == eventsEventAttach.id && this.isFavorite == eventsEventAttach.isFavorite && Intrinsics.areEqual(this.text, eventsEventAttach.text) && Intrinsics.areEqual(this.address, eventsEventAttach.address) && this.memberStatus == eventsEventAttach.memberStatus && Intrinsics.areEqual(this.time, eventsEventAttach.time);
    }

    @Nullable
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final List<Integer> getFriends() {
        return this.friends;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final GroupsGroupFullMemberStatus getMemberStatus() {
        return this.memberStatus;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final Integer getTime() {
        return this.time;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.buttonText.hashCode() * 31) + this.friends.hashCode()) * 31) + this.id) * 31;
        boolean z11 = this.isFavorite;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int iHashCode2 = (((iHashCode + i11) * 31) + this.text.hashCode()) * 31;
        String str = this.address;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        GroupsGroupFullMemberStatus groupsGroupFullMemberStatus = this.memberStatus;
        int iHashCode4 = (iHashCode3 + (groupsGroupFullMemberStatus == null ? 0 : groupsGroupFullMemberStatus.hashCode())) * 31;
        Integer num = this.time;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    @NotNull
    public String toString() {
        return "EventsEventAttach(buttonText=" + this.buttonText + ", friends=" + this.friends + ", id=" + this.id + ", isFavorite=" + this.isFavorite + ", text=" + this.text + ", address=" + this.address + ", memberStatus=" + this.memberStatus + ", time=" + this.time + ")";
    }

    public /* synthetic */ EventsEventAttach(String str, List list, int i11, boolean z11, String str2, String str3, GroupsGroupFullMemberStatus groupsGroupFullMemberStatus, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i11, z11, str2, (i12 & 32) != 0 ? null : str3, (i12 & 64) != 0 ? null : groupsGroupFullMemberStatus, (i12 & 128) != 0 ? null : num);
    }
}
