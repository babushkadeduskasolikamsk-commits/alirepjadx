package com.p130vk.sdk.api.users.dto;

import com.aliexpress.framework.pojo.MailingAddress;
import com.google.gson.AbstractC12373i;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.audio.dto.AudioAudio;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseCountry;
import com.p130vk.sdk.api.base.dto.BaseCropPhoto;
import com.p130vk.sdk.api.base.dto.BaseObject;
import com.p130vk.sdk.api.base.dto.BaseSex;
import com.p130vk.sdk.api.friends.dto.FriendsFriendStatusStatus;
import com.p130vk.sdk.api.friends.dto.FriendsRequestsMutual;
import com.p130vk.sdk.api.groups.dto.GroupsAddressesInfo;
import com.p130vk.sdk.api.groups.dto.GroupsContactsItem;
import com.p130vk.sdk.api.groups.dto.GroupsCountersGroup;
import com.p130vk.sdk.api.groups.dto.GroupsCover;
import com.p130vk.sdk.api.groups.dto.GroupsGroupAdminLevel;
import com.p130vk.sdk.api.groups.dto.GroupsGroupBanInfo;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFullAgeLimits;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFullMemberStatus;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFullSection;
import com.p130vk.sdk.api.groups.dto.GroupsGroupIsClosed;
import com.p130vk.sdk.api.groups.dto.GroupsGroupType;
import com.p130vk.sdk.api.groups.dto.GroupsLinksItem;
import com.p130vk.sdk.api.groups.dto.GroupsLiveCovers;
import com.p130vk.sdk.api.groups.dto.GroupsMarketInfo;
import com.p130vk.sdk.api.groups.dto.GroupsOnlineStatus;
import com.p130vk.sdk.api.groups.dto.GroupsPhotoSize;
import com.p130vk.sdk.api.video.dto.VideoLiveInfo;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem;", "", "()V", "Deserializer", "GroupsGroupFull", "UsersUserXtrType", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$UsersUserXtrType;", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull;", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public abstract class UsersSubscriptionsItem {

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$Deserializer;", "Lcom/google/gson/h;", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem;", "<init>", "()V", "Lcom/google/gson/i;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/g;", "context", "deserialize", "(Lcom/google/gson/i;Ljava/lang/reflect/Type;Lcom/google/gson/g;)Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem;", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final class Deserializer implements InterfaceC12372h {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        @Override // com.google.gson.InterfaceC12372h
        @NotNull
        public UsersSubscriptionsItem deserialize(@NotNull AbstractC12373i json, @Nullable Type typeOfT, @NotNull InterfaceC12367g context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(context, "context");
            String strMo44626k = json.m44643d().m44848t("type").mo44626k();
            if (strMo44626k != null) {
                switch (strMo44626k.hashCode()) {
                    case -309425751:
                        if (strMo44626k.equals("profile")) {
                            Object objMo44629a = context.mo44629a(json, UsersUserXtrType.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a, "context.deserialize(json…sUserXtrType::class.java)");
                            return (UsersSubscriptionsItem) objMo44629a;
                        }
                        break;
                    case 3433103:
                        if (strMo44626k.equals("page")) {
                            Object objMo44629a2 = context.mo44629a(json, GroupsGroupFull.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a2, "context.deserialize(json…upsGroupFull::class.java)");
                            return (UsersSubscriptionsItem) objMo44629a2;
                        }
                        break;
                    case 96891546:
                        if (strMo44626k.equals("event")) {
                            Object objMo44629a3 = context.mo44629a(json, GroupsGroupFull.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a3, "context.deserialize(json…upsGroupFull::class.java)");
                            return (UsersSubscriptionsItem) objMo44629a3;
                        }
                        break;
                    case 98629247:
                        if (strMo44626k.equals("group")) {
                            Object objMo44629a4 = context.mo44629a(json, GroupsGroupFull.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a4, "context.deserialize(json…upsGroupFull::class.java)");
                            return (UsersSubscriptionsItem) objMo44629a4;
                        }
                        break;
                }
            }
            throw new IllegalStateException("no mapping for the type:" + strMo44626k);
        }
    }

    @Metadata(m57990d1 = {"\u0000Û\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\bº\u0001\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u00ad\u0002Bå\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0016\u0012\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101\u0012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000204\u0018\u000101\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000106\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010C\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010E\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010K\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010P\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010G\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010V\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010[\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010n\u001a\u0004\u0018\u00010o¢\u0006\u0002\u0010pJ\n\u0010Ô\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010Õ\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010Ö\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010×\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0012\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\f\u0010Ù\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0012\u0010Ú\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\u0012\u0010Û\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\u0012\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\u0012\u0010Ý\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\f\u0010Þ\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010ß\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010à\u0001\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\f\u0010á\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010â\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ã\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ä\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010å\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010æ\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ç\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010è\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0012\u0010é\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\f\u0010ê\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010ë\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ì\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010í\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010î\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\u0012\u0010ï\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\u0012\u0010ð\u0001\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101HÆ\u0003J\u0012\u0010ñ\u0001\u001a\n\u0012\u0004\u0012\u000204\u0018\u000101HÆ\u0003J\f\u0010ò\u0001\u001a\u0004\u0018\u000106HÆ\u0003J\f\u0010ó\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010ô\u0001\u001a\u0004\u0018\u000109HÆ\u0003J\f\u0010õ\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ö\u0001\u001a\u0004\u0018\u000109HÆ\u0003J\f\u0010÷\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ø\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ù\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010ú\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010û\u0001\u001a\u0004\u0018\u00010@HÆ\u0003J\u0012\u0010ü\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\f\u0010ý\u0001\u001a\u0004\u0018\u00010CHÆ\u0003J\f\u0010þ\u0001\u001a\u0004\u0018\u00010EHÆ\u0003J\u0012\u0010ÿ\u0001\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\f\u0010\u0080\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0012\u0010\u0081\u0002\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\u0012\u0010\u0082\u0002\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\f\u0010\u0083\u0002\u001a\u0004\u0018\u00010KHÆ\u0003J\u0012\u0010\u0084\u0002\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\u0012\u0010\u0085\u0002\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\u0012\u0010\u0086\u0002\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\f\u0010\u0087\u0002\u001a\u0004\u0018\u00010PHÆ\u0003J\u0012\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\u0012\u0010\u0089\u0002\u001a\u0004\u0018\u00010GHÆ\u0003¢\u0006\u0003\u0010\u0082\u0001J\f\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u008b\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u008d\u0002\u001a\u0004\u0018\u00010VHÆ\u0003J\f\u0010\u008e\u0002\u001a\u0004\u0018\u00010XHÆ\u0003J\f\u0010\u008f\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0090\u0002\u001a\u0004\u0018\u00010[HÆ\u0003J\f\u0010\u0091\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0092\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0012\u0010\u0093\u0002\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\u0012\u0010\u0094\u0002\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u008c\u0001J\f\u0010\u0095\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u0096\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0097\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u0098\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u0099\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u009a\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u009d\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u009f\u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010 \u0002\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010¡\u0002\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\f\u0010¢\u0002\u001a\u0004\u0018\u00010lHÆ\u0003J\f\u0010£\u0002\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010¤\u0002\u001a\u0004\u0018\u00010oHÆ\u0003J\f\u0010¥\u0002\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jò\u0007\u0010¦\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001012\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00108\u001a\u0004\u0018\u0001092\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010B\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010K2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010P2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010R\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010U\u001a\u0004\u0018\u00010V2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010[2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010oHÆ\u0001¢\u0006\u0003\u0010§\u0002J\u0016\u0010¨\u0002\u001a\u00020G2\n\u0010©\u0002\u001a\u0005\u0018\u00010ª\u0002HÖ\u0003J\n\u0010«\u0002\u001a\u00020\u0016HÖ\u0001J\n\u0010¬\u0002\u001a\u00020\u0013HÖ\u0001R\u0018\u0010'\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u0018\u0010J\u001a\u0004\u0018\u00010K8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010tR\u0018\u0010Z\u001a\u0004\u0018\u00010[8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010vR\u0018\u0010B\u001a\u0004\u0018\u00010C8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010xR\u0018\u0010D\u001a\u0004\u0018\u00010E8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\by\u0010zR\u0018\u0010&\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b{\u0010|R\u0018\u0010<\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b}\u0010|R\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b~\u0010|R\u0018\u0010%\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010|R\u0019\u0010>\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010|R\u001d\u0010M\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u0083\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010N\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0082\u0001R\u0019\u0010!\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010|R\u0019\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010|R\u0019\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010|R\u0019\u0010$\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010|R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R \u00103\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001018\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010*\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010`\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010rR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010rR\u0019\u0010i\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010rR\u001d\u0010_\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b\u009b\u0001\u0010\u008c\u0001R\u001d\u0010(\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b\u009c\u0001\u0010\u008c\u0001R\u001d\u0010I\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u0083\u0001\u001a\u0006\b\u009d\u0001\u0010\u0082\u0001R\u001d\u0010F\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u0083\u0001\u001a\u0006\b\u009e\u0001\u0010\u0082\u0001R\u0019\u0010)\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010|R\u001d\u0010R\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u0083\u0001\u001a\u0006\b \u0001\u0010\u0082\u0001R\u0018\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010A\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b£\u0001\u0010\u008c\u0001R\u0018\u0010Y\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010|R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010|R\u0018\u0010]\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010|R\u0019\u0010U\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bU\u0010¤\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010|R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010|R\u0018\u0010\\\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010|R\u0018\u0010=\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010|R\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010|R\u001c\u0010L\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\f\n\u0003\u0010\u0083\u0001\u001a\u0005\bL\u0010\u0082\u0001R\u0018\u0010m\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010|R \u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001018\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b¥\u0001\u0010\u008f\u0001R\u001a\u0010O\u001a\u0004\u0018\u00010P8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b¦\u0001\u0010§\u0001R\u001d\u0010/\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b¨\u0001\u0010\u008c\u0001R\u001a\u00108\u001a\u0004\u0018\u0001098\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b¯\u0001\u0010\u008c\u0001R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b°\u0001\u0010rR\u0019\u0010S\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b±\u0001\u0010rR\u001a\u0010?\u001a\u0004\u0018\u00010@8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b²\u0001\u0010³\u0001R\u0019\u0010b\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010rR\u0019\u0010c\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bµ\u0001\u0010rR\u0019\u0010d\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b¶\u0001\u0010rR\u0019\u0010e\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b·\u0001\u0010rR\u0019\u0010f\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b¸\u0001\u0010rR\u0019\u0010a\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b¹\u0001\u0010rR\u0019\u0010g\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bº\u0001\u0010rR\u0019\u0010h\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b»\u0001\u0010rR\u001a\u0010k\u001a\u0004\u0018\u00010l8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010j\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b¾\u0001\u0010rR\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b¿\u0001\u0010\u008c\u0001R\u0019\u0010T\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÀ\u0001\u0010rR\u001a\u0010:\u001a\u0004\u0018\u0001098\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÁ\u0001\u0010ª\u0001R\u0019\u00107\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÂ\u0001\u0010rR\u001d\u0010^\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\bÃ\u0001\u0010\u008c\u0001R\u0019\u0010,\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÄ\u0001\u0010rR\u001a\u0010-\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u001d\u0010Q\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\bÇ\u0001\u0010\u008c\u0001R\u0019\u0010;\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÈ\u0001\u0010|R\u001a\u0010W\u001a\u0004\u0018\u00010X8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001d\u0010H\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u0083\u0001\u001a\u0006\bË\u0001\u0010\u0082\u0001R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÌ\u0001\u0010|R\u001a\u0010n\u001a\u0004\u0018\u00010o8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÍ\u0001\u0010Î\u0001R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\bÏ\u0001\u0010\u008c\u0001R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\bÐ\u0001\u0010\u008c\u0001R\u001a\u00105\u001a\u0004\u0018\u0001068\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\bÓ\u0001\u0010r¨\u0006®\u0002"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull;", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem;", "id", "Lcom/vk/dto/common/id/UserId;", "market", "Lcom/vk/sdk/api/groups/dto/GroupsMarketInfo;", "memberStatus", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;", "isAdult", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "isHiddenFromFeed", "isFavorite", "isSubscribed", MailingAddress.NEED_UPDATE_CITY, "Lcom/vk/sdk/api/base/dto/BaseObject;", "country", "Lcom/vk/sdk/api/base/dto/BaseCountry;", "verified", "description", "", "wikiPage", "membersCount", "", "membersCountText", "requestsCount", "videoLiveLevel", "videoLiveCount", "clipsCount", "counters", "Lcom/vk/sdk/api/groups/dto/GroupsCountersGroup;", "cover", "Lcom/vk/sdk/api/groups/dto/GroupsCover;", "canPost", "canSuggest", "canUploadStory", "canUploadDoc", "canUploadVideo", "canSeeAllPosts", "canCreateTopic", "activity", "fixedPost", "hasPhoto", "cropPhoto", "Lcom/vk/sdk/api/base/dto/BaseCropPhoto;", "status", "statusAudio", "Lcom/vk/sdk/api/audio/dto/AudioAudio;", "mainAlbumId", "links", "", "Lcom/vk/sdk/api/groups/dto/GroupsLinksItem;", "contacts", "Lcom/vk/sdk/api/groups/dto/GroupsContactsItem;", "wall", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull$Wall;", "site", "mainSection", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFullSection;", "secondarySection", "trending", "canMessage", "isMessagesBlocked", "canSendNotify", "onlineStatus", "Lcom/vk/sdk/api/groups/dto/GroupsOnlineStatus;", "invitedBy", "ageLimits", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFullAgeLimits;", "banInfo", "Lcom/vk/sdk/api/groups/dto/GroupsGroupBanInfo;", "hasMarketApp", "", "usingVkpayMarketApp", "hasGroupChannel", "addresses", "Lcom/vk/sdk/api/groups/dto/GroupsAddressesInfo;", "isSubscribedPodcasts", "canSubscribePodcasts", "canSubscribePosts", "liveCovers", "Lcom/vk/sdk/api/groups/dto/GroupsLiveCovers;", "storiesArchiveCount", "hasUnseenStories", "name", "screenName", "isClosed", "Lcom/vk/sdk/api/groups/dto/GroupsGroupIsClosed;", "type", "Lcom/vk/sdk/api/groups/dto/GroupsGroupType;", "isAdmin", "adminLevel", "Lcom/vk/sdk/api/groups/dto/GroupsGroupAdminLevel;", "isMember", "isAdvertiser", "startDate", "finishDate", "deactivated", "photo50", "photo100", "photo200", "photo200Orig", "photo400", "photo400Orig", "photoMax", "photoMaxOrig", "estDate", "publicDateLabel", "photoMaxSize", "Lcom/vk/sdk/api/groups/dto/GroupsPhotoSize;", "isVideoLiveNotificationsBlocked", "videoLive", "Lcom/vk/sdk/api/video/dto/VideoLiveInfo;", "(Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/groups/dto/GroupsMarketInfo;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseObject;Lcom/vk/sdk/api/base/dto/BaseCountry;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/groups/dto/GroupsCountersGroup;Lcom/vk/sdk/api/groups/dto/GroupsCover;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseCropPhoto;Ljava/lang/String;Lcom/vk/sdk/api/audio/dto/AudioAudio;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull$Wall;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullSection;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullSection;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/groups/dto/GroupsOnlineStatus;Ljava/lang/Integer;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullAgeLimits;Lcom/vk/sdk/api/groups/dto/GroupsGroupBanInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/groups/dto/GroupsAddressesInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/groups/dto/GroupsLiveCovers;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsGroupIsClosed;Lcom/vk/sdk/api/groups/dto/GroupsGroupType;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/groups/dto/GroupsGroupAdminLevel;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsPhotoSize;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/video/dto/VideoLiveInfo;)V", "getActivity", "()Ljava/lang/String;", "getAddresses", "()Lcom/vk/sdk/api/groups/dto/GroupsAddressesInfo;", "getAdminLevel", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupAdminLevel;", "getAgeLimits", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupFullAgeLimits;", "getBanInfo", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupBanInfo;", "getCanCreateTopic", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCanMessage", "getCanPost", "getCanSeeAllPosts", "getCanSendNotify", "getCanSubscribePodcasts", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanSubscribePosts", "getCanSuggest", "getCanUploadDoc", "getCanUploadStory", "getCanUploadVideo", "getCity", "()Lcom/vk/sdk/api/base/dto/BaseObject;", "getClipsCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContacts", "()Ljava/util/List;", "getCounters", "()Lcom/vk/sdk/api/groups/dto/GroupsCountersGroup;", "getCountry", "()Lcom/vk/sdk/api/base/dto/BaseCountry;", "getCover", "()Lcom/vk/sdk/api/groups/dto/GroupsCover;", "getCropPhoto", "()Lcom/vk/sdk/api/base/dto/BaseCropPhoto;", "getDeactivated", "getDescription", "getEstDate", "getFinishDate", "getFixedPost", "getHasGroupChannel", "getHasMarketApp", "getHasPhoto", "getHasUnseenStories", "getId", "()Lcom/vk/dto/common/id/UserId;", "getInvitedBy", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupIsClosed;", "getLinks", "getLiveCovers", "()Lcom/vk/sdk/api/groups/dto/GroupsLiveCovers;", "getMainAlbumId", "getMainSection", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupFullSection;", "getMarket", "()Lcom/vk/sdk/api/groups/dto/GroupsMarketInfo;", "getMemberStatus", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;", "getMembersCount", "getMembersCountText", "getName", "getOnlineStatus", "()Lcom/vk/sdk/api/groups/dto/GroupsOnlineStatus;", "getPhoto100", "getPhoto200", "getPhoto200Orig", "getPhoto400", "getPhoto400Orig", "getPhoto50", "getPhotoMax", "getPhotoMaxOrig", "getPhotoMaxSize", "()Lcom/vk/sdk/api/groups/dto/GroupsPhotoSize;", "getPublicDateLabel", "getRequestsCount", "getScreenName", "getSecondarySection", "getSite", "getStartDate", "getStatus", "getStatusAudio", "()Lcom/vk/sdk/api/audio/dto/AudioAudio;", "getStoriesArchiveCount", "getTrending", "getType", "()Lcom/vk/sdk/api/groups/dto/GroupsGroupType;", "getUsingVkpayMarketApp", "getVerified", "getVideoLive", "()Lcom/vk/sdk/api/video/dto/VideoLiveInfo;", "getVideoLiveCount", "getVideoLiveLevel", "getWall", "()Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull$Wall;", "getWikiPage", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component6", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component7", "component70", "component71", "component72", "component73", "component74", "component75", "component76", "component77", "component78", "component79", "component8", "component80", "component81", "component82", "component9", "copy", "(Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/groups/dto/GroupsMarketInfo;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullMemberStatus;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseObject;Lcom/vk/sdk/api/base/dto/BaseCountry;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/groups/dto/GroupsCountersGroup;Lcom/vk/sdk/api/groups/dto/GroupsCover;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseCropPhoto;Ljava/lang/String;Lcom/vk/sdk/api/audio/dto/AudioAudio;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull$Wall;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullSection;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullSection;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/groups/dto/GroupsOnlineStatus;Ljava/lang/Integer;Lcom/vk/sdk/api/groups/dto/GroupsGroupFullAgeLimits;Lcom/vk/sdk/api/groups/dto/GroupsGroupBanInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/groups/dto/GroupsAddressesInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/groups/dto/GroupsLiveCovers;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsGroupIsClosed;Lcom/vk/sdk/api/groups/dto/GroupsGroupType;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/groups/dto/GroupsGroupAdminLevel;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsPhotoSize;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/video/dto/VideoLiveInfo;)Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull;", "equals", "other", "", "hashCode", "toString", "Wall", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class GroupsGroupFull extends UsersSubscriptionsItem {

        @SerializedName("activity")
        @Nullable
        private final String activity;

        @SerializedName("addresses")
        @Nullable
        private final GroupsAddressesInfo addresses;

        @SerializedName("admin_level")
        @Nullable
        private final GroupsGroupAdminLevel adminLevel;

        @SerializedName("age_limits")
        @Nullable
        private final GroupsGroupFullAgeLimits ageLimits;

        @SerializedName("ban_info")
        @Nullable
        private final GroupsGroupBanInfo banInfo;

        @SerializedName("can_create_topic")
        @Nullable
        private final BaseBoolInt canCreateTopic;

        @SerializedName("can_message")
        @Nullable
        private final BaseBoolInt canMessage;

        @SerializedName("can_post")
        @Nullable
        private final BaseBoolInt canPost;

        @SerializedName("can_see_all_posts")
        @Nullable
        private final BaseBoolInt canSeeAllPosts;

        @SerializedName("can_send_notify")
        @Nullable
        private final BaseBoolInt canSendNotify;

        @SerializedName("can_subscribe_podcasts")
        @Nullable
        private final Boolean canSubscribePodcasts;

        @SerializedName("can_subscribe_posts")
        @Nullable
        private final Boolean canSubscribePosts;

        @SerializedName("can_suggest")
        @Nullable
        private final BaseBoolInt canSuggest;

        @SerializedName("can_upload_doc")
        @Nullable
        private final BaseBoolInt canUploadDoc;

        @SerializedName("can_upload_story")
        @Nullable
        private final BaseBoolInt canUploadStory;

        @SerializedName("can_upload_video")
        @Nullable
        private final BaseBoolInt canUploadVideo;

        @SerializedName(MailingAddress.NEED_UPDATE_CITY)
        @Nullable
        private final BaseObject city;

        @SerializedName("clips_count")
        @Nullable
        private final Integer clipsCount;

        @SerializedName("contacts")
        @Nullable
        private final List<GroupsContactsItem> contacts;

        @SerializedName("counters")
        @Nullable
        private final GroupsCountersGroup counters;

        @SerializedName("country")
        @Nullable
        private final BaseCountry country;

        @SerializedName("cover")
        @Nullable
        private final GroupsCover cover;

        @SerializedName("crop_photo")
        @Nullable
        private final BaseCropPhoto cropPhoto;

        @SerializedName("deactivated")
        @Nullable
        private final String deactivated;

        @SerializedName("description")
        @Nullable
        private final String description;

        @SerializedName("est_date")
        @Nullable
        private final String estDate;

        @SerializedName("finish_date")
        @Nullable
        private final Integer finishDate;

        @SerializedName("fixed_post")
        @Nullable
        private final Integer fixedPost;

        @SerializedName("has_group_channel")
        @Nullable
        private final Boolean hasGroupChannel;

        @SerializedName("has_market_app")
        @Nullable
        private final Boolean hasMarketApp;

        @SerializedName("has_photo")
        @Nullable
        private final BaseBoolInt hasPhoto;

        @SerializedName("has_unseen_stories")
        @Nullable
        private final Boolean hasUnseenStories;

        @SerializedName("id")
        @NotNull
        private final UserId id;

        @SerializedName("invited_by")
        @Nullable
        private final Integer invitedBy;

        @SerializedName("is_admin")
        @Nullable
        private final BaseBoolInt isAdmin;

        @SerializedName("is_adult")
        @Nullable
        private final BaseBoolInt isAdult;

        @SerializedName("is_advertiser")
        @Nullable
        private final BaseBoolInt isAdvertiser;

        @SerializedName("is_closed")
        @Nullable
        private final GroupsGroupIsClosed isClosed;

        @SerializedName("is_favorite")
        @Nullable
        private final BaseBoolInt isFavorite;

        @SerializedName("is_hidden_from_feed")
        @Nullable
        private final BaseBoolInt isHiddenFromFeed;

        @SerializedName("is_member")
        @Nullable
        private final BaseBoolInt isMember;

        @SerializedName("is_messages_blocked")
        @Nullable
        private final BaseBoolInt isMessagesBlocked;

        @SerializedName("is_subscribed")
        @Nullable
        private final BaseBoolInt isSubscribed;

        @SerializedName("is_subscribed_podcasts")
        @Nullable
        private final Boolean isSubscribedPodcasts;

        @SerializedName("is_video_live_notifications_blocked")
        @Nullable
        private final BaseBoolInt isVideoLiveNotificationsBlocked;

        @SerializedName("links")
        @Nullable
        private final List<GroupsLinksItem> links;

        @SerializedName("live_covers")
        @Nullable
        private final GroupsLiveCovers liveCovers;

        @SerializedName("main_album_id")
        @Nullable
        private final Integer mainAlbumId;

        @SerializedName("main_section")
        @Nullable
        private final GroupsGroupFullSection mainSection;

        @SerializedName("market")
        @Nullable
        private final GroupsMarketInfo market;

        @SerializedName("member_status")
        @Nullable
        private final GroupsGroupFullMemberStatus memberStatus;

        @SerializedName("members_count")
        @Nullable
        private final Integer membersCount;

        @SerializedName("members_count_text")
        @Nullable
        private final String membersCountText;

        @SerializedName("name")
        @Nullable
        private final String name;

        @SerializedName("online_status")
        @Nullable
        private final GroupsOnlineStatus onlineStatus;

        @SerializedName("photo_100")
        @Nullable
        private final String photo100;

        @SerializedName("photo_200")
        @Nullable
        private final String photo200;

        @SerializedName("photo_200_orig")
        @Nullable
        private final String photo200Orig;

        @SerializedName("photo_400")
        @Nullable
        private final String photo400;

        @SerializedName("photo_400_orig")
        @Nullable
        private final String photo400Orig;

        @SerializedName("photo_50")
        @Nullable
        private final String photo50;

        @SerializedName("photo_max")
        @Nullable
        private final String photoMax;

        @SerializedName("photo_max_orig")
        @Nullable
        private final String photoMaxOrig;

        @SerializedName("photo_max_size")
        @Nullable
        private final GroupsPhotoSize photoMaxSize;

        @SerializedName("public_date_label")
        @Nullable
        private final String publicDateLabel;

        @SerializedName("requests_count")
        @Nullable
        private final Integer requestsCount;

        @SerializedName("screen_name")
        @Nullable
        private final String screenName;

        @SerializedName("secondary_section")
        @Nullable
        private final GroupsGroupFullSection secondarySection;

        @SerializedName("site")
        @Nullable
        private final String site;

        @SerializedName("start_date")
        @Nullable
        private final Integer startDate;

        @SerializedName("status")
        @Nullable
        private final String status;

        @SerializedName("status_audio")
        @Nullable
        private final AudioAudio statusAudio;

        @SerializedName("stories_archive_count")
        @Nullable
        private final Integer storiesArchiveCount;

        @SerializedName("trending")
        @Nullable
        private final BaseBoolInt trending;

        @SerializedName("type")
        @Nullable
        private final GroupsGroupType type;

        @SerializedName("using_vkpay_market_app")
        @Nullable
        private final Boolean usingVkpayMarketApp;

        @SerializedName("verified")
        @Nullable
        private final BaseBoolInt verified;

        @SerializedName("video_live")
        @Nullable
        private final VideoLiveInfo videoLive;

        @SerializedName("video_live_count")
        @Nullable
        private final Integer videoLiveCount;

        @SerializedName("video_live_level")
        @Nullable
        private final Integer videoLiveLevel;

        @SerializedName("wall")
        @Nullable
        private final Wall wall;

        @SerializedName("wiki_page")
        @Nullable
        private final String wikiPage;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$GroupsGroupFull$Wall;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "DISABLED", "OPEN", "LIMITED", "RESTRICTED", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Wall {
            DISABLED(0),
            OPEN(1),
            LIMITED(2),
            RESTRICTED(3);

            private final int value;

            Wall(int i11) {
                this.value = i11;
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ GroupsGroupFull(UserId userId, GroupsMarketInfo groupsMarketInfo, GroupsGroupFullMemberStatus groupsGroupFullMemberStatus, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, BaseBoolInt baseBoolInt4, BaseObject baseObject, BaseCountry baseCountry, BaseBoolInt baseBoolInt5, String str, String str2, Integer num, String str3, Integer num2, Integer num3, Integer num4, Integer num5, GroupsCountersGroup groupsCountersGroup, GroupsCover groupsCover, BaseBoolInt baseBoolInt6, BaseBoolInt baseBoolInt7, BaseBoolInt baseBoolInt8, BaseBoolInt baseBoolInt9, BaseBoolInt baseBoolInt10, BaseBoolInt baseBoolInt11, BaseBoolInt baseBoolInt12, String str4, Integer num6, BaseBoolInt baseBoolInt13, BaseCropPhoto baseCropPhoto, String str5, AudioAudio audioAudio, Integer num7, List list, List list2, Wall wall, String str6, GroupsGroupFullSection groupsGroupFullSection, GroupsGroupFullSection groupsGroupFullSection2, BaseBoolInt baseBoolInt14, BaseBoolInt baseBoolInt15, BaseBoolInt baseBoolInt16, BaseBoolInt baseBoolInt17, GroupsOnlineStatus groupsOnlineStatus, Integer num8, GroupsGroupFullAgeLimits groupsGroupFullAgeLimits, GroupsGroupBanInfo groupsGroupBanInfo, Boolean bool, Boolean bool2, Boolean bool3, GroupsAddressesInfo groupsAddressesInfo, Boolean bool4, Boolean bool5, Boolean bool6, GroupsLiveCovers groupsLiveCovers, Integer num9, Boolean bool7, String str7, String str8, GroupsGroupIsClosed groupsGroupIsClosed, GroupsGroupType groupsGroupType, BaseBoolInt baseBoolInt18, GroupsGroupAdminLevel groupsGroupAdminLevel, BaseBoolInt baseBoolInt19, BaseBoolInt baseBoolInt20, Integer num10, Integer num11, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, GroupsPhotoSize groupsPhotoSize, BaseBoolInt baseBoolInt21, VideoLiveInfo videoLiveInfo, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            GroupsMarketInfo groupsMarketInfo2 = (i11 & 2) != 0 ? null : groupsMarketInfo;
            GroupsGroupFullMemberStatus groupsGroupFullMemberStatus2 = (i11 & 4) != 0 ? null : groupsGroupFullMemberStatus;
            BaseBoolInt baseBoolInt22 = (i11 & 8) != 0 ? null : baseBoolInt;
            BaseBoolInt baseBoolInt23 = (i11 & 16) != 0 ? null : baseBoolInt2;
            BaseBoolInt baseBoolInt24 = (i11 & 32) != 0 ? null : baseBoolInt3;
            BaseBoolInt baseBoolInt25 = (i11 & 64) != 0 ? null : baseBoolInt4;
            BaseObject baseObject2 = (i11 & 128) != 0 ? null : baseObject;
            BaseCountry baseCountry2 = (i11 & 256) != 0 ? null : baseCountry;
            BaseBoolInt baseBoolInt26 = (i11 & 512) != 0 ? null : baseBoolInt5;
            String str20 = (i11 & 1024) != 0 ? null : str;
            String str21 = (i11 & 2048) != 0 ? null : str2;
            Integer num12 = (i11 & 4096) != 0 ? null : num;
            String str22 = (i11 & 8192) != 0 ? null : str3;
            GroupsMarketInfo groupsMarketInfo3 = groupsMarketInfo2;
            Integer num13 = (i11 & 16384) != 0 ? null : num2;
            Integer num14 = (i11 & 32768) != 0 ? null : num3;
            Integer num15 = (i11 & 65536) != 0 ? null : num4;
            Integer num16 = (i11 & 131072) != 0 ? null : num5;
            GroupsCountersGroup groupsCountersGroup2 = (i11 & 262144) != 0 ? null : groupsCountersGroup;
            GroupsCover groupsCover2 = (i11 & 524288) != 0 ? null : groupsCover;
            BaseBoolInt baseBoolInt27 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : baseBoolInt6;
            BaseBoolInt baseBoolInt28 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : baseBoolInt7;
            BaseBoolInt baseBoolInt29 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : baseBoolInt8;
            BaseBoolInt baseBoolInt30 = (i11 & 8388608) != 0 ? null : baseBoolInt9;
            BaseBoolInt baseBoolInt31 = (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? null : baseBoolInt10;
            BaseBoolInt baseBoolInt32 = (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : baseBoolInt11;
            BaseBoolInt baseBoolInt33 = (i11 & 67108864) != 0 ? null : baseBoolInt12;
            String str23 = (i11 & 134217728) != 0 ? null : str4;
            Integer num17 = (i11 & 268435456) != 0 ? null : num6;
            BaseBoolInt baseBoolInt34 = (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : baseBoolInt13;
            BaseCropPhoto baseCropPhoto2 = (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : baseCropPhoto;
            String str24 = (i11 & Integer.MIN_VALUE) != 0 ? null : str5;
            this(userId, groupsMarketInfo3, groupsGroupFullMemberStatus2, baseBoolInt22, baseBoolInt23, baseBoolInt24, baseBoolInt25, baseObject2, baseCountry2, baseBoolInt26, str20, str21, num12, str22, num13, num14, num15, num16, groupsCountersGroup2, groupsCover2, baseBoolInt27, baseBoolInt28, baseBoolInt29, baseBoolInt30, baseBoolInt31, baseBoolInt32, baseBoolInt33, str23, num17, baseBoolInt34, baseCropPhoto2, str24, (i12 & 1) != 0 ? null : audioAudio, (i12 & 2) != 0 ? null : num7, (i12 & 4) != 0 ? null : list, (i12 & 8) != 0 ? null : list2, (i12 & 16) != 0 ? null : wall, (i12 & 32) != 0 ? null : str6, (i12 & 64) != 0 ? null : groupsGroupFullSection, (i12 & 128) != 0 ? null : groupsGroupFullSection2, (i12 & 256) != 0 ? null : baseBoolInt14, (i12 & 512) != 0 ? null : baseBoolInt15, (i12 & 1024) != 0 ? null : baseBoolInt16, (i12 & 2048) != 0 ? null : baseBoolInt17, (i12 & 4096) != 0 ? null : groupsOnlineStatus, (i12 & 8192) != 0 ? null : num8, (i12 & 16384) != 0 ? null : groupsGroupFullAgeLimits, (i12 & 32768) != 0 ? null : groupsGroupBanInfo, (i12 & 65536) != 0 ? null : bool, (i12 & 131072) != 0 ? null : bool2, (i12 & 262144) != 0 ? null : bool3, (i12 & 524288) != 0 ? null : groupsAddressesInfo, (i12 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : bool4, (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : bool5, (i12 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : bool6, (i12 & 8388608) != 0 ? null : groupsLiveCovers, (i12 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? null : num9, (i12 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : bool7, (i12 & 67108864) != 0 ? null : str7, (i12 & 134217728) != 0 ? null : str8, (i12 & 268435456) != 0 ? null : groupsGroupIsClosed, (i12 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : groupsGroupType, (i12 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : baseBoolInt18, (i12 & Integer.MIN_VALUE) != 0 ? null : groupsGroupAdminLevel, (i13 & 1) != 0 ? null : baseBoolInt19, (i13 & 2) != 0 ? null : baseBoolInt20, (i13 & 4) != 0 ? null : num10, (i13 & 8) != 0 ? null : num11, (i13 & 16) != 0 ? null : str9, (i13 & 32) != 0 ? null : str10, (i13 & 64) != 0 ? null : str11, (i13 & 128) != 0 ? null : str12, (i13 & 256) != 0 ? null : str13, (i13 & 512) != 0 ? null : str14, (i13 & 1024) != 0 ? null : str15, (i13 & 2048) != 0 ? null : str16, (i13 & 4096) != 0 ? null : str17, (i13 & 8192) != 0 ? null : str18, (i13 & 16384) != 0 ? null : str19, (i13 & 32768) != 0 ? null : groupsPhotoSize, (i13 & 65536) != 0 ? null : baseBoolInt21, (i13 & 131072) != 0 ? null : videoLiveInfo);
        }

        public static /* synthetic */ GroupsGroupFull copy$default(GroupsGroupFull groupsGroupFull, UserId userId, GroupsMarketInfo groupsMarketInfo, GroupsGroupFullMemberStatus groupsGroupFullMemberStatus, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, BaseBoolInt baseBoolInt4, BaseObject baseObject, BaseCountry baseCountry, BaseBoolInt baseBoolInt5, String str, String str2, Integer num, String str3, Integer num2, Integer num3, Integer num4, Integer num5, GroupsCountersGroup groupsCountersGroup, GroupsCover groupsCover, BaseBoolInt baseBoolInt6, BaseBoolInt baseBoolInt7, BaseBoolInt baseBoolInt8, BaseBoolInt baseBoolInt9, BaseBoolInt baseBoolInt10, BaseBoolInt baseBoolInt11, BaseBoolInt baseBoolInt12, String str4, Integer num6, BaseBoolInt baseBoolInt13, BaseCropPhoto baseCropPhoto, String str5, AudioAudio audioAudio, Integer num7, List list, List list2, Wall wall, String str6, GroupsGroupFullSection groupsGroupFullSection, GroupsGroupFullSection groupsGroupFullSection2, BaseBoolInt baseBoolInt14, BaseBoolInt baseBoolInt15, BaseBoolInt baseBoolInt16, BaseBoolInt baseBoolInt17, GroupsOnlineStatus groupsOnlineStatus, Integer num8, GroupsGroupFullAgeLimits groupsGroupFullAgeLimits, GroupsGroupBanInfo groupsGroupBanInfo, Boolean bool, Boolean bool2, Boolean bool3, GroupsAddressesInfo groupsAddressesInfo, Boolean bool4, Boolean bool5, Boolean bool6, GroupsLiveCovers groupsLiveCovers, Integer num9, Boolean bool7, String str7, String str8, GroupsGroupIsClosed groupsGroupIsClosed, GroupsGroupType groupsGroupType, BaseBoolInt baseBoolInt18, GroupsGroupAdminLevel groupsGroupAdminLevel, BaseBoolInt baseBoolInt19, BaseBoolInt baseBoolInt20, Integer num10, Integer num11, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, GroupsPhotoSize groupsPhotoSize, BaseBoolInt baseBoolInt21, VideoLiveInfo videoLiveInfo, int i11, int i12, int i13, Object obj) {
            UserId userId2 = (i11 & 1) != 0 ? groupsGroupFull.id : userId;
            return groupsGroupFull.copy(userId2, (i11 & 2) != 0 ? groupsGroupFull.market : groupsMarketInfo, (i11 & 4) != 0 ? groupsGroupFull.memberStatus : groupsGroupFullMemberStatus, (i11 & 8) != 0 ? groupsGroupFull.isAdult : baseBoolInt, (i11 & 16) != 0 ? groupsGroupFull.isHiddenFromFeed : baseBoolInt2, (i11 & 32) != 0 ? groupsGroupFull.isFavorite : baseBoolInt3, (i11 & 64) != 0 ? groupsGroupFull.isSubscribed : baseBoolInt4, (i11 & 128) != 0 ? groupsGroupFull.city : baseObject, (i11 & 256) != 0 ? groupsGroupFull.country : baseCountry, (i11 & 512) != 0 ? groupsGroupFull.verified : baseBoolInt5, (i11 & 1024) != 0 ? groupsGroupFull.description : str, (i11 & 2048) != 0 ? groupsGroupFull.wikiPage : str2, (i11 & 4096) != 0 ? groupsGroupFull.membersCount : num, (i11 & 8192) != 0 ? groupsGroupFull.membersCountText : str3, (i11 & 16384) != 0 ? groupsGroupFull.requestsCount : num2, (i11 & 32768) != 0 ? groupsGroupFull.videoLiveLevel : num3, (i11 & 65536) != 0 ? groupsGroupFull.videoLiveCount : num4, (i11 & 131072) != 0 ? groupsGroupFull.clipsCount : num5, (i11 & 262144) != 0 ? groupsGroupFull.counters : groupsCountersGroup, (i11 & 524288) != 0 ? groupsGroupFull.cover : groupsCover, (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? groupsGroupFull.canPost : baseBoolInt6, (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? groupsGroupFull.canSuggest : baseBoolInt7, (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? groupsGroupFull.canUploadStory : baseBoolInt8, (i11 & 8388608) != 0 ? groupsGroupFull.canUploadDoc : baseBoolInt9, (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? groupsGroupFull.canUploadVideo : baseBoolInt10, (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? groupsGroupFull.canSeeAllPosts : baseBoolInt11, (i11 & 67108864) != 0 ? groupsGroupFull.canCreateTopic : baseBoolInt12, (i11 & 134217728) != 0 ? groupsGroupFull.activity : str4, (i11 & 268435456) != 0 ? groupsGroupFull.fixedPost : num6, (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? groupsGroupFull.hasPhoto : baseBoolInt13, (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? groupsGroupFull.cropPhoto : baseCropPhoto, (i11 & Integer.MIN_VALUE) != 0 ? groupsGroupFull.status : str5, (i12 & 1) != 0 ? groupsGroupFull.statusAudio : audioAudio, (i12 & 2) != 0 ? groupsGroupFull.mainAlbumId : num7, (i12 & 4) != 0 ? groupsGroupFull.links : list, (i12 & 8) != 0 ? groupsGroupFull.contacts : list2, (i12 & 16) != 0 ? groupsGroupFull.wall : wall, (i12 & 32) != 0 ? groupsGroupFull.site : str6, (i12 & 64) != 0 ? groupsGroupFull.mainSection : groupsGroupFullSection, (i12 & 128) != 0 ? groupsGroupFull.secondarySection : groupsGroupFullSection2, (i12 & 256) != 0 ? groupsGroupFull.trending : baseBoolInt14, (i12 & 512) != 0 ? groupsGroupFull.canMessage : baseBoolInt15, (i12 & 1024) != 0 ? groupsGroupFull.isMessagesBlocked : baseBoolInt16, (i12 & 2048) != 0 ? groupsGroupFull.canSendNotify : baseBoolInt17, (i12 & 4096) != 0 ? groupsGroupFull.onlineStatus : groupsOnlineStatus, (i12 & 8192) != 0 ? groupsGroupFull.invitedBy : num8, (i12 & 16384) != 0 ? groupsGroupFull.ageLimits : groupsGroupFullAgeLimits, (i12 & 32768) != 0 ? groupsGroupFull.banInfo : groupsGroupBanInfo, (i12 & 65536) != 0 ? groupsGroupFull.hasMarketApp : bool, (i12 & 131072) != 0 ? groupsGroupFull.usingVkpayMarketApp : bool2, (i12 & 262144) != 0 ? groupsGroupFull.hasGroupChannel : bool3, (i12 & 524288) != 0 ? groupsGroupFull.addresses : groupsAddressesInfo, (i12 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? groupsGroupFull.isSubscribedPodcasts : bool4, (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? groupsGroupFull.canSubscribePodcasts : bool5, (i12 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? groupsGroupFull.canSubscribePosts : bool6, (i12 & 8388608) != 0 ? groupsGroupFull.liveCovers : groupsLiveCovers, (i12 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? groupsGroupFull.storiesArchiveCount : num9, (i12 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? groupsGroupFull.hasUnseenStories : bool7, (i12 & 67108864) != 0 ? groupsGroupFull.name : str7, (i12 & 134217728) != 0 ? groupsGroupFull.screenName : str8, (i12 & 268435456) != 0 ? groupsGroupFull.isClosed : groupsGroupIsClosed, (i12 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? groupsGroupFull.type : groupsGroupType, (i12 & UCCore.VERIFY_POLICY_QUICK) != 0 ? groupsGroupFull.isAdmin : baseBoolInt18, (i12 & Integer.MIN_VALUE) != 0 ? groupsGroupFull.adminLevel : groupsGroupAdminLevel, (i13 & 1) != 0 ? groupsGroupFull.isMember : baseBoolInt19, (i13 & 2) != 0 ? groupsGroupFull.isAdvertiser : baseBoolInt20, (i13 & 4) != 0 ? groupsGroupFull.startDate : num10, (i13 & 8) != 0 ? groupsGroupFull.finishDate : num11, (i13 & 16) != 0 ? groupsGroupFull.deactivated : str9, (i13 & 32) != 0 ? groupsGroupFull.photo50 : str10, (i13 & 64) != 0 ? groupsGroupFull.photo100 : str11, (i13 & 128) != 0 ? groupsGroupFull.photo200 : str12, (i13 & 256) != 0 ? groupsGroupFull.photo200Orig : str13, (i13 & 512) != 0 ? groupsGroupFull.photo400 : str14, (i13 & 1024) != 0 ? groupsGroupFull.photo400Orig : str15, (i13 & 2048) != 0 ? groupsGroupFull.photoMax : str16, (i13 & 4096) != 0 ? groupsGroupFull.photoMaxOrig : str17, (i13 & 8192) != 0 ? groupsGroupFull.estDate : str18, (i13 & 16384) != 0 ? groupsGroupFull.publicDateLabel : str19, (i13 & 32768) != 0 ? groupsGroupFull.photoMaxSize : groupsPhotoSize, (i13 & 65536) != 0 ? groupsGroupFull.isVideoLiveNotificationsBlocked : baseBoolInt21, (i13 & 131072) != 0 ? groupsGroupFull.videoLive : videoLiveInfo);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final UserId getId() {
            return this.id;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final BaseBoolInt getVerified() {
            return this.verified;
        }

        @Nullable
        /* renamed from: component11, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* renamed from: component12, reason: from getter */
        public final String getWikiPage() {
            return this.wikiPage;
        }

        @Nullable
        /* renamed from: component13, reason: from getter */
        public final Integer getMembersCount() {
            return this.membersCount;
        }

        @Nullable
        /* renamed from: component14, reason: from getter */
        public final String getMembersCountText() {
            return this.membersCountText;
        }

        @Nullable
        /* renamed from: component15, reason: from getter */
        public final Integer getRequestsCount() {
            return this.requestsCount;
        }

        @Nullable
        /* renamed from: component16, reason: from getter */
        public final Integer getVideoLiveLevel() {
            return this.videoLiveLevel;
        }

        @Nullable
        /* renamed from: component17, reason: from getter */
        public final Integer getVideoLiveCount() {
            return this.videoLiveCount;
        }

        @Nullable
        /* renamed from: component18, reason: from getter */
        public final Integer getClipsCount() {
            return this.clipsCount;
        }

        @Nullable
        /* renamed from: component19, reason: from getter */
        public final GroupsCountersGroup getCounters() {
            return this.counters;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final GroupsMarketInfo getMarket() {
            return this.market;
        }

        @Nullable
        /* renamed from: component20, reason: from getter */
        public final GroupsCover getCover() {
            return this.cover;
        }

        @Nullable
        /* renamed from: component21, reason: from getter */
        public final BaseBoolInt getCanPost() {
            return this.canPost;
        }

        @Nullable
        /* renamed from: component22, reason: from getter */
        public final BaseBoolInt getCanSuggest() {
            return this.canSuggest;
        }

        @Nullable
        /* renamed from: component23, reason: from getter */
        public final BaseBoolInt getCanUploadStory() {
            return this.canUploadStory;
        }

        @Nullable
        /* renamed from: component24, reason: from getter */
        public final BaseBoolInt getCanUploadDoc() {
            return this.canUploadDoc;
        }

        @Nullable
        /* renamed from: component25, reason: from getter */
        public final BaseBoolInt getCanUploadVideo() {
            return this.canUploadVideo;
        }

        @Nullable
        /* renamed from: component26, reason: from getter */
        public final BaseBoolInt getCanSeeAllPosts() {
            return this.canSeeAllPosts;
        }

        @Nullable
        /* renamed from: component27, reason: from getter */
        public final BaseBoolInt getCanCreateTopic() {
            return this.canCreateTopic;
        }

        @Nullable
        /* renamed from: component28, reason: from getter */
        public final String getActivity() {
            return this.activity;
        }

        @Nullable
        /* renamed from: component29, reason: from getter */
        public final Integer getFixedPost() {
            return this.fixedPost;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final GroupsGroupFullMemberStatus getMemberStatus() {
            return this.memberStatus;
        }

        @Nullable
        /* renamed from: component30, reason: from getter */
        public final BaseBoolInt getHasPhoto() {
            return this.hasPhoto;
        }

        @Nullable
        /* renamed from: component31, reason: from getter */
        public final BaseCropPhoto getCropPhoto() {
            return this.cropPhoto;
        }

        @Nullable
        /* renamed from: component32, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        /* renamed from: component33, reason: from getter */
        public final AudioAudio getStatusAudio() {
            return this.statusAudio;
        }

        @Nullable
        /* renamed from: component34, reason: from getter */
        public final Integer getMainAlbumId() {
            return this.mainAlbumId;
        }

        @Nullable
        public final List<GroupsLinksItem> component35() {
            return this.links;
        }

        @Nullable
        public final List<GroupsContactsItem> component36() {
            return this.contacts;
        }

        @Nullable
        /* renamed from: component37, reason: from getter */
        public final Wall getWall() {
            return this.wall;
        }

        @Nullable
        /* renamed from: component38, reason: from getter */
        public final String getSite() {
            return this.site;
        }

        @Nullable
        /* renamed from: component39, reason: from getter */
        public final GroupsGroupFullSection getMainSection() {
            return this.mainSection;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final BaseBoolInt getIsAdult() {
            return this.isAdult;
        }

        @Nullable
        /* renamed from: component40, reason: from getter */
        public final GroupsGroupFullSection getSecondarySection() {
            return this.secondarySection;
        }

        @Nullable
        /* renamed from: component41, reason: from getter */
        public final BaseBoolInt getTrending() {
            return this.trending;
        }

        @Nullable
        /* renamed from: component42, reason: from getter */
        public final BaseBoolInt getCanMessage() {
            return this.canMessage;
        }

        @Nullable
        /* renamed from: component43, reason: from getter */
        public final BaseBoolInt getIsMessagesBlocked() {
            return this.isMessagesBlocked;
        }

        @Nullable
        /* renamed from: component44, reason: from getter */
        public final BaseBoolInt getCanSendNotify() {
            return this.canSendNotify;
        }

        @Nullable
        /* renamed from: component45, reason: from getter */
        public final GroupsOnlineStatus getOnlineStatus() {
            return this.onlineStatus;
        }

        @Nullable
        /* renamed from: component46, reason: from getter */
        public final Integer getInvitedBy() {
            return this.invitedBy;
        }

        @Nullable
        /* renamed from: component47, reason: from getter */
        public final GroupsGroupFullAgeLimits getAgeLimits() {
            return this.ageLimits;
        }

        @Nullable
        /* renamed from: component48, reason: from getter */
        public final GroupsGroupBanInfo getBanInfo() {
            return this.banInfo;
        }

        @Nullable
        /* renamed from: component49, reason: from getter */
        public final Boolean getHasMarketApp() {
            return this.hasMarketApp;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final BaseBoolInt getIsHiddenFromFeed() {
            return this.isHiddenFromFeed;
        }

        @Nullable
        /* renamed from: component50, reason: from getter */
        public final Boolean getUsingVkpayMarketApp() {
            return this.usingVkpayMarketApp;
        }

        @Nullable
        /* renamed from: component51, reason: from getter */
        public final Boolean getHasGroupChannel() {
            return this.hasGroupChannel;
        }

        @Nullable
        /* renamed from: component52, reason: from getter */
        public final GroupsAddressesInfo getAddresses() {
            return this.addresses;
        }

        @Nullable
        /* renamed from: component53, reason: from getter */
        public final Boolean getIsSubscribedPodcasts() {
            return this.isSubscribedPodcasts;
        }

        @Nullable
        /* renamed from: component54, reason: from getter */
        public final Boolean getCanSubscribePodcasts() {
            return this.canSubscribePodcasts;
        }

        @Nullable
        /* renamed from: component55, reason: from getter */
        public final Boolean getCanSubscribePosts() {
            return this.canSubscribePosts;
        }

        @Nullable
        /* renamed from: component56, reason: from getter */
        public final GroupsLiveCovers getLiveCovers() {
            return this.liveCovers;
        }

        @Nullable
        /* renamed from: component57, reason: from getter */
        public final Integer getStoriesArchiveCount() {
            return this.storiesArchiveCount;
        }

        @Nullable
        /* renamed from: component58, reason: from getter */
        public final Boolean getHasUnseenStories() {
            return this.hasUnseenStories;
        }

        @Nullable
        /* renamed from: component59, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final BaseBoolInt getIsFavorite() {
            return this.isFavorite;
        }

        @Nullable
        /* renamed from: component60, reason: from getter */
        public final String getScreenName() {
            return this.screenName;
        }

        @Nullable
        /* renamed from: component61, reason: from getter */
        public final GroupsGroupIsClosed getIsClosed() {
            return this.isClosed;
        }

        @Nullable
        /* renamed from: component62, reason: from getter */
        public final GroupsGroupType getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component63, reason: from getter */
        public final BaseBoolInt getIsAdmin() {
            return this.isAdmin;
        }

        @Nullable
        /* renamed from: component64, reason: from getter */
        public final GroupsGroupAdminLevel getAdminLevel() {
            return this.adminLevel;
        }

        @Nullable
        /* renamed from: component65, reason: from getter */
        public final BaseBoolInt getIsMember() {
            return this.isMember;
        }

        @Nullable
        /* renamed from: component66, reason: from getter */
        public final BaseBoolInt getIsAdvertiser() {
            return this.isAdvertiser;
        }

        @Nullable
        /* renamed from: component67, reason: from getter */
        public final Integer getStartDate() {
            return this.startDate;
        }

        @Nullable
        /* renamed from: component68, reason: from getter */
        public final Integer getFinishDate() {
            return this.finishDate;
        }

        @Nullable
        /* renamed from: component69, reason: from getter */
        public final String getDeactivated() {
            return this.deactivated;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final BaseBoolInt getIsSubscribed() {
            return this.isSubscribed;
        }

        @Nullable
        /* renamed from: component70, reason: from getter */
        public final String getPhoto50() {
            return this.photo50;
        }

        @Nullable
        /* renamed from: component71, reason: from getter */
        public final String getPhoto100() {
            return this.photo100;
        }

        @Nullable
        /* renamed from: component72, reason: from getter */
        public final String getPhoto200() {
            return this.photo200;
        }

        @Nullable
        /* renamed from: component73, reason: from getter */
        public final String getPhoto200Orig() {
            return this.photo200Orig;
        }

        @Nullable
        /* renamed from: component74, reason: from getter */
        public final String getPhoto400() {
            return this.photo400;
        }

        @Nullable
        /* renamed from: component75, reason: from getter */
        public final String getPhoto400Orig() {
            return this.photo400Orig;
        }

        @Nullable
        /* renamed from: component76, reason: from getter */
        public final String getPhotoMax() {
            return this.photoMax;
        }

        @Nullable
        /* renamed from: component77, reason: from getter */
        public final String getPhotoMaxOrig() {
            return this.photoMaxOrig;
        }

        @Nullable
        /* renamed from: component78, reason: from getter */
        public final String getEstDate() {
            return this.estDate;
        }

        @Nullable
        /* renamed from: component79, reason: from getter */
        public final String getPublicDateLabel() {
            return this.publicDateLabel;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final BaseObject getCity() {
            return this.city;
        }

        @Nullable
        /* renamed from: component80, reason: from getter */
        public final GroupsPhotoSize getPhotoMaxSize() {
            return this.photoMaxSize;
        }

        @Nullable
        /* renamed from: component81, reason: from getter */
        public final BaseBoolInt getIsVideoLiveNotificationsBlocked() {
            return this.isVideoLiveNotificationsBlocked;
        }

        @Nullable
        /* renamed from: component82, reason: from getter */
        public final VideoLiveInfo getVideoLive() {
            return this.videoLive;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final BaseCountry getCountry() {
            return this.country;
        }

        @NotNull
        public final GroupsGroupFull copy(@NotNull UserId id2, @Nullable GroupsMarketInfo market, @Nullable GroupsGroupFullMemberStatus memberStatus, @Nullable BaseBoolInt isAdult, @Nullable BaseBoolInt isHiddenFromFeed, @Nullable BaseBoolInt isFavorite, @Nullable BaseBoolInt isSubscribed, @Nullable BaseObject city, @Nullable BaseCountry country, @Nullable BaseBoolInt verified, @Nullable String description, @Nullable String wikiPage, @Nullable Integer membersCount, @Nullable String membersCountText, @Nullable Integer requestsCount, @Nullable Integer videoLiveLevel, @Nullable Integer videoLiveCount, @Nullable Integer clipsCount, @Nullable GroupsCountersGroup counters, @Nullable GroupsCover cover, @Nullable BaseBoolInt canPost, @Nullable BaseBoolInt canSuggest, @Nullable BaseBoolInt canUploadStory, @Nullable BaseBoolInt canUploadDoc, @Nullable BaseBoolInt canUploadVideo, @Nullable BaseBoolInt canSeeAllPosts, @Nullable BaseBoolInt canCreateTopic, @Nullable String activity, @Nullable Integer fixedPost, @Nullable BaseBoolInt hasPhoto, @Nullable BaseCropPhoto cropPhoto, @Nullable String status, @Nullable AudioAudio statusAudio, @Nullable Integer mainAlbumId, @Nullable List<GroupsLinksItem> links, @Nullable List<GroupsContactsItem> contacts, @Nullable Wall wall, @Nullable String site, @Nullable GroupsGroupFullSection mainSection, @Nullable GroupsGroupFullSection secondarySection, @Nullable BaseBoolInt trending, @Nullable BaseBoolInt canMessage, @Nullable BaseBoolInt isMessagesBlocked, @Nullable BaseBoolInt canSendNotify, @Nullable GroupsOnlineStatus onlineStatus, @Nullable Integer invitedBy, @Nullable GroupsGroupFullAgeLimits ageLimits, @Nullable GroupsGroupBanInfo banInfo, @Nullable Boolean hasMarketApp, @Nullable Boolean usingVkpayMarketApp, @Nullable Boolean hasGroupChannel, @Nullable GroupsAddressesInfo addresses, @Nullable Boolean isSubscribedPodcasts, @Nullable Boolean canSubscribePodcasts, @Nullable Boolean canSubscribePosts, @Nullable GroupsLiveCovers liveCovers, @Nullable Integer storiesArchiveCount, @Nullable Boolean hasUnseenStories, @Nullable String name, @Nullable String screenName, @Nullable GroupsGroupIsClosed isClosed, @Nullable GroupsGroupType type, @Nullable BaseBoolInt isAdmin, @Nullable GroupsGroupAdminLevel adminLevel, @Nullable BaseBoolInt isMember, @Nullable BaseBoolInt isAdvertiser, @Nullable Integer startDate, @Nullable Integer finishDate, @Nullable String deactivated, @Nullable String photo50, @Nullable String photo100, @Nullable String photo200, @Nullable String photo200Orig, @Nullable String photo400, @Nullable String photo400Orig, @Nullable String photoMax, @Nullable String photoMaxOrig, @Nullable String estDate, @Nullable String publicDateLabel, @Nullable GroupsPhotoSize photoMaxSize, @Nullable BaseBoolInt isVideoLiveNotificationsBlocked, @Nullable VideoLiveInfo videoLive) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new GroupsGroupFull(id2, market, memberStatus, isAdult, isHiddenFromFeed, isFavorite, isSubscribed, city, country, verified, description, wikiPage, membersCount, membersCountText, requestsCount, videoLiveLevel, videoLiveCount, clipsCount, counters, cover, canPost, canSuggest, canUploadStory, canUploadDoc, canUploadVideo, canSeeAllPosts, canCreateTopic, activity, fixedPost, hasPhoto, cropPhoto, status, statusAudio, mainAlbumId, links, contacts, wall, site, mainSection, secondarySection, trending, canMessage, isMessagesBlocked, canSendNotify, onlineStatus, invitedBy, ageLimits, banInfo, hasMarketApp, usingVkpayMarketApp, hasGroupChannel, addresses, isSubscribedPodcasts, canSubscribePodcasts, canSubscribePosts, liveCovers, storiesArchiveCount, hasUnseenStories, name, screenName, isClosed, type, isAdmin, adminLevel, isMember, isAdvertiser, startDate, finishDate, deactivated, photo50, photo100, photo200, photo200Orig, photo400, photo400Orig, photoMax, photoMaxOrig, estDate, publicDateLabel, photoMaxSize, isVideoLiveNotificationsBlocked, videoLive);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupsGroupFull)) {
                return false;
            }
            GroupsGroupFull groupsGroupFull = (GroupsGroupFull) other;
            return Intrinsics.areEqual(this.id, groupsGroupFull.id) && Intrinsics.areEqual(this.market, groupsGroupFull.market) && this.memberStatus == groupsGroupFull.memberStatus && this.isAdult == groupsGroupFull.isAdult && this.isHiddenFromFeed == groupsGroupFull.isHiddenFromFeed && this.isFavorite == groupsGroupFull.isFavorite && this.isSubscribed == groupsGroupFull.isSubscribed && Intrinsics.areEqual(this.city, groupsGroupFull.city) && Intrinsics.areEqual(this.country, groupsGroupFull.country) && this.verified == groupsGroupFull.verified && Intrinsics.areEqual(this.description, groupsGroupFull.description) && Intrinsics.areEqual(this.wikiPage, groupsGroupFull.wikiPage) && Intrinsics.areEqual(this.membersCount, groupsGroupFull.membersCount) && Intrinsics.areEqual(this.membersCountText, groupsGroupFull.membersCountText) && Intrinsics.areEqual(this.requestsCount, groupsGroupFull.requestsCount) && Intrinsics.areEqual(this.videoLiveLevel, groupsGroupFull.videoLiveLevel) && Intrinsics.areEqual(this.videoLiveCount, groupsGroupFull.videoLiveCount) && Intrinsics.areEqual(this.clipsCount, groupsGroupFull.clipsCount) && Intrinsics.areEqual(this.counters, groupsGroupFull.counters) && Intrinsics.areEqual(this.cover, groupsGroupFull.cover) && this.canPost == groupsGroupFull.canPost && this.canSuggest == groupsGroupFull.canSuggest && this.canUploadStory == groupsGroupFull.canUploadStory && this.canUploadDoc == groupsGroupFull.canUploadDoc && this.canUploadVideo == groupsGroupFull.canUploadVideo && this.canSeeAllPosts == groupsGroupFull.canSeeAllPosts && this.canCreateTopic == groupsGroupFull.canCreateTopic && Intrinsics.areEqual(this.activity, groupsGroupFull.activity) && Intrinsics.areEqual(this.fixedPost, groupsGroupFull.fixedPost) && this.hasPhoto == groupsGroupFull.hasPhoto && Intrinsics.areEqual(this.cropPhoto, groupsGroupFull.cropPhoto) && Intrinsics.areEqual(this.status, groupsGroupFull.status) && Intrinsics.areEqual(this.statusAudio, groupsGroupFull.statusAudio) && Intrinsics.areEqual(this.mainAlbumId, groupsGroupFull.mainAlbumId) && Intrinsics.areEqual(this.links, groupsGroupFull.links) && Intrinsics.areEqual(this.contacts, groupsGroupFull.contacts) && this.wall == groupsGroupFull.wall && Intrinsics.areEqual(this.site, groupsGroupFull.site) && this.mainSection == groupsGroupFull.mainSection && this.secondarySection == groupsGroupFull.secondarySection && this.trending == groupsGroupFull.trending && this.canMessage == groupsGroupFull.canMessage && this.isMessagesBlocked == groupsGroupFull.isMessagesBlocked && this.canSendNotify == groupsGroupFull.canSendNotify && Intrinsics.areEqual(this.onlineStatus, groupsGroupFull.onlineStatus) && Intrinsics.areEqual(this.invitedBy, groupsGroupFull.invitedBy) && this.ageLimits == groupsGroupFull.ageLimits && Intrinsics.areEqual(this.banInfo, groupsGroupFull.banInfo) && Intrinsics.areEqual(this.hasMarketApp, groupsGroupFull.hasMarketApp) && Intrinsics.areEqual(this.usingVkpayMarketApp, groupsGroupFull.usingVkpayMarketApp) && Intrinsics.areEqual(this.hasGroupChannel, groupsGroupFull.hasGroupChannel) && Intrinsics.areEqual(this.addresses, groupsGroupFull.addresses) && Intrinsics.areEqual(this.isSubscribedPodcasts, groupsGroupFull.isSubscribedPodcasts) && Intrinsics.areEqual(this.canSubscribePodcasts, groupsGroupFull.canSubscribePodcasts) && Intrinsics.areEqual(this.canSubscribePosts, groupsGroupFull.canSubscribePosts) && Intrinsics.areEqual(this.liveCovers, groupsGroupFull.liveCovers) && Intrinsics.areEqual(this.storiesArchiveCount, groupsGroupFull.storiesArchiveCount) && Intrinsics.areEqual(this.hasUnseenStories, groupsGroupFull.hasUnseenStories) && Intrinsics.areEqual(this.name, groupsGroupFull.name) && Intrinsics.areEqual(this.screenName, groupsGroupFull.screenName) && this.isClosed == groupsGroupFull.isClosed && this.type == groupsGroupFull.type && this.isAdmin == groupsGroupFull.isAdmin && this.adminLevel == groupsGroupFull.adminLevel && this.isMember == groupsGroupFull.isMember && this.isAdvertiser == groupsGroupFull.isAdvertiser && Intrinsics.areEqual(this.startDate, groupsGroupFull.startDate) && Intrinsics.areEqual(this.finishDate, groupsGroupFull.finishDate) && Intrinsics.areEqual(this.deactivated, groupsGroupFull.deactivated) && Intrinsics.areEqual(this.photo50, groupsGroupFull.photo50) && Intrinsics.areEqual(this.photo100, groupsGroupFull.photo100) && Intrinsics.areEqual(this.photo200, groupsGroupFull.photo200) && Intrinsics.areEqual(this.photo200Orig, groupsGroupFull.photo200Orig) && Intrinsics.areEqual(this.photo400, groupsGroupFull.photo400) && Intrinsics.areEqual(this.photo400Orig, groupsGroupFull.photo400Orig) && Intrinsics.areEqual(this.photoMax, groupsGroupFull.photoMax) && Intrinsics.areEqual(this.photoMaxOrig, groupsGroupFull.photoMaxOrig) && Intrinsics.areEqual(this.estDate, groupsGroupFull.estDate) && Intrinsics.areEqual(this.publicDateLabel, groupsGroupFull.publicDateLabel) && Intrinsics.areEqual(this.photoMaxSize, groupsGroupFull.photoMaxSize) && this.isVideoLiveNotificationsBlocked == groupsGroupFull.isVideoLiveNotificationsBlocked && Intrinsics.areEqual(this.videoLive, groupsGroupFull.videoLive);
        }

        @Nullable
        public final String getActivity() {
            return this.activity;
        }

        @Nullable
        public final GroupsAddressesInfo getAddresses() {
            return this.addresses;
        }

        @Nullable
        public final GroupsGroupAdminLevel getAdminLevel() {
            return this.adminLevel;
        }

        @Nullable
        public final GroupsGroupFullAgeLimits getAgeLimits() {
            return this.ageLimits;
        }

        @Nullable
        public final GroupsGroupBanInfo getBanInfo() {
            return this.banInfo;
        }

        @Nullable
        public final BaseBoolInt getCanCreateTopic() {
            return this.canCreateTopic;
        }

        @Nullable
        public final BaseBoolInt getCanMessage() {
            return this.canMessage;
        }

        @Nullable
        public final BaseBoolInt getCanPost() {
            return this.canPost;
        }

        @Nullable
        public final BaseBoolInt getCanSeeAllPosts() {
            return this.canSeeAllPosts;
        }

        @Nullable
        public final BaseBoolInt getCanSendNotify() {
            return this.canSendNotify;
        }

        @Nullable
        public final Boolean getCanSubscribePodcasts() {
            return this.canSubscribePodcasts;
        }

        @Nullable
        public final Boolean getCanSubscribePosts() {
            return this.canSubscribePosts;
        }

        @Nullable
        public final BaseBoolInt getCanSuggest() {
            return this.canSuggest;
        }

        @Nullable
        public final BaseBoolInt getCanUploadDoc() {
            return this.canUploadDoc;
        }

        @Nullable
        public final BaseBoolInt getCanUploadStory() {
            return this.canUploadStory;
        }

        @Nullable
        public final BaseBoolInt getCanUploadVideo() {
            return this.canUploadVideo;
        }

        @Nullable
        public final BaseObject getCity() {
            return this.city;
        }

        @Nullable
        public final Integer getClipsCount() {
            return this.clipsCount;
        }

        @Nullable
        public final List<GroupsContactsItem> getContacts() {
            return this.contacts;
        }

        @Nullable
        public final GroupsCountersGroup getCounters() {
            return this.counters;
        }

        @Nullable
        public final BaseCountry getCountry() {
            return this.country;
        }

        @Nullable
        public final GroupsCover getCover() {
            return this.cover;
        }

        @Nullable
        public final BaseCropPhoto getCropPhoto() {
            return this.cropPhoto;
        }

        @Nullable
        public final String getDeactivated() {
            return this.deactivated;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getEstDate() {
            return this.estDate;
        }

        @Nullable
        public final Integer getFinishDate() {
            return this.finishDate;
        }

        @Nullable
        public final Integer getFixedPost() {
            return this.fixedPost;
        }

        @Nullable
        public final Boolean getHasGroupChannel() {
            return this.hasGroupChannel;
        }

        @Nullable
        public final Boolean getHasMarketApp() {
            return this.hasMarketApp;
        }

        @Nullable
        public final BaseBoolInt getHasPhoto() {
            return this.hasPhoto;
        }

        @Nullable
        public final Boolean getHasUnseenStories() {
            return this.hasUnseenStories;
        }

        @NotNull
        public final UserId getId() {
            return this.id;
        }

        @Nullable
        public final Integer getInvitedBy() {
            return this.invitedBy;
        }

        @Nullable
        public final List<GroupsLinksItem> getLinks() {
            return this.links;
        }

        @Nullable
        public final GroupsLiveCovers getLiveCovers() {
            return this.liveCovers;
        }

        @Nullable
        public final Integer getMainAlbumId() {
            return this.mainAlbumId;
        }

        @Nullable
        public final GroupsGroupFullSection getMainSection() {
            return this.mainSection;
        }

        @Nullable
        public final GroupsMarketInfo getMarket() {
            return this.market;
        }

        @Nullable
        public final GroupsGroupFullMemberStatus getMemberStatus() {
            return this.memberStatus;
        }

        @Nullable
        public final Integer getMembersCount() {
            return this.membersCount;
        }

        @Nullable
        public final String getMembersCountText() {
            return this.membersCountText;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final GroupsOnlineStatus getOnlineStatus() {
            return this.onlineStatus;
        }

        @Nullable
        public final String getPhoto100() {
            return this.photo100;
        }

        @Nullable
        public final String getPhoto200() {
            return this.photo200;
        }

        @Nullable
        public final String getPhoto200Orig() {
            return this.photo200Orig;
        }

        @Nullable
        public final String getPhoto400() {
            return this.photo400;
        }

        @Nullable
        public final String getPhoto400Orig() {
            return this.photo400Orig;
        }

        @Nullable
        public final String getPhoto50() {
            return this.photo50;
        }

        @Nullable
        public final String getPhotoMax() {
            return this.photoMax;
        }

        @Nullable
        public final String getPhotoMaxOrig() {
            return this.photoMaxOrig;
        }

        @Nullable
        public final GroupsPhotoSize getPhotoMaxSize() {
            return this.photoMaxSize;
        }

        @Nullable
        public final String getPublicDateLabel() {
            return this.publicDateLabel;
        }

        @Nullable
        public final Integer getRequestsCount() {
            return this.requestsCount;
        }

        @Nullable
        public final String getScreenName() {
            return this.screenName;
        }

        @Nullable
        public final GroupsGroupFullSection getSecondarySection() {
            return this.secondarySection;
        }

        @Nullable
        public final String getSite() {
            return this.site;
        }

        @Nullable
        public final Integer getStartDate() {
            return this.startDate;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        public final AudioAudio getStatusAudio() {
            return this.statusAudio;
        }

        @Nullable
        public final Integer getStoriesArchiveCount() {
            return this.storiesArchiveCount;
        }

        @Nullable
        public final BaseBoolInt getTrending() {
            return this.trending;
        }

        @Nullable
        public final GroupsGroupType getType() {
            return this.type;
        }

        @Nullable
        public final Boolean getUsingVkpayMarketApp() {
            return this.usingVkpayMarketApp;
        }

        @Nullable
        public final BaseBoolInt getVerified() {
            return this.verified;
        }

        @Nullable
        public final VideoLiveInfo getVideoLive() {
            return this.videoLive;
        }

        @Nullable
        public final Integer getVideoLiveCount() {
            return this.videoLiveCount;
        }

        @Nullable
        public final Integer getVideoLiveLevel() {
            return this.videoLiveLevel;
        }

        @Nullable
        public final Wall getWall() {
            return this.wall;
        }

        @Nullable
        public final String getWikiPage() {
            return this.wikiPage;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            GroupsMarketInfo groupsMarketInfo = this.market;
            int iHashCode2 = (iHashCode + (groupsMarketInfo == null ? 0 : groupsMarketInfo.hashCode())) * 31;
            GroupsGroupFullMemberStatus groupsGroupFullMemberStatus = this.memberStatus;
            int iHashCode3 = (iHashCode2 + (groupsGroupFullMemberStatus == null ? 0 : groupsGroupFullMemberStatus.hashCode())) * 31;
            BaseBoolInt baseBoolInt = this.isAdult;
            int iHashCode4 = (iHashCode3 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
            BaseBoolInt baseBoolInt2 = this.isHiddenFromFeed;
            int iHashCode5 = (iHashCode4 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
            BaseBoolInt baseBoolInt3 = this.isFavorite;
            int iHashCode6 = (iHashCode5 + (baseBoolInt3 == null ? 0 : baseBoolInt3.hashCode())) * 31;
            BaseBoolInt baseBoolInt4 = this.isSubscribed;
            int iHashCode7 = (iHashCode6 + (baseBoolInt4 == null ? 0 : baseBoolInt4.hashCode())) * 31;
            BaseObject baseObject = this.city;
            int iHashCode8 = (iHashCode7 + (baseObject == null ? 0 : baseObject.hashCode())) * 31;
            BaseCountry baseCountry = this.country;
            int iHashCode9 = (iHashCode8 + (baseCountry == null ? 0 : baseCountry.hashCode())) * 31;
            BaseBoolInt baseBoolInt5 = this.verified;
            int iHashCode10 = (iHashCode9 + (baseBoolInt5 == null ? 0 : baseBoolInt5.hashCode())) * 31;
            String str = this.description;
            int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.wikiPage;
            int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.membersCount;
            int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.membersCountText;
            int iHashCode14 = (iHashCode13 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.requestsCount;
            int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.videoLiveLevel;
            int iHashCode16 = (iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.videoLiveCount;
            int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.clipsCount;
            int iHashCode18 = (iHashCode17 + (num5 == null ? 0 : num5.hashCode())) * 31;
            GroupsCountersGroup groupsCountersGroup = this.counters;
            int iHashCode19 = (iHashCode18 + (groupsCountersGroup == null ? 0 : groupsCountersGroup.hashCode())) * 31;
            GroupsCover groupsCover = this.cover;
            int iHashCode20 = (iHashCode19 + (groupsCover == null ? 0 : groupsCover.hashCode())) * 31;
            BaseBoolInt baseBoolInt6 = this.canPost;
            int iHashCode21 = (iHashCode20 + (baseBoolInt6 == null ? 0 : baseBoolInt6.hashCode())) * 31;
            BaseBoolInt baseBoolInt7 = this.canSuggest;
            int iHashCode22 = (iHashCode21 + (baseBoolInt7 == null ? 0 : baseBoolInt7.hashCode())) * 31;
            BaseBoolInt baseBoolInt8 = this.canUploadStory;
            int iHashCode23 = (iHashCode22 + (baseBoolInt8 == null ? 0 : baseBoolInt8.hashCode())) * 31;
            BaseBoolInt baseBoolInt9 = this.canUploadDoc;
            int iHashCode24 = (iHashCode23 + (baseBoolInt9 == null ? 0 : baseBoolInt9.hashCode())) * 31;
            BaseBoolInt baseBoolInt10 = this.canUploadVideo;
            int iHashCode25 = (iHashCode24 + (baseBoolInt10 == null ? 0 : baseBoolInt10.hashCode())) * 31;
            BaseBoolInt baseBoolInt11 = this.canSeeAllPosts;
            int iHashCode26 = (iHashCode25 + (baseBoolInt11 == null ? 0 : baseBoolInt11.hashCode())) * 31;
            BaseBoolInt baseBoolInt12 = this.canCreateTopic;
            int iHashCode27 = (iHashCode26 + (baseBoolInt12 == null ? 0 : baseBoolInt12.hashCode())) * 31;
            String str4 = this.activity;
            int iHashCode28 = (iHashCode27 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num6 = this.fixedPost;
            int iHashCode29 = (iHashCode28 + (num6 == null ? 0 : num6.hashCode())) * 31;
            BaseBoolInt baseBoolInt13 = this.hasPhoto;
            int iHashCode30 = (iHashCode29 + (baseBoolInt13 == null ? 0 : baseBoolInt13.hashCode())) * 31;
            BaseCropPhoto baseCropPhoto = this.cropPhoto;
            int iHashCode31 = (iHashCode30 + (baseCropPhoto == null ? 0 : baseCropPhoto.hashCode())) * 31;
            String str5 = this.status;
            int iHashCode32 = (iHashCode31 + (str5 == null ? 0 : str5.hashCode())) * 31;
            AudioAudio audioAudio = this.statusAudio;
            int iHashCode33 = (iHashCode32 + (audioAudio == null ? 0 : audioAudio.hashCode())) * 31;
            Integer num7 = this.mainAlbumId;
            int iHashCode34 = (iHashCode33 + (num7 == null ? 0 : num7.hashCode())) * 31;
            List<GroupsLinksItem> list = this.links;
            int iHashCode35 = (iHashCode34 + (list == null ? 0 : list.hashCode())) * 31;
            List<GroupsContactsItem> list2 = this.contacts;
            int iHashCode36 = (iHashCode35 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Wall wall = this.wall;
            int iHashCode37 = (iHashCode36 + (wall == null ? 0 : wall.hashCode())) * 31;
            String str6 = this.site;
            int iHashCode38 = (iHashCode37 + (str6 == null ? 0 : str6.hashCode())) * 31;
            GroupsGroupFullSection groupsGroupFullSection = this.mainSection;
            int iHashCode39 = (iHashCode38 + (groupsGroupFullSection == null ? 0 : groupsGroupFullSection.hashCode())) * 31;
            GroupsGroupFullSection groupsGroupFullSection2 = this.secondarySection;
            int iHashCode40 = (iHashCode39 + (groupsGroupFullSection2 == null ? 0 : groupsGroupFullSection2.hashCode())) * 31;
            BaseBoolInt baseBoolInt14 = this.trending;
            int iHashCode41 = (iHashCode40 + (baseBoolInt14 == null ? 0 : baseBoolInt14.hashCode())) * 31;
            BaseBoolInt baseBoolInt15 = this.canMessage;
            int iHashCode42 = (iHashCode41 + (baseBoolInt15 == null ? 0 : baseBoolInt15.hashCode())) * 31;
            BaseBoolInt baseBoolInt16 = this.isMessagesBlocked;
            int iHashCode43 = (iHashCode42 + (baseBoolInt16 == null ? 0 : baseBoolInt16.hashCode())) * 31;
            BaseBoolInt baseBoolInt17 = this.canSendNotify;
            int iHashCode44 = (iHashCode43 + (baseBoolInt17 == null ? 0 : baseBoolInt17.hashCode())) * 31;
            GroupsOnlineStatus groupsOnlineStatus = this.onlineStatus;
            int iHashCode45 = (iHashCode44 + (groupsOnlineStatus == null ? 0 : groupsOnlineStatus.hashCode())) * 31;
            Integer num8 = this.invitedBy;
            int iHashCode46 = (iHashCode45 + (num8 == null ? 0 : num8.hashCode())) * 31;
            GroupsGroupFullAgeLimits groupsGroupFullAgeLimits = this.ageLimits;
            int iHashCode47 = (iHashCode46 + (groupsGroupFullAgeLimits == null ? 0 : groupsGroupFullAgeLimits.hashCode())) * 31;
            GroupsGroupBanInfo groupsGroupBanInfo = this.banInfo;
            int iHashCode48 = (iHashCode47 + (groupsGroupBanInfo == null ? 0 : groupsGroupBanInfo.hashCode())) * 31;
            Boolean bool = this.hasMarketApp;
            int iHashCode49 = (iHashCode48 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.usingVkpayMarketApp;
            int iHashCode50 = (iHashCode49 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.hasGroupChannel;
            int iHashCode51 = (iHashCode50 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            GroupsAddressesInfo groupsAddressesInfo = this.addresses;
            int iHashCode52 = (iHashCode51 + (groupsAddressesInfo == null ? 0 : groupsAddressesInfo.hashCode())) * 31;
            Boolean bool4 = this.isSubscribedPodcasts;
            int iHashCode53 = (iHashCode52 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.canSubscribePodcasts;
            int iHashCode54 = (iHashCode53 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            Boolean bool6 = this.canSubscribePosts;
            int iHashCode55 = (iHashCode54 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
            GroupsLiveCovers groupsLiveCovers = this.liveCovers;
            int iHashCode56 = (iHashCode55 + (groupsLiveCovers == null ? 0 : groupsLiveCovers.hashCode())) * 31;
            Integer num9 = this.storiesArchiveCount;
            int iHashCode57 = (iHashCode56 + (num9 == null ? 0 : num9.hashCode())) * 31;
            Boolean bool7 = this.hasUnseenStories;
            int iHashCode58 = (iHashCode57 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
            String str7 = this.name;
            int iHashCode59 = (iHashCode58 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.screenName;
            int iHashCode60 = (iHashCode59 + (str8 == null ? 0 : str8.hashCode())) * 31;
            GroupsGroupIsClosed groupsGroupIsClosed = this.isClosed;
            int iHashCode61 = (iHashCode60 + (groupsGroupIsClosed == null ? 0 : groupsGroupIsClosed.hashCode())) * 31;
            GroupsGroupType groupsGroupType = this.type;
            int iHashCode62 = (iHashCode61 + (groupsGroupType == null ? 0 : groupsGroupType.hashCode())) * 31;
            BaseBoolInt baseBoolInt18 = this.isAdmin;
            int iHashCode63 = (iHashCode62 + (baseBoolInt18 == null ? 0 : baseBoolInt18.hashCode())) * 31;
            GroupsGroupAdminLevel groupsGroupAdminLevel = this.adminLevel;
            int iHashCode64 = (iHashCode63 + (groupsGroupAdminLevel == null ? 0 : groupsGroupAdminLevel.hashCode())) * 31;
            BaseBoolInt baseBoolInt19 = this.isMember;
            int iHashCode65 = (iHashCode64 + (baseBoolInt19 == null ? 0 : baseBoolInt19.hashCode())) * 31;
            BaseBoolInt baseBoolInt20 = this.isAdvertiser;
            int iHashCode66 = (iHashCode65 + (baseBoolInt20 == null ? 0 : baseBoolInt20.hashCode())) * 31;
            Integer num10 = this.startDate;
            int iHashCode67 = (iHashCode66 + (num10 == null ? 0 : num10.hashCode())) * 31;
            Integer num11 = this.finishDate;
            int iHashCode68 = (iHashCode67 + (num11 == null ? 0 : num11.hashCode())) * 31;
            String str9 = this.deactivated;
            int iHashCode69 = (iHashCode68 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.photo50;
            int iHashCode70 = (iHashCode69 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.photo100;
            int iHashCode71 = (iHashCode70 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.photo200;
            int iHashCode72 = (iHashCode71 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.photo200Orig;
            int iHashCode73 = (iHashCode72 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.photo400;
            int iHashCode74 = (iHashCode73 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.photo400Orig;
            int iHashCode75 = (iHashCode74 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.photoMax;
            int iHashCode76 = (iHashCode75 + (str16 == null ? 0 : str16.hashCode())) * 31;
            String str17 = this.photoMaxOrig;
            int iHashCode77 = (iHashCode76 + (str17 == null ? 0 : str17.hashCode())) * 31;
            String str18 = this.estDate;
            int iHashCode78 = (iHashCode77 + (str18 == null ? 0 : str18.hashCode())) * 31;
            String str19 = this.publicDateLabel;
            int iHashCode79 = (iHashCode78 + (str19 == null ? 0 : str19.hashCode())) * 31;
            GroupsPhotoSize groupsPhotoSize = this.photoMaxSize;
            int iHashCode80 = (iHashCode79 + (groupsPhotoSize == null ? 0 : groupsPhotoSize.hashCode())) * 31;
            BaseBoolInt baseBoolInt21 = this.isVideoLiveNotificationsBlocked;
            int iHashCode81 = (iHashCode80 + (baseBoolInt21 == null ? 0 : baseBoolInt21.hashCode())) * 31;
            VideoLiveInfo videoLiveInfo = this.videoLive;
            return iHashCode81 + (videoLiveInfo != null ? videoLiveInfo.hashCode() : 0);
        }

        @Nullable
        public final BaseBoolInt isAdmin() {
            return this.isAdmin;
        }

        @Nullable
        public final BaseBoolInt isAdult() {
            return this.isAdult;
        }

        @Nullable
        public final BaseBoolInt isAdvertiser() {
            return this.isAdvertiser;
        }

        @Nullable
        public final GroupsGroupIsClosed isClosed() {
            return this.isClosed;
        }

        @Nullable
        public final BaseBoolInt isFavorite() {
            return this.isFavorite;
        }

        @Nullable
        public final BaseBoolInt isHiddenFromFeed() {
            return this.isHiddenFromFeed;
        }

        @Nullable
        public final BaseBoolInt isMember() {
            return this.isMember;
        }

        @Nullable
        public final BaseBoolInt isMessagesBlocked() {
            return this.isMessagesBlocked;
        }

        @Nullable
        public final BaseBoolInt isSubscribed() {
            return this.isSubscribed;
        }

        @Nullable
        public final Boolean isSubscribedPodcasts() {
            return this.isSubscribedPodcasts;
        }

        @Nullable
        public final BaseBoolInt isVideoLiveNotificationsBlocked() {
            return this.isVideoLiveNotificationsBlocked;
        }

        @NotNull
        public String toString() {
            return "GroupsGroupFull(id=" + this.id + ", market=" + this.market + ", memberStatus=" + this.memberStatus + ", isAdult=" + this.isAdult + ", isHiddenFromFeed=" + this.isHiddenFromFeed + ", isFavorite=" + this.isFavorite + ", isSubscribed=" + this.isSubscribed + ", city=" + this.city + ", country=" + this.country + ", verified=" + this.verified + ", description=" + this.description + ", wikiPage=" + this.wikiPage + ", membersCount=" + this.membersCount + ", membersCountText=" + this.membersCountText + ", requestsCount=" + this.requestsCount + ", videoLiveLevel=" + this.videoLiveLevel + ", videoLiveCount=" + this.videoLiveCount + ", clipsCount=" + this.clipsCount + ", counters=" + this.counters + ", cover=" + this.cover + ", canPost=" + this.canPost + ", canSuggest=" + this.canSuggest + ", canUploadStory=" + this.canUploadStory + ", canUploadDoc=" + this.canUploadDoc + ", canUploadVideo=" + this.canUploadVideo + ", canSeeAllPosts=" + this.canSeeAllPosts + ", canCreateTopic=" + this.canCreateTopic + ", activity=" + this.activity + ", fixedPost=" + this.fixedPost + ", hasPhoto=" + this.hasPhoto + ", cropPhoto=" + this.cropPhoto + ", status=" + this.status + ", statusAudio=" + this.statusAudio + ", mainAlbumId=" + this.mainAlbumId + ", links=" + this.links + ", contacts=" + this.contacts + ", wall=" + this.wall + ", site=" + this.site + ", mainSection=" + this.mainSection + ", secondarySection=" + this.secondarySection + ", trending=" + this.trending + ", canMessage=" + this.canMessage + ", isMessagesBlocked=" + this.isMessagesBlocked + ", canSendNotify=" + this.canSendNotify + ", onlineStatus=" + this.onlineStatus + ", invitedBy=" + this.invitedBy + ", ageLimits=" + this.ageLimits + ", banInfo=" + this.banInfo + ", hasMarketApp=" + this.hasMarketApp + ", usingVkpayMarketApp=" + this.usingVkpayMarketApp + ", hasGroupChannel=" + this.hasGroupChannel + ", addresses=" + this.addresses + ", isSubscribedPodcasts=" + this.isSubscribedPodcasts + ", canSubscribePodcasts=" + this.canSubscribePodcasts + ", canSubscribePosts=" + this.canSubscribePosts + ", liveCovers=" + this.liveCovers + ", storiesArchiveCount=" + this.storiesArchiveCount + ", hasUnseenStories=" + this.hasUnseenStories + ", name=" + this.name + ", screenName=" + this.screenName + ", isClosed=" + this.isClosed + ", type=" + this.type + ", isAdmin=" + this.isAdmin + ", adminLevel=" + this.adminLevel + ", isMember=" + this.isMember + ", isAdvertiser=" + this.isAdvertiser + ", startDate=" + this.startDate + ", finishDate=" + this.finishDate + ", deactivated=" + this.deactivated + ", photo50=" + this.photo50 + ", photo100=" + this.photo100 + ", photo200=" + this.photo200 + ", photo200Orig=" + this.photo200Orig + ", photo400=" + this.photo400 + ", photo400Orig=" + this.photo400Orig + ", photoMax=" + this.photoMax + ", photoMaxOrig=" + this.photoMaxOrig + ", estDate=" + this.estDate + ", publicDateLabel=" + this.publicDateLabel + ", photoMaxSize=" + this.photoMaxSize + ", isVideoLiveNotificationsBlocked=" + this.isVideoLiveNotificationsBlocked + ", videoLive=" + this.videoLive + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupsGroupFull(@NotNull UserId id2, @Nullable GroupsMarketInfo groupsMarketInfo, @Nullable GroupsGroupFullMemberStatus groupsGroupFullMemberStatus, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable BaseBoolInt baseBoolInt3, @Nullable BaseBoolInt baseBoolInt4, @Nullable BaseObject baseObject, @Nullable BaseCountry baseCountry, @Nullable BaseBoolInt baseBoolInt5, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable GroupsCountersGroup groupsCountersGroup, @Nullable GroupsCover groupsCover, @Nullable BaseBoolInt baseBoolInt6, @Nullable BaseBoolInt baseBoolInt7, @Nullable BaseBoolInt baseBoolInt8, @Nullable BaseBoolInt baseBoolInt9, @Nullable BaseBoolInt baseBoolInt10, @Nullable BaseBoolInt baseBoolInt11, @Nullable BaseBoolInt baseBoolInt12, @Nullable String str4, @Nullable Integer num6, @Nullable BaseBoolInt baseBoolInt13, @Nullable BaseCropPhoto baseCropPhoto, @Nullable String str5, @Nullable AudioAudio audioAudio, @Nullable Integer num7, @Nullable List<GroupsLinksItem> list, @Nullable List<GroupsContactsItem> list2, @Nullable Wall wall, @Nullable String str6, @Nullable GroupsGroupFullSection groupsGroupFullSection, @Nullable GroupsGroupFullSection groupsGroupFullSection2, @Nullable BaseBoolInt baseBoolInt14, @Nullable BaseBoolInt baseBoolInt15, @Nullable BaseBoolInt baseBoolInt16, @Nullable BaseBoolInt baseBoolInt17, @Nullable GroupsOnlineStatus groupsOnlineStatus, @Nullable Integer num8, @Nullable GroupsGroupFullAgeLimits groupsGroupFullAgeLimits, @Nullable GroupsGroupBanInfo groupsGroupBanInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable GroupsAddressesInfo groupsAddressesInfo, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable GroupsLiveCovers groupsLiveCovers, @Nullable Integer num9, @Nullable Boolean bool7, @Nullable String str7, @Nullable String str8, @Nullable GroupsGroupIsClosed groupsGroupIsClosed, @Nullable GroupsGroupType groupsGroupType, @Nullable BaseBoolInt baseBoolInt18, @Nullable GroupsGroupAdminLevel groupsGroupAdminLevel, @Nullable BaseBoolInt baseBoolInt19, @Nullable BaseBoolInt baseBoolInt20, @Nullable Integer num10, @Nullable Integer num11, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable GroupsPhotoSize groupsPhotoSize, @Nullable BaseBoolInt baseBoolInt21, @Nullable VideoLiveInfo videoLiveInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            this.id = id2;
            this.market = groupsMarketInfo;
            this.memberStatus = groupsGroupFullMemberStatus;
            this.isAdult = baseBoolInt;
            this.isHiddenFromFeed = baseBoolInt2;
            this.isFavorite = baseBoolInt3;
            this.isSubscribed = baseBoolInt4;
            this.city = baseObject;
            this.country = baseCountry;
            this.verified = baseBoolInt5;
            this.description = str;
            this.wikiPage = str2;
            this.membersCount = num;
            this.membersCountText = str3;
            this.requestsCount = num2;
            this.videoLiveLevel = num3;
            this.videoLiveCount = num4;
            this.clipsCount = num5;
            this.counters = groupsCountersGroup;
            this.cover = groupsCover;
            this.canPost = baseBoolInt6;
            this.canSuggest = baseBoolInt7;
            this.canUploadStory = baseBoolInt8;
            this.canUploadDoc = baseBoolInt9;
            this.canUploadVideo = baseBoolInt10;
            this.canSeeAllPosts = baseBoolInt11;
            this.canCreateTopic = baseBoolInt12;
            this.activity = str4;
            this.fixedPost = num6;
            this.hasPhoto = baseBoolInt13;
            this.cropPhoto = baseCropPhoto;
            this.status = str5;
            this.statusAudio = audioAudio;
            this.mainAlbumId = num7;
            this.links = list;
            this.contacts = list2;
            this.wall = wall;
            this.site = str6;
            this.mainSection = groupsGroupFullSection;
            this.secondarySection = groupsGroupFullSection2;
            this.trending = baseBoolInt14;
            this.canMessage = baseBoolInt15;
            this.isMessagesBlocked = baseBoolInt16;
            this.canSendNotify = baseBoolInt17;
            this.onlineStatus = groupsOnlineStatus;
            this.invitedBy = num8;
            this.ageLimits = groupsGroupFullAgeLimits;
            this.banInfo = groupsGroupBanInfo;
            this.hasMarketApp = bool;
            this.usingVkpayMarketApp = bool2;
            this.hasGroupChannel = bool3;
            this.addresses = groupsAddressesInfo;
            this.isSubscribedPodcasts = bool4;
            this.canSubscribePodcasts = bool5;
            this.canSubscribePosts = bool6;
            this.liveCovers = groupsLiveCovers;
            this.storiesArchiveCount = num9;
            this.hasUnseenStories = bool7;
            this.name = str7;
            this.screenName = str8;
            this.isClosed = groupsGroupIsClosed;
            this.type = groupsGroupType;
            this.isAdmin = baseBoolInt18;
            this.adminLevel = groupsGroupAdminLevel;
            this.isMember = baseBoolInt19;
            this.isAdvertiser = baseBoolInt20;
            this.startDate = num10;
            this.finishDate = num11;
            this.deactivated = str9;
            this.photo50 = str10;
            this.photo100 = str11;
            this.photo200 = str12;
            this.photo200Orig = str13;
            this.photo400 = str14;
            this.photo400Orig = str15;
            this.photoMax = str16;
            this.photoMaxOrig = str17;
            this.estDate = str18;
            this.publicDateLabel = str19;
            this.photoMaxSize = groupsPhotoSize;
            this.isVideoLiveNotificationsBlocked = baseBoolInt21;
            this.videoLive = videoLiveInfo;
        }
    }

    @Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b9\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bñ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010 J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010B\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010M\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jü\u0001\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÆ\u0001¢\u0006\u0002\u0010UJ\u0013\u0010V\u001a\u00020\u001e2\b\u0010W\u001a\u0004\u0018\u00010XHÖ\u0003J\t\u0010Y\u001a\u00020\u0012HÖ\u0001J\t\u0010Z\u001a\u00020\tHÖ\u0001R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\u001f\u0010\"R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010+\u001a\u0004\b3\u0010*R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00102R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u00102R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u00102¨\u0006["}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$UsersUserXtrType;", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem;", "id", "Lcom/vk/dto/common/id/UserId;", "type", "Lcom/vk/sdk/api/users/dto/UsersUserType;", "sex", "Lcom/vk/sdk/api/base/dto/BaseSex;", "screenName", "", "photo50", "photo100", "onlineInfo", "Lcom/vk/sdk/api/users/dto/UsersOnlineInfo;", "online", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "onlineMobile", "onlineApp", "", "verified", "trending", "friendStatus", "Lcom/vk/sdk/api/friends/dto/FriendsFriendStatusStatus;", "mutual", "Lcom/vk/sdk/api/friends/dto/FriendsRequestsMutual;", "deactivated", "firstName", "hidden", "lastName", "canAccessClosed", "", "isClosed", "(Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/users/dto/UsersUserType;Lcom/vk/sdk/api/base/dto/BaseSex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/users/dto/UsersOnlineInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/friends/dto/FriendsFriendStatusStatus;Lcom/vk/sdk/api/friends/dto/FriendsRequestsMutual;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCanAccessClosed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeactivated", "()Ljava/lang/String;", "getFirstName", "getFriendStatus", "()Lcom/vk/sdk/api/friends/dto/FriendsFriendStatusStatus;", "getHidden", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "()Lcom/vk/dto/common/id/UserId;", "getLastName", "getMutual", "()Lcom/vk/sdk/api/friends/dto/FriendsRequestsMutual;", "getOnline", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getOnlineApp", "getOnlineInfo", "()Lcom/vk/sdk/api/users/dto/UsersOnlineInfo;", "getOnlineMobile", "getPhoto100", "getPhoto50", "getScreenName", "getSex", "()Lcom/vk/sdk/api/base/dto/BaseSex;", "getTrending", "getType", "()Lcom/vk/sdk/api/users/dto/UsersUserType;", "getVerified", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/users/dto/UsersUserType;Lcom/vk/sdk/api/base/dto/BaseSex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/users/dto/UsersOnlineInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/friends/dto/FriendsFriendStatusStatus;Lcom/vk/sdk/api/friends/dto/FriendsRequestsMutual;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem$UsersUserXtrType;", "equals", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class UsersUserXtrType extends UsersSubscriptionsItem {

        @SerializedName("can_access_closed")
        @Nullable
        private final Boolean canAccessClosed;

        @SerializedName("deactivated")
        @Nullable
        private final String deactivated;

        @SerializedName("first_name")
        @Nullable
        private final String firstName;

        @SerializedName("friend_status")
        @Nullable
        private final FriendsFriendStatusStatus friendStatus;

        @SerializedName("hidden")
        @Nullable
        private final Integer hidden;

        @SerializedName("id")
        @NotNull
        private final UserId id;

        @SerializedName("is_closed")
        @Nullable
        private final Boolean isClosed;

        @SerializedName("last_name")
        @Nullable
        private final String lastName;

        @SerializedName("mutual")
        @Nullable
        private final FriendsRequestsMutual mutual;

        @SerializedName("online")
        @Nullable
        private final BaseBoolInt online;

        @SerializedName("online_app")
        @Nullable
        private final Integer onlineApp;

        @SerializedName("online_info")
        @Nullable
        private final UsersOnlineInfo onlineInfo;

        @SerializedName("online_mobile")
        @Nullable
        private final BaseBoolInt onlineMobile;

        @SerializedName("photo_100")
        @Nullable
        private final String photo100;

        @SerializedName("photo_50")
        @Nullable
        private final String photo50;

        @SerializedName("screen_name")
        @Nullable
        private final String screenName;

        @SerializedName("sex")
        @Nullable
        private final BaseSex sex;

        @SerializedName("trending")
        @Nullable
        private final BaseBoolInt trending;

        @SerializedName("type")
        @Nullable
        private final UsersUserType type;

        @SerializedName("verified")
        @Nullable
        private final BaseBoolInt verified;

        public /* synthetic */ UsersUserXtrType(UserId userId, UsersUserType usersUserType, BaseSex baseSex, String str, String str2, String str3, UsersOnlineInfo usersOnlineInfo, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, Integer num, BaseBoolInt baseBoolInt3, BaseBoolInt baseBoolInt4, FriendsFriendStatusStatus friendsFriendStatusStatus, FriendsRequestsMutual friendsRequestsMutual, String str4, String str5, Integer num2, String str6, Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(userId, (i11 & 2) != 0 ? null : usersUserType, (i11 & 4) != 0 ? null : baseSex, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : usersOnlineInfo, (i11 & 128) != 0 ? null : baseBoolInt, (i11 & 256) != 0 ? null : baseBoolInt2, (i11 & 512) != 0 ? null : num, (i11 & 1024) != 0 ? null : baseBoolInt3, (i11 & 2048) != 0 ? null : baseBoolInt4, (i11 & 4096) != 0 ? null : friendsFriendStatusStatus, (i11 & 8192) != 0 ? null : friendsRequestsMutual, (i11 & 16384) != 0 ? null : str4, (i11 & 32768) != 0 ? null : str5, (i11 & 65536) != 0 ? null : num2, (i11 & 131072) != 0 ? null : str6, (i11 & 262144) != 0 ? null : bool, (i11 & 524288) != 0 ? null : bool2);
        }

        public static /* synthetic */ UsersUserXtrType copy$default(UsersUserXtrType usersUserXtrType, UserId userId, UsersUserType usersUserType, BaseSex baseSex, String str, String str2, String str3, UsersOnlineInfo usersOnlineInfo, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, Integer num, BaseBoolInt baseBoolInt3, BaseBoolInt baseBoolInt4, FriendsFriendStatusStatus friendsFriendStatusStatus, FriendsRequestsMutual friendsRequestsMutual, String str4, String str5, Integer num2, String str6, Boolean bool, Boolean bool2, int i11, Object obj) {
            Boolean bool3;
            Boolean bool4;
            UserId userId2 = (i11 & 1) != 0 ? usersUserXtrType.id : userId;
            UsersUserType usersUserType2 = (i11 & 2) != 0 ? usersUserXtrType.type : usersUserType;
            BaseSex baseSex2 = (i11 & 4) != 0 ? usersUserXtrType.sex : baseSex;
            String str7 = (i11 & 8) != 0 ? usersUserXtrType.screenName : str;
            String str8 = (i11 & 16) != 0 ? usersUserXtrType.photo50 : str2;
            String str9 = (i11 & 32) != 0 ? usersUserXtrType.photo100 : str3;
            UsersOnlineInfo usersOnlineInfo2 = (i11 & 64) != 0 ? usersUserXtrType.onlineInfo : usersOnlineInfo;
            BaseBoolInt baseBoolInt5 = (i11 & 128) != 0 ? usersUserXtrType.online : baseBoolInt;
            BaseBoolInt baseBoolInt6 = (i11 & 256) != 0 ? usersUserXtrType.onlineMobile : baseBoolInt2;
            Integer num3 = (i11 & 512) != 0 ? usersUserXtrType.onlineApp : num;
            BaseBoolInt baseBoolInt7 = (i11 & 1024) != 0 ? usersUserXtrType.verified : baseBoolInt3;
            BaseBoolInt baseBoolInt8 = (i11 & 2048) != 0 ? usersUserXtrType.trending : baseBoolInt4;
            FriendsFriendStatusStatus friendsFriendStatusStatus2 = (i11 & 4096) != 0 ? usersUserXtrType.friendStatus : friendsFriendStatusStatus;
            FriendsRequestsMutual friendsRequestsMutual2 = (i11 & 8192) != 0 ? usersUserXtrType.mutual : friendsRequestsMutual;
            UserId userId3 = userId2;
            String str10 = (i11 & 16384) != 0 ? usersUserXtrType.deactivated : str4;
            String str11 = (i11 & 32768) != 0 ? usersUserXtrType.firstName : str5;
            Integer num4 = (i11 & 65536) != 0 ? usersUserXtrType.hidden : num2;
            String str12 = (i11 & 131072) != 0 ? usersUserXtrType.lastName : str6;
            Boolean bool5 = (i11 & 262144) != 0 ? usersUserXtrType.canAccessClosed : bool;
            if ((i11 & 524288) != 0) {
                bool4 = bool5;
                bool3 = usersUserXtrType.isClosed;
            } else {
                bool3 = bool2;
                bool4 = bool5;
            }
            return usersUserXtrType.copy(userId3, usersUserType2, baseSex2, str7, str8, str9, usersOnlineInfo2, baseBoolInt5, baseBoolInt6, num3, baseBoolInt7, baseBoolInt8, friendsFriendStatusStatus2, friendsRequestsMutual2, str10, str11, num4, str12, bool4, bool3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final UserId getId() {
            return this.id;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final Integer getOnlineApp() {
            return this.onlineApp;
        }

        @Nullable
        /* renamed from: component11, reason: from getter */
        public final BaseBoolInt getVerified() {
            return this.verified;
        }

        @Nullable
        /* renamed from: component12, reason: from getter */
        public final BaseBoolInt getTrending() {
            return this.trending;
        }

        @Nullable
        /* renamed from: component13, reason: from getter */
        public final FriendsFriendStatusStatus getFriendStatus() {
            return this.friendStatus;
        }

        @Nullable
        /* renamed from: component14, reason: from getter */
        public final FriendsRequestsMutual getMutual() {
            return this.mutual;
        }

        @Nullable
        /* renamed from: component15, reason: from getter */
        public final String getDeactivated() {
            return this.deactivated;
        }

        @Nullable
        /* renamed from: component16, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        /* renamed from: component17, reason: from getter */
        public final Integer getHidden() {
            return this.hidden;
        }

        @Nullable
        /* renamed from: component18, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        /* renamed from: component19, reason: from getter */
        public final Boolean getCanAccessClosed() {
            return this.canAccessClosed;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final UsersUserType getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component20, reason: from getter */
        public final Boolean getIsClosed() {
            return this.isClosed;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final BaseSex getSex() {
            return this.sex;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getScreenName() {
            return this.screenName;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getPhoto50() {
            return this.photo50;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getPhoto100() {
            return this.photo100;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final UsersOnlineInfo getOnlineInfo() {
            return this.onlineInfo;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final BaseBoolInt getOnline() {
            return this.online;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final BaseBoolInt getOnlineMobile() {
            return this.onlineMobile;
        }

        @NotNull
        public final UsersUserXtrType copy(@NotNull UserId id2, @Nullable UsersUserType type, @Nullable BaseSex sex, @Nullable String screenName, @Nullable String photo50, @Nullable String photo100, @Nullable UsersOnlineInfo onlineInfo, @Nullable BaseBoolInt online, @Nullable BaseBoolInt onlineMobile, @Nullable Integer onlineApp, @Nullable BaseBoolInt verified, @Nullable BaseBoolInt trending, @Nullable FriendsFriendStatusStatus friendStatus, @Nullable FriendsRequestsMutual mutual, @Nullable String deactivated, @Nullable String firstName, @Nullable Integer hidden, @Nullable String lastName, @Nullable Boolean canAccessClosed, @Nullable Boolean isClosed) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new UsersUserXtrType(id2, type, sex, screenName, photo50, photo100, onlineInfo, online, onlineMobile, onlineApp, verified, trending, friendStatus, mutual, deactivated, firstName, hidden, lastName, canAccessClosed, isClosed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UsersUserXtrType)) {
                return false;
            }
            UsersUserXtrType usersUserXtrType = (UsersUserXtrType) other;
            return Intrinsics.areEqual(this.id, usersUserXtrType.id) && this.type == usersUserXtrType.type && this.sex == usersUserXtrType.sex && Intrinsics.areEqual(this.screenName, usersUserXtrType.screenName) && Intrinsics.areEqual(this.photo50, usersUserXtrType.photo50) && Intrinsics.areEqual(this.photo100, usersUserXtrType.photo100) && Intrinsics.areEqual(this.onlineInfo, usersUserXtrType.onlineInfo) && this.online == usersUserXtrType.online && this.onlineMobile == usersUserXtrType.onlineMobile && Intrinsics.areEqual(this.onlineApp, usersUserXtrType.onlineApp) && this.verified == usersUserXtrType.verified && this.trending == usersUserXtrType.trending && this.friendStatus == usersUserXtrType.friendStatus && Intrinsics.areEqual(this.mutual, usersUserXtrType.mutual) && Intrinsics.areEqual(this.deactivated, usersUserXtrType.deactivated) && Intrinsics.areEqual(this.firstName, usersUserXtrType.firstName) && Intrinsics.areEqual(this.hidden, usersUserXtrType.hidden) && Intrinsics.areEqual(this.lastName, usersUserXtrType.lastName) && Intrinsics.areEqual(this.canAccessClosed, usersUserXtrType.canAccessClosed) && Intrinsics.areEqual(this.isClosed, usersUserXtrType.isClosed);
        }

        @Nullable
        public final Boolean getCanAccessClosed() {
            return this.canAccessClosed;
        }

        @Nullable
        public final String getDeactivated() {
            return this.deactivated;
        }

        @Nullable
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        public final FriendsFriendStatusStatus getFriendStatus() {
            return this.friendStatus;
        }

        @Nullable
        public final Integer getHidden() {
            return this.hidden;
        }

        @NotNull
        public final UserId getId() {
            return this.id;
        }

        @Nullable
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        public final FriendsRequestsMutual getMutual() {
            return this.mutual;
        }

        @Nullable
        public final BaseBoolInt getOnline() {
            return this.online;
        }

        @Nullable
        public final Integer getOnlineApp() {
            return this.onlineApp;
        }

        @Nullable
        public final UsersOnlineInfo getOnlineInfo() {
            return this.onlineInfo;
        }

        @Nullable
        public final BaseBoolInt getOnlineMobile() {
            return this.onlineMobile;
        }

        @Nullable
        public final String getPhoto100() {
            return this.photo100;
        }

        @Nullable
        public final String getPhoto50() {
            return this.photo50;
        }

        @Nullable
        public final String getScreenName() {
            return this.screenName;
        }

        @Nullable
        public final BaseSex getSex() {
            return this.sex;
        }

        @Nullable
        public final BaseBoolInt getTrending() {
            return this.trending;
        }

        @Nullable
        public final UsersUserType getType() {
            return this.type;
        }

        @Nullable
        public final BaseBoolInt getVerified() {
            return this.verified;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            UsersUserType usersUserType = this.type;
            int iHashCode2 = (iHashCode + (usersUserType == null ? 0 : usersUserType.hashCode())) * 31;
            BaseSex baseSex = this.sex;
            int iHashCode3 = (iHashCode2 + (baseSex == null ? 0 : baseSex.hashCode())) * 31;
            String str = this.screenName;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.photo50;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.photo100;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            UsersOnlineInfo usersOnlineInfo = this.onlineInfo;
            int iHashCode7 = (iHashCode6 + (usersOnlineInfo == null ? 0 : usersOnlineInfo.hashCode())) * 31;
            BaseBoolInt baseBoolInt = this.online;
            int iHashCode8 = (iHashCode7 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
            BaseBoolInt baseBoolInt2 = this.onlineMobile;
            int iHashCode9 = (iHashCode8 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
            Integer num = this.onlineApp;
            int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
            BaseBoolInt baseBoolInt3 = this.verified;
            int iHashCode11 = (iHashCode10 + (baseBoolInt3 == null ? 0 : baseBoolInt3.hashCode())) * 31;
            BaseBoolInt baseBoolInt4 = this.trending;
            int iHashCode12 = (iHashCode11 + (baseBoolInt4 == null ? 0 : baseBoolInt4.hashCode())) * 31;
            FriendsFriendStatusStatus friendsFriendStatusStatus = this.friendStatus;
            int iHashCode13 = (iHashCode12 + (friendsFriendStatusStatus == null ? 0 : friendsFriendStatusStatus.hashCode())) * 31;
            FriendsRequestsMutual friendsRequestsMutual = this.mutual;
            int iHashCode14 = (iHashCode13 + (friendsRequestsMutual == null ? 0 : friendsRequestsMutual.hashCode())) * 31;
            String str4 = this.deactivated;
            int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.firstName;
            int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num2 = this.hidden;
            int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str6 = this.lastName;
            int iHashCode18 = (iHashCode17 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Boolean bool = this.canAccessClosed;
            int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isClosed;
            return iHashCode19 + (bool2 != null ? bool2.hashCode() : 0);
        }

        @Nullable
        public final Boolean isClosed() {
            return this.isClosed;
        }

        @NotNull
        public String toString() {
            return "UsersUserXtrType(id=" + this.id + ", type=" + this.type + ", sex=" + this.sex + ", screenName=" + this.screenName + ", photo50=" + this.photo50 + ", photo100=" + this.photo100 + ", onlineInfo=" + this.onlineInfo + ", online=" + this.online + ", onlineMobile=" + this.onlineMobile + ", onlineApp=" + this.onlineApp + ", verified=" + this.verified + ", trending=" + this.trending + ", friendStatus=" + this.friendStatus + ", mutual=" + this.mutual + ", deactivated=" + this.deactivated + ", firstName=" + this.firstName + ", hidden=" + this.hidden + ", lastName=" + this.lastName + ", canAccessClosed=" + this.canAccessClosed + ", isClosed=" + this.isClosed + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UsersUserXtrType(@NotNull UserId id2, @Nullable UsersUserType usersUserType, @Nullable BaseSex baseSex, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable UsersOnlineInfo usersOnlineInfo, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable Integer num, @Nullable BaseBoolInt baseBoolInt3, @Nullable BaseBoolInt baseBoolInt4, @Nullable FriendsFriendStatusStatus friendsFriendStatusStatus, @Nullable FriendsRequestsMutual friendsRequestsMutual, @Nullable String str4, @Nullable String str5, @Nullable Integer num2, @Nullable String str6, @Nullable Boolean bool, @Nullable Boolean bool2) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            this.id = id2;
            this.type = usersUserType;
            this.sex = baseSex;
            this.screenName = str;
            this.photo50 = str2;
            this.photo100 = str3;
            this.onlineInfo = usersOnlineInfo;
            this.online = baseBoolInt;
            this.onlineMobile = baseBoolInt2;
            this.onlineApp = num;
            this.verified = baseBoolInt3;
            this.trending = baseBoolInt4;
            this.friendStatus = friendsFriendStatusStatus;
            this.mutual = friendsRequestsMutual;
            this.deactivated = str4;
            this.firstName = str5;
            this.hidden = num2;
            this.lastName = str6;
            this.canAccessClosed = bool;
            this.isClosed = bool2;
        }
    }

    public /* synthetic */ UsersSubscriptionsItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UsersSubscriptionsItem() {
    }
}
