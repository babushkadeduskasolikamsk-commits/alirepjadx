package com.p130vk.sdk.api.newsfeed.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.AbstractC12373i;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.annotations.SerializedName;
import com.p117my.tracker.ads.AdFormat;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.aliexpress.dto.AliexpressBlockPanel;
import com.p130vk.sdk.api.aliexpress.dto.AliexpressCarouselItem;
import com.p130vk.sdk.api.aliexpress.dto.AliexpressPromoCard;
import com.p130vk.sdk.api.aliexpress.dto.AliexpressSocialFooter;
import com.p130vk.sdk.api.apps.dto.AppsApp;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseCommentsInfo;
import com.p130vk.sdk.api.base.dto.BaseImage;
import com.p130vk.sdk.api.base.dto.BaseLikesInfo;
import com.p130vk.sdk.api.base.dto.BaseLinkButton;
import com.p130vk.sdk.api.base.dto.BaseRepostsInfo;
import com.p130vk.sdk.api.classifieds.dto.ClassifiedsWorkiCarouselItem;
import com.p130vk.sdk.api.classifieds.dto.ClassifiedsYoulaCarouselBlockGroup;
import com.p130vk.sdk.api.classifieds.dto.ClassifiedsYoulaGroupsBlock;
import com.p130vk.sdk.api.classifieds.dto.ClassifiedsYoulaItemExtended;
import com.p130vk.sdk.api.discover.dto.DiscoverCarouselButton;
import com.p130vk.sdk.api.discover.dto.DiscoverCarouselItem;
import com.p130vk.sdk.api.discover.dto.DiscoverCarouselObjectsType;
import com.p130vk.sdk.api.groups.dto.GroupsSuggestion;
import com.p130vk.sdk.api.messages.dto.MessagesChatSuggestion;
import com.p130vk.sdk.api.photos.dto.PhotosTagsSuggestionItem;
import com.p130vk.sdk.api.photos.dto.PhotosTagsSuggestionItemEndCard;
import com.p130vk.sdk.api.stories.dto.StoriesStory;
import com.p130vk.sdk.api.textlives.dto.TextlivesTextliveTextpostBlock;
import com.p130vk.sdk.api.video.dto.VideoVideo;
import com.p130vk.sdk.api.video.dto.VideoVideoFull;
import com.p130vk.sdk.api.wall.dto.WallGeo;
import com.p130vk.sdk.api.wall.dto.WallPostCopyright;
import com.p130vk.sdk.api.wall.dto.WallPostSource;
import com.p130vk.sdk.api.wall.dto.WallPostType;
import com.p130vk.sdk.api.wall.dto.WallViews;
import com.p130vk.sdk.api.wall.dto.WallWallpostAttachment;
import com.p130vk.sdk.api.wall.dto.WallWallpostDonut;
import com.p130vk.sdk.api.wall.dto.WallWallpostFull;
import com.taobao.mtop.wvplugin.ANetBridge;
import io.appmetrica.analytics.impl.C15856P2;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001b\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u001a\u001e\u001f !\"#$%&'()*+,-./01234567¨\u00068"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "", "()V", "Deserializer", "NewsfeedItemAliexpressCarouselBlock", "NewsfeedItemAnimatedBlock", "NewsfeedItemAppsCarousel", "NewsfeedItemAudio", "NewsfeedItemClipsBlock", "NewsfeedItemDigest", "NewsfeedItemExpertCardWidget", "NewsfeedItemFeedbackPoll", "NewsfeedItemFriend", "NewsfeedItemPhoto", "NewsfeedItemPhotoTag", "NewsfeedItemPromoButton", "NewsfeedItemRecognizeBlock", "NewsfeedItemRecommendedAppBlock", "NewsfeedItemRecommendedChatsBlock", "NewsfeedItemRecommendedGroupsBlock", "NewsfeedItemStoriesBlock", "NewsfeedItemTextliveBlock", "NewsfeedItemTopic", "NewsfeedItemVideo", "NewsfeedItemVideoPostcardBlock", "NewsfeedItemVideosForYouBlock", "NewsfeedItemWallpost", "NewsfeedItemWorkiCarouselBlock", "NewsfeedItemYoulaCarouselBlock", "NewsfeedItemYoulaGroupsBlock", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPhoto;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPhotoTag;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemFriend;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAudio;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideo;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemTopic;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemDigest;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPromoButton;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemStoriesBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemFeedbackPoll;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAnimatedBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemClipsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecommendedGroupsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecognizeBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAppsCarousel;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemTextliveBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaCarouselBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecommendedAppBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemExpertCardWidget;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWorkiCarouselBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideosForYouBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaGroupsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideoPostcardBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecommendedChatsBlock;", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public abstract class NewsfeedNewsfeedItem {

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$Deserializer;", "Lcom/google/gson/h;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "<init>", "()V", "Lcom/google/gson/i;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/g;", "context", "deserialize", "(Lcom/google/gson/i;Ljava/lang/reflect/Type;Lcom/google/gson/g;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final class Deserializer implements InterfaceC12372h {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        @Override // com.google.gson.InterfaceC12372h
        @NotNull
        public NewsfeedNewsfeedItem deserialize(@NotNull AbstractC12373i json, @Nullable Type typeOfT, @NotNull InterfaceC12367g context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(context, "context");
            String strMo44626k = json.m44643d().m44848t("type").mo44626k();
            if (strMo44626k != null) {
                switch (strMo44626k.hashCode()) {
                    case -2002177155:
                        if (strMo44626k.equals("wall_photo")) {
                            Object objMo44629a = context.mo44629a(json, NewsfeedItemPhoto.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a, "context.deserialize(json…eedItemPhoto::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a;
                        }
                        break;
                    case -1331913276:
                        if (strMo44626k.equals("digest")) {
                            Object objMo44629a2 = context.mo44629a(json, NewsfeedItemDigest.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a2, "context.deserialize(json…edItemDigest::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a2;
                        }
                        break;
                    case -1266283874:
                        if (strMo44626k.equals("friend")) {
                            Object objMo44629a3 = context.mo44629a(json, NewsfeedItemFriend.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a3, "context.deserialize(json…edItemFriend::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a3;
                        }
                        break;
                    case -847657971:
                        if (strMo44626k.equals("photo_tag")) {
                            Object objMo44629a4 = context.mo44629a(json, NewsfeedItemPhotoTag.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a4, "context.deserialize(json…ItemPhotoTag::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a4;
                        }
                        break;
                    case 3446944:
                        if (strMo44626k.equals("post")) {
                            Object objMo44629a5 = context.mo44629a(json, NewsfeedItemWallpost.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a5, "context.deserialize(json…ItemWallpost::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a5;
                        }
                        break;
                    case 93166550:
                        if (strMo44626k.equals("audio")) {
                            Object objMo44629a6 = context.mo44629a(json, NewsfeedItemAudio.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a6, "context.deserialize(json…eedItemAudio::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a6;
                        }
                        break;
                    case 106642994:
                        if (strMo44626k.equals("photo")) {
                            Object objMo44629a7 = context.mo44629a(json, NewsfeedItemPhoto.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a7, "context.deserialize(json…eedItemPhoto::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a7;
                        }
                        break;
                    case 110546223:
                        if (strMo44626k.equals("topic")) {
                            Object objMo44629a8 = context.mo44629a(json, NewsfeedItemTopic.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a8, "context.deserialize(json…eedItemTopic::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a8;
                        }
                        break;
                    case 112202875:
                        if (strMo44626k.equals("video")) {
                            Object objMo44629a9 = context.mo44629a(json, NewsfeedItemVideo.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a9, "context.deserialize(json…eedItemVideo::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a9;
                        }
                        break;
                    case 310369378:
                        if (strMo44626k.equals("promo_button")) {
                            Object objMo44629a10 = context.mo44629a(json, NewsfeedItemPromoButton.class);
                            Intrinsics.checkNotNullExpressionValue(objMo44629a10, "context.deserialize(json…mPromoButton::class.java)");
                            return (NewsfeedNewsfeedItem) objMo44629a10;
                        }
                        break;
                }
            }
            throw new IllegalStateException("no mapping for the type:" + strMo44626k);
        }
    }

    @Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001=B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0090\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u0015\u0010\u001eR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b)\u0010\u001e¨\u0006>"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock$Type;", "blockTitle", "", "trackCode", "goodsCarouselViewType", "blockPanel", "Lcom/vk/sdk/api/aliexpress/dto/AliexpressBlockPanel;", "promoCard", "Lcom/vk/sdk/api/aliexpress/dto/AliexpressPromoCard;", "items", "", "Lcom/vk/sdk/api/aliexpress/dto/AliexpressCarouselItem;", "moreButton", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "footer", "Lcom/vk/sdk/api/aliexpress/dto/AliexpressSocialFooter;", "useOnelineProductTitle", "", "isAsync", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/aliexpress/dto/AliexpressBlockPanel;Lcom/vk/sdk/api/aliexpress/dto/AliexpressPromoCard;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/aliexpress/dto/AliexpressSocialFooter;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getBlockPanel", "()Lcom/vk/sdk/api/aliexpress/dto/AliexpressBlockPanel;", "getBlockTitle", "()Ljava/lang/String;", "getFooter", "()Lcom/vk/sdk/api/aliexpress/dto/AliexpressSocialFooter;", "getGoodsCarouselViewType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItems", "()Ljava/util/List;", "getMoreButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getPromoCard", "()Lcom/vk/sdk/api/aliexpress/dto/AliexpressPromoCard;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock$Type;", "getUseOnelineProductTitle", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/aliexpress/dto/AliexpressBlockPanel;Lcom/vk/sdk/api/aliexpress/dto/AliexpressPromoCard;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/aliexpress/dto/AliexpressSocialFooter;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock;", "equals", "other", "", "hashCode", "", "toString", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemAliexpressCarouselBlock extends NewsfeedNewsfeedItem {

        @SerializedName("block_panel")
        @Nullable
        private final AliexpressBlockPanel blockPanel;

        @SerializedName("block_title")
        @NotNull
        private final String blockTitle;

        @SerializedName("footer")
        @Nullable
        private final AliexpressSocialFooter footer;

        @SerializedName("goods_carousel_view_type")
        @NotNull
        private final String goodsCarouselViewType;

        @SerializedName("is_async")
        @Nullable
        private final Boolean isAsync;

        @SerializedName("items")
        @Nullable
        private final List<AliexpressCarouselItem> items;

        @SerializedName("more_button")
        @Nullable
        private final BaseLinkButton moreButton;

        @SerializedName("promo_card")
        @Nullable
        private final AliexpressPromoCard promoCard;

        @SerializedName("track_code")
        @NotNull
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final Type type;

        @SerializedName("use_oneline_product_title")
        @Nullable
        private final Boolean useOnelineProductTitle;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAliexpressCarouselBlock$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ALIEXPRESS_CAROUSEL", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Type {
            ALIEXPRESS_CAROUSEL("aliexpress_carousel");


            @NotNull
            private final String value;

            Type(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemAliexpressCarouselBlock(Type type, String str, String str2, String str3, AliexpressBlockPanel aliexpressBlockPanel, AliexpressPromoCard aliexpressPromoCard, List list, BaseLinkButton baseLinkButton, AliexpressSocialFooter aliexpressSocialFooter, Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(type, str, str2, str3, (i11 & 16) != 0 ? null : aliexpressBlockPanel, (i11 & 32) != 0 ? null : aliexpressPromoCard, (i11 & 64) != 0 ? null : list, (i11 & 128) != 0 ? null : baseLinkButton, (i11 & 256) != 0 ? null : aliexpressSocialFooter, (i11 & 512) != 0 ? null : bool, (i11 & 1024) != 0 ? null : bool2);
        }

        public static /* synthetic */ NewsfeedItemAliexpressCarouselBlock copy$default(NewsfeedItemAliexpressCarouselBlock newsfeedItemAliexpressCarouselBlock, Type type, String str, String str2, String str3, AliexpressBlockPanel aliexpressBlockPanel, AliexpressPromoCard aliexpressPromoCard, List list, BaseLinkButton baseLinkButton, AliexpressSocialFooter aliexpressSocialFooter, Boolean bool, Boolean bool2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                type = newsfeedItemAliexpressCarouselBlock.type;
            }
            if ((i11 & 2) != 0) {
                str = newsfeedItemAliexpressCarouselBlock.blockTitle;
            }
            if ((i11 & 4) != 0) {
                str2 = newsfeedItemAliexpressCarouselBlock.trackCode;
            }
            if ((i11 & 8) != 0) {
                str3 = newsfeedItemAliexpressCarouselBlock.goodsCarouselViewType;
            }
            if ((i11 & 16) != 0) {
                aliexpressBlockPanel = newsfeedItemAliexpressCarouselBlock.blockPanel;
            }
            if ((i11 & 32) != 0) {
                aliexpressPromoCard = newsfeedItemAliexpressCarouselBlock.promoCard;
            }
            if ((i11 & 64) != 0) {
                list = newsfeedItemAliexpressCarouselBlock.items;
            }
            if ((i11 & 128) != 0) {
                baseLinkButton = newsfeedItemAliexpressCarouselBlock.moreButton;
            }
            if ((i11 & 256) != 0) {
                aliexpressSocialFooter = newsfeedItemAliexpressCarouselBlock.footer;
            }
            if ((i11 & 512) != 0) {
                bool = newsfeedItemAliexpressCarouselBlock.useOnelineProductTitle;
            }
            if ((i11 & 1024) != 0) {
                bool2 = newsfeedItemAliexpressCarouselBlock.isAsync;
            }
            Boolean bool3 = bool;
            Boolean bool4 = bool2;
            BaseLinkButton baseLinkButton2 = baseLinkButton;
            AliexpressSocialFooter aliexpressSocialFooter2 = aliexpressSocialFooter;
            AliexpressPromoCard aliexpressPromoCard2 = aliexpressPromoCard;
            List list2 = list;
            AliexpressBlockPanel aliexpressBlockPanel2 = aliexpressBlockPanel;
            String str4 = str2;
            return newsfeedItemAliexpressCarouselBlock.copy(type, str, str4, str3, aliexpressBlockPanel2, aliexpressPromoCard2, list2, baseLinkButton2, aliexpressSocialFooter2, bool3, bool4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final Boolean getUseOnelineProductTitle() {
            return this.useOnelineProductTitle;
        }

        @Nullable
        /* renamed from: component11, reason: from getter */
        public final Boolean getIsAsync() {
            return this.isAsync;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getBlockTitle() {
            return this.blockTitle;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getGoodsCarouselViewType() {
            return this.goodsCarouselViewType;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final AliexpressBlockPanel getBlockPanel() {
            return this.blockPanel;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final AliexpressPromoCard getPromoCard() {
            return this.promoCard;
        }

        @Nullable
        public final List<AliexpressCarouselItem> component7() {
            return this.items;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final BaseLinkButton getMoreButton() {
            return this.moreButton;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final AliexpressSocialFooter getFooter() {
            return this.footer;
        }

        @NotNull
        public final NewsfeedItemAliexpressCarouselBlock copy(@NotNull Type type, @NotNull String blockTitle, @NotNull String trackCode, @NotNull String goodsCarouselViewType, @Nullable AliexpressBlockPanel blockPanel, @Nullable AliexpressPromoCard promoCard, @Nullable List<AliexpressCarouselItem> items, @Nullable BaseLinkButton moreButton, @Nullable AliexpressSocialFooter footer, @Nullable Boolean useOnelineProductTitle, @Nullable Boolean isAsync) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(blockTitle, "blockTitle");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            Intrinsics.checkNotNullParameter(goodsCarouselViewType, "goodsCarouselViewType");
            return new NewsfeedItemAliexpressCarouselBlock(type, blockTitle, trackCode, goodsCarouselViewType, blockPanel, promoCard, items, moreButton, footer, useOnelineProductTitle, isAsync);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemAliexpressCarouselBlock)) {
                return false;
            }
            NewsfeedItemAliexpressCarouselBlock newsfeedItemAliexpressCarouselBlock = (NewsfeedItemAliexpressCarouselBlock) other;
            return this.type == newsfeedItemAliexpressCarouselBlock.type && Intrinsics.areEqual(this.blockTitle, newsfeedItemAliexpressCarouselBlock.blockTitle) && Intrinsics.areEqual(this.trackCode, newsfeedItemAliexpressCarouselBlock.trackCode) && Intrinsics.areEqual(this.goodsCarouselViewType, newsfeedItemAliexpressCarouselBlock.goodsCarouselViewType) && Intrinsics.areEqual(this.blockPanel, newsfeedItemAliexpressCarouselBlock.blockPanel) && Intrinsics.areEqual(this.promoCard, newsfeedItemAliexpressCarouselBlock.promoCard) && Intrinsics.areEqual(this.items, newsfeedItemAliexpressCarouselBlock.items) && Intrinsics.areEqual(this.moreButton, newsfeedItemAliexpressCarouselBlock.moreButton) && Intrinsics.areEqual(this.footer, newsfeedItemAliexpressCarouselBlock.footer) && Intrinsics.areEqual(this.useOnelineProductTitle, newsfeedItemAliexpressCarouselBlock.useOnelineProductTitle) && Intrinsics.areEqual(this.isAsync, newsfeedItemAliexpressCarouselBlock.isAsync);
        }

        @Nullable
        public final AliexpressBlockPanel getBlockPanel() {
            return this.blockPanel;
        }

        @NotNull
        public final String getBlockTitle() {
            return this.blockTitle;
        }

        @Nullable
        public final AliexpressSocialFooter getFooter() {
            return this.footer;
        }

        @NotNull
        public final String getGoodsCarouselViewType() {
            return this.goodsCarouselViewType;
        }

        @Nullable
        public final List<AliexpressCarouselItem> getItems() {
            return this.items;
        }

        @Nullable
        public final BaseLinkButton getMoreButton() {
            return this.moreButton;
        }

        @Nullable
        public final AliexpressPromoCard getPromoCard() {
            return this.promoCard;
        }

        @NotNull
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @Nullable
        public final Boolean getUseOnelineProductTitle() {
            return this.useOnelineProductTitle;
        }

        public int hashCode() {
            int iHashCode = ((((((this.type.hashCode() * 31) + this.blockTitle.hashCode()) * 31) + this.trackCode.hashCode()) * 31) + this.goodsCarouselViewType.hashCode()) * 31;
            AliexpressBlockPanel aliexpressBlockPanel = this.blockPanel;
            int iHashCode2 = (iHashCode + (aliexpressBlockPanel == null ? 0 : aliexpressBlockPanel.hashCode())) * 31;
            AliexpressPromoCard aliexpressPromoCard = this.promoCard;
            int iHashCode3 = (iHashCode2 + (aliexpressPromoCard == null ? 0 : aliexpressPromoCard.hashCode())) * 31;
            List<AliexpressCarouselItem> list = this.items;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            BaseLinkButton baseLinkButton = this.moreButton;
            int iHashCode5 = (iHashCode4 + (baseLinkButton == null ? 0 : baseLinkButton.hashCode())) * 31;
            AliexpressSocialFooter aliexpressSocialFooter = this.footer;
            int iHashCode6 = (iHashCode5 + (aliexpressSocialFooter == null ? 0 : aliexpressSocialFooter.hashCode())) * 31;
            Boolean bool = this.useOnelineProductTitle;
            int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isAsync;
            return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
        }

        @Nullable
        public final Boolean isAsync() {
            return this.isAsync;
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemAliexpressCarouselBlock(type=" + this.type + ", blockTitle=" + this.blockTitle + ", trackCode=" + this.trackCode + ", goodsCarouselViewType=" + this.goodsCarouselViewType + ", blockPanel=" + this.blockPanel + ", promoCard=" + this.promoCard + ", items=" + this.items + ", moreButton=" + this.moreButton + ", footer=" + this.footer + ", useOnelineProductTitle=" + this.useOnelineProductTitle + ", isAsync=" + this.isAsync + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemAliexpressCarouselBlock(@NotNull Type type, @NotNull String blockTitle, @NotNull String trackCode, @NotNull String goodsCarouselViewType, @Nullable AliexpressBlockPanel aliexpressBlockPanel, @Nullable AliexpressPromoCard aliexpressPromoCard, @Nullable List<AliexpressCarouselItem> list, @Nullable BaseLinkButton baseLinkButton, @Nullable AliexpressSocialFooter aliexpressSocialFooter, @Nullable Boolean bool, @Nullable Boolean bool2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(blockTitle, "blockTitle");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            Intrinsics.checkNotNullParameter(goodsCarouselViewType, "goodsCarouselViewType");
            this.type = type;
            this.blockTitle = blockTitle;
            this.trackCode = trackCode;
            this.goodsCarouselViewType = goodsCarouselViewType;
            this.blockPanel = aliexpressBlockPanel;
            this.promoCard = aliexpressPromoCard;
            this.items = list;
            this.moreButton = baseLinkButton;
            this.footer = aliexpressSocialFooter;
            this.useOnelineProductTitle = bool;
            this.isAsync = bool2;
        }
    }

    @Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u00016Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J{\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020\u0007HÖ\u0001J\t\u00105\u001a\u00020\tHÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAnimatedBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "blockId", "", "text", "animation", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAnimatedBlockAnimation;", "trackCode", "decoration", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAnimatedBlock$Decoration;", "subtitle", "button", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAnimatedBlockAnimation;Ljava/lang/String;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAnimatedBlock$Decoration;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;)V", "getAnimation", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAnimatedBlockAnimation;", "getBlockId", "()Ljava/lang/String;", "getButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getDate", "()I", "getDecoration", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAnimatedBlock$Decoration;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getSubtitle", "getText", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "Decoration", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemAnimatedBlock extends NewsfeedNewsfeedItem {

        @SerializedName("animation")
        @Nullable
        private final NewsfeedItemAnimatedBlockAnimation animation;

        @SerializedName("block_id")
        @Nullable
        private final String blockId;

        @SerializedName("button")
        @Nullable
        private final BaseLinkButton button;

        @SerializedName("date")
        private final int date;

        @SerializedName("decoration")
        @Nullable
        private final Decoration decoration;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("subtitle")
        @Nullable
        private final String subtitle;

        @SerializedName("text")
        @Nullable
        private final String text;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAnimatedBlock$Decoration;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "BACKGROUND", "CARD", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Decoration {
            NONE("none"),
            BACKGROUND(C15856P2.f46649g),
            CARD("card");


            @NotNull
            private final String value;

            Decoration(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemAnimatedBlock(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, NewsfeedItemAnimatedBlockAnimation newsfeedItemAnimatedBlockAnimation, String str3, Decoration decoration, String str4, BaseLinkButton baseLinkButton, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : newsfeedItemAnimatedBlockAnimation, (i12 & 64) != 0 ? null : str3, (i12 & 128) != 0 ? null : decoration, (i12 & 256) != 0 ? null : str4, (i12 & 512) != 0 ? null : baseLinkButton);
        }

        public static /* synthetic */ NewsfeedItemAnimatedBlock copy$default(NewsfeedItemAnimatedBlock newsfeedItemAnimatedBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, NewsfeedItemAnimatedBlockAnimation newsfeedItemAnimatedBlockAnimation, String str3, Decoration decoration, String str4, BaseLinkButton baseLinkButton, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemAnimatedBlock.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemAnimatedBlock.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemAnimatedBlock.date;
            }
            if ((i12 & 8) != 0) {
                str = newsfeedItemAnimatedBlock.blockId;
            }
            if ((i12 & 16) != 0) {
                str2 = newsfeedItemAnimatedBlock.text;
            }
            if ((i12 & 32) != 0) {
                newsfeedItemAnimatedBlockAnimation = newsfeedItemAnimatedBlock.animation;
            }
            if ((i12 & 64) != 0) {
                str3 = newsfeedItemAnimatedBlock.trackCode;
            }
            if ((i12 & 128) != 0) {
                decoration = newsfeedItemAnimatedBlock.decoration;
            }
            if ((i12 & 256) != 0) {
                str4 = newsfeedItemAnimatedBlock.subtitle;
            }
            if ((i12 & 512) != 0) {
                baseLinkButton = newsfeedItemAnimatedBlock.button;
            }
            String str5 = str4;
            BaseLinkButton baseLinkButton2 = baseLinkButton;
            String str6 = str3;
            Decoration decoration2 = decoration;
            String str7 = str2;
            NewsfeedItemAnimatedBlockAnimation newsfeedItemAnimatedBlockAnimation2 = newsfeedItemAnimatedBlockAnimation;
            return newsfeedItemAnimatedBlock.copy(newsfeedNewsfeedItemType, userId, i11, str, str7, newsfeedItemAnimatedBlockAnimation2, str6, decoration2, str5, baseLinkButton2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final BaseLinkButton getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getBlockId() {
            return this.blockId;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final NewsfeedItemAnimatedBlockAnimation getAnimation() {
            return this.animation;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final Decoration getDecoration() {
            return this.decoration;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final NewsfeedItemAnimatedBlock copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String blockId, @Nullable String text, @Nullable NewsfeedItemAnimatedBlockAnimation animation, @Nullable String trackCode, @Nullable Decoration decoration, @Nullable String subtitle, @Nullable BaseLinkButton button) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemAnimatedBlock(type, sourceId, date, blockId, text, animation, trackCode, decoration, subtitle, button);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemAnimatedBlock)) {
                return false;
            }
            NewsfeedItemAnimatedBlock newsfeedItemAnimatedBlock = (NewsfeedItemAnimatedBlock) other;
            return this.type == newsfeedItemAnimatedBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemAnimatedBlock.sourceId) && this.date == newsfeedItemAnimatedBlock.date && Intrinsics.areEqual(this.blockId, newsfeedItemAnimatedBlock.blockId) && Intrinsics.areEqual(this.text, newsfeedItemAnimatedBlock.text) && Intrinsics.areEqual(this.animation, newsfeedItemAnimatedBlock.animation) && Intrinsics.areEqual(this.trackCode, newsfeedItemAnimatedBlock.trackCode) && this.decoration == newsfeedItemAnimatedBlock.decoration && Intrinsics.areEqual(this.subtitle, newsfeedItemAnimatedBlock.subtitle) && Intrinsics.areEqual(this.button, newsfeedItemAnimatedBlock.button);
        }

        @Nullable
        public final NewsfeedItemAnimatedBlockAnimation getAnimation() {
            return this.animation;
        }

        @Nullable
        public final String getBlockId() {
            return this.blockId;
        }

        @Nullable
        public final BaseLinkButton getButton() {
            return this.button;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final Decoration getDecoration() {
            return this.decoration;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.blockId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.text;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            NewsfeedItemAnimatedBlockAnimation newsfeedItemAnimatedBlockAnimation = this.animation;
            int iHashCode4 = (iHashCode3 + (newsfeedItemAnimatedBlockAnimation == null ? 0 : newsfeedItemAnimatedBlockAnimation.hashCode())) * 31;
            String str3 = this.trackCode;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Decoration decoration = this.decoration;
            int iHashCode6 = (iHashCode5 + (decoration == null ? 0 : decoration.hashCode())) * 31;
            String str4 = this.subtitle;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            BaseLinkButton baseLinkButton = this.button;
            return iHashCode7 + (baseLinkButton != null ? baseLinkButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemAnimatedBlock(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", blockId=" + this.blockId + ", text=" + this.text + ", animation=" + this.animation + ", trackCode=" + this.trackCode + ", decoration=" + this.decoration + ", subtitle=" + this.subtitle + ", button=" + this.button + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemAnimatedBlock(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable String str2, @Nullable NewsfeedItemAnimatedBlockAnimation newsfeedItemAnimatedBlockAnimation, @Nullable String str3, @Nullable Decoration decoration, @Nullable String str4, @Nullable BaseLinkButton baseLinkButton) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.blockId = str;
            this.text = str2;
            this.animation = newsfeedItemAnimatedBlockAnimation;
            this.trackCode = str3;
            this.decoration = decoration;
            this.subtitle = str4;
            this.button = baseLinkButton;
        }
    }

    @Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003Ju\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\u000eHÖ\u0001J\t\u00104\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAppsCarousel;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "button", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;", "items", "", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselItem;", ShareConstants.SHARE_TITLE, "", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "objects", "Lcom/vk/sdk/api/apps/dto/AppsApp;", "objectsType", "Lcom/vk/sdk/api/discover/dto/DiscoverCarouselObjectsType;", "trackCode", "(Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;Ljava/util/List;Ljava/lang/String;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/util/List;Lcom/vk/sdk/api/discover/dto/DiscoverCarouselObjectsType;Ljava/lang/String;)V", "getButton", "()Lcom/vk/sdk/api/discover/dto/DiscoverCarouselButton;", "getDate", "()I", "getItems", "()Ljava/util/List;", "getObjects", "getObjectsType", "()Lcom/vk/sdk/api/discover/dto/DiscoverCarouselObjectsType;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "()Ljava/lang/String;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemAppsCarousel extends NewsfeedNewsfeedItem {

        @SerializedName("button")
        @NotNull
        private final DiscoverCarouselButton button;

        @SerializedName("date")
        private final int date;

        @SerializedName("items")
        @NotNull
        private final List<DiscoverCarouselItem> items;

        @SerializedName("objects")
        @Nullable
        private final List<AppsApp> objects;

        @SerializedName("objects_type")
        @Nullable
        private final DiscoverCarouselObjectsType objectsType;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @NotNull
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemAppsCarousel(DiscoverCarouselButton discoverCarouselButton, List list, String str, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, List list2, DiscoverCarouselObjectsType discoverCarouselObjectsType, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(discoverCarouselButton, list, str, newsfeedNewsfeedItemType, userId, i11, (i12 & 64) != 0 ? null : list2, (i12 & 128) != 0 ? null : discoverCarouselObjectsType, (i12 & 256) != 0 ? null : str2);
        }

        public static /* synthetic */ NewsfeedItemAppsCarousel copy$default(NewsfeedItemAppsCarousel newsfeedItemAppsCarousel, DiscoverCarouselButton discoverCarouselButton, List list, String str, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, List list2, DiscoverCarouselObjectsType discoverCarouselObjectsType, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                discoverCarouselButton = newsfeedItemAppsCarousel.button;
            }
            if ((i12 & 2) != 0) {
                list = newsfeedItemAppsCarousel.items;
            }
            if ((i12 & 4) != 0) {
                str = newsfeedItemAppsCarousel.title;
            }
            if ((i12 & 8) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemAppsCarousel.type;
            }
            if ((i12 & 16) != 0) {
                userId = newsfeedItemAppsCarousel.sourceId;
            }
            if ((i12 & 32) != 0) {
                i11 = newsfeedItemAppsCarousel.date;
            }
            if ((i12 & 64) != 0) {
                list2 = newsfeedItemAppsCarousel.objects;
            }
            if ((i12 & 128) != 0) {
                discoverCarouselObjectsType = newsfeedItemAppsCarousel.objectsType;
            }
            if ((i12 & 256) != 0) {
                str2 = newsfeedItemAppsCarousel.trackCode;
            }
            DiscoverCarouselObjectsType discoverCarouselObjectsType2 = discoverCarouselObjectsType;
            String str3 = str2;
            int i13 = i11;
            List list3 = list2;
            UserId userId2 = userId;
            String str4 = str;
            return newsfeedItemAppsCarousel.copy(discoverCarouselButton, list, str4, newsfeedNewsfeedItemType, userId2, i13, list3, discoverCarouselObjectsType2, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DiscoverCarouselButton getButton() {
            return this.button;
        }

        @NotNull
        public final List<DiscoverCarouselItem> component2() {
            return this.items;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component6, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final List<AppsApp> component7() {
            return this.objects;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final DiscoverCarouselObjectsType getObjectsType() {
            return this.objectsType;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedItemAppsCarousel copy(@NotNull DiscoverCarouselButton button, @NotNull List<DiscoverCarouselItem> items, @NotNull String title, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable List<AppsApp> objects, @Nullable DiscoverCarouselObjectsType objectsType, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemAppsCarousel(button, items, title, type, sourceId, date, objects, objectsType, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemAppsCarousel)) {
                return false;
            }
            NewsfeedItemAppsCarousel newsfeedItemAppsCarousel = (NewsfeedItemAppsCarousel) other;
            return Intrinsics.areEqual(this.button, newsfeedItemAppsCarousel.button) && Intrinsics.areEqual(this.items, newsfeedItemAppsCarousel.items) && Intrinsics.areEqual(this.title, newsfeedItemAppsCarousel.title) && this.type == newsfeedItemAppsCarousel.type && Intrinsics.areEqual(this.sourceId, newsfeedItemAppsCarousel.sourceId) && this.date == newsfeedItemAppsCarousel.date && Intrinsics.areEqual(this.objects, newsfeedItemAppsCarousel.objects) && this.objectsType == newsfeedItemAppsCarousel.objectsType && Intrinsics.areEqual(this.trackCode, newsfeedItemAppsCarousel.trackCode);
        }

        @NotNull
        public final DiscoverCarouselButton getButton() {
            return this.button;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final List<DiscoverCarouselItem> getItems() {
            return this.items;
        }

        @Nullable
        public final List<AppsApp> getObjects() {
            return this.objects;
        }

        @Nullable
        public final DiscoverCarouselObjectsType getObjectsType() {
            return this.objectsType;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.button.hashCode() * 31) + this.items.hashCode()) * 31) + this.title.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            List<AppsApp> list = this.objects;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            DiscoverCarouselObjectsType discoverCarouselObjectsType = this.objectsType;
            int iHashCode3 = (iHashCode2 + (discoverCarouselObjectsType == null ? 0 : discoverCarouselObjectsType.hashCode())) * 31;
            String str = this.trackCode;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemAppsCarousel(button=" + this.button + ", items=" + this.items + ", title=" + this.title + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", objects=" + this.objects + ", objectsType=" + this.objectsType + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemAppsCarousel(@NotNull DiscoverCarouselButton button, @NotNull List<DiscoverCarouselItem> items, @NotNull String title, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable List<AppsApp> list, @Nullable DiscoverCarouselObjectsType discoverCarouselObjectsType, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.button = button;
            this.items = items;
            this.title = title;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.objects = list;
            this.objectsType = discoverCarouselObjectsType;
            this.trackCode = str;
        }
    }

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011JD\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAudio;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "audio", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAudioAudio;", "postId", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAudioAudio;Ljava/lang/Integer;)V", "getAudio", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAudioAudio;", "getDate", "()I", "getPostId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemAudioAudio;Ljava/lang/Integer;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemAudio;", "equals", "", "other", "", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemAudio extends NewsfeedNewsfeedItem {

        @SerializedName("audio")
        @Nullable
        private final NewsfeedItemAudioAudio audio;

        @SerializedName("date")
        private final int date;

        @SerializedName("post_id")
        @Nullable
        private final Integer postId;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemAudio(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemAudioAudio newsfeedItemAudioAudio, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : newsfeedItemAudioAudio, (i12 & 16) != 0 ? null : num);
        }

        public static /* synthetic */ NewsfeedItemAudio copy$default(NewsfeedItemAudio newsfeedItemAudio, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemAudioAudio newsfeedItemAudioAudio, Integer num, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemAudio.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemAudio.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemAudio.date;
            }
            if ((i12 & 8) != 0) {
                newsfeedItemAudioAudio = newsfeedItemAudio.audio;
            }
            if ((i12 & 16) != 0) {
                num = newsfeedItemAudio.postId;
            }
            Integer num2 = num;
            int i13 = i11;
            return newsfeedItemAudio.copy(newsfeedNewsfeedItemType, userId, i13, newsfeedItemAudioAudio, num2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final NewsfeedItemAudioAudio getAudio() {
            return this.audio;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Integer getPostId() {
            return this.postId;
        }

        @NotNull
        public final NewsfeedItemAudio copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable NewsfeedItemAudioAudio audio, @Nullable Integer postId) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemAudio(type, sourceId, date, audio, postId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemAudio)) {
                return false;
            }
            NewsfeedItemAudio newsfeedItemAudio = (NewsfeedItemAudio) other;
            return this.type == newsfeedItemAudio.type && Intrinsics.areEqual(this.sourceId, newsfeedItemAudio.sourceId) && this.date == newsfeedItemAudio.date && Intrinsics.areEqual(this.audio, newsfeedItemAudio.audio) && Intrinsics.areEqual(this.postId, newsfeedItemAudio.postId);
        }

        @Nullable
        public final NewsfeedItemAudioAudio getAudio() {
            return this.audio;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final Integer getPostId() {
            return this.postId;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            NewsfeedItemAudioAudio newsfeedItemAudioAudio = this.audio;
            int iHashCode2 = (iHashCode + (newsfeedItemAudioAudio == null ? 0 : newsfeedItemAudioAudio.hashCode())) * 31;
            Integer num = this.postId;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemAudio(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", audio=" + this.audio + ", postId=" + this.postId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemAudio(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable NewsfeedItemAudioAudio newsfeedItemAudioAudio, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.audio = newsfeedItemAudioAudio;
            this.postId = num;
        }
    }

    @Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020\tHÖ\u0001R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemClipsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", ShareConstants.SHARE_TITLE, "", "trackCode", "items", "", "Lcom/vk/sdk/api/video/dto/VideoVideo;", "nextFrom", "button", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;)V", "getButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getDate", "()I", "getItems", "()Ljava/util/List;", "getNextFrom", "()Ljava/lang/String;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemClipsBlock extends NewsfeedNewsfeedItem {

        @SerializedName("button")
        @Nullable
        private final BaseLinkButton button;

        @SerializedName("date")
        private final int date;

        @SerializedName("items")
        @Nullable
        private final List<VideoVideo> items;

        @SerializedName("next_from")
        @Nullable
        private final String nextFrom;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @Nullable
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemClipsBlock(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, List list, String str3, BaseLinkButton baseLinkButton, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : list, (i12 & 64) != 0 ? null : str3, (i12 & 128) != 0 ? null : baseLinkButton);
        }

        public static /* synthetic */ NewsfeedItemClipsBlock copy$default(NewsfeedItemClipsBlock newsfeedItemClipsBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, List list, String str3, BaseLinkButton baseLinkButton, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemClipsBlock.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemClipsBlock.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemClipsBlock.date;
            }
            if ((i12 & 8) != 0) {
                str = newsfeedItemClipsBlock.title;
            }
            if ((i12 & 16) != 0) {
                str2 = newsfeedItemClipsBlock.trackCode;
            }
            if ((i12 & 32) != 0) {
                list = newsfeedItemClipsBlock.items;
            }
            if ((i12 & 64) != 0) {
                str3 = newsfeedItemClipsBlock.nextFrom;
            }
            if ((i12 & 128) != 0) {
                baseLinkButton = newsfeedItemClipsBlock.button;
            }
            String str4 = str3;
            BaseLinkButton baseLinkButton2 = baseLinkButton;
            String str5 = str2;
            List list2 = list;
            return newsfeedItemClipsBlock.copy(newsfeedNewsfeedItemType, userId, i11, str, str5, list2, str4, baseLinkButton2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        public final List<VideoVideo> component6() {
            return this.items;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final BaseLinkButton getButton() {
            return this.button;
        }

        @NotNull
        public final NewsfeedItemClipsBlock copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String title, @Nullable String trackCode, @Nullable List<VideoVideo> items, @Nullable String nextFrom, @Nullable BaseLinkButton button) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemClipsBlock(type, sourceId, date, title, trackCode, items, nextFrom, button);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemClipsBlock)) {
                return false;
            }
            NewsfeedItemClipsBlock newsfeedItemClipsBlock = (NewsfeedItemClipsBlock) other;
            return this.type == newsfeedItemClipsBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemClipsBlock.sourceId) && this.date == newsfeedItemClipsBlock.date && Intrinsics.areEqual(this.title, newsfeedItemClipsBlock.title) && Intrinsics.areEqual(this.trackCode, newsfeedItemClipsBlock.trackCode) && Intrinsics.areEqual(this.items, newsfeedItemClipsBlock.items) && Intrinsics.areEqual(this.nextFrom, newsfeedItemClipsBlock.nextFrom) && Intrinsics.areEqual(this.button, newsfeedItemClipsBlock.button);
        }

        @Nullable
        public final BaseLinkButton getButton() {
            return this.button;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final List<VideoVideo> getItems() {
            return this.items;
        }

        @Nullable
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.trackCode;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<VideoVideo> list = this.items;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            String str3 = this.nextFrom;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            BaseLinkButton baseLinkButton = this.button;
            return iHashCode5 + (baseLinkButton != null ? baseLinkButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemClipsBlock(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", title=" + this.title + ", trackCode=" + this.trackCode + ", items=" + this.items + ", nextFrom=" + this.nextFrom + ", button=" + this.button + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemClipsBlock(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable String str2, @Nullable List<VideoVideo> list, @Nullable String str3, @Nullable BaseLinkButton baseLinkButton) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.title = str;
            this.trackCode = str2;
            this.items = list;
            this.nextFrom = str3;
            this.button = baseLinkButton;
        }
    }

    @Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u00019B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0087\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0007HÖ\u0001J\t\u00108\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006:"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemDigest;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "feedId", "", "items", "", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestItem;", "mainPostIds", "template", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemDigest$Template;", ANetBridge.KEY_HEADER, "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestHeader;", "footer", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestFooter;", "trackCode", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemDigest$Template;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestHeader;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestFooter;Ljava/lang/String;)V", "getDate", "()I", "getFeedId", "()Ljava/lang/String;", "getFooter", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestFooter;", "getHeader", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemDigestHeader;", "getItems", "()Ljava/util/List;", "getMainPostIds", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTemplate", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemDigest$Template;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "Template", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemDigest extends NewsfeedNewsfeedItem {

        @SerializedName("date")
        private final int date;

        @SerializedName("feed_id")
        @Nullable
        private final String feedId;

        @SerializedName("footer")
        @Nullable
        private final NewsfeedItemDigestFooter footer;

        @SerializedName(ANetBridge.KEY_HEADER)
        @Nullable
        private final NewsfeedItemDigestHeader header;

        @SerializedName("items")
        @Nullable
        private final List<NewsfeedItemDigestItem> items;

        @SerializedName("main_post_ids")
        @Nullable
        private final List<String> mainPostIds;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("template")
        @Nullable
        private final Template template;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemDigest$Template;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LIST", "GRID", "SINGLE", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Template {
            LIST("list"),
            GRID("grid"),
            SINGLE("single");


            @NotNull
            private final String value;

            Template(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemDigest(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, List list, List list2, Template template, NewsfeedItemDigestHeader newsfeedItemDigestHeader, NewsfeedItemDigestFooter newsfeedItemDigestFooter, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : list, (i12 & 32) != 0 ? null : list2, (i12 & 64) != 0 ? null : template, (i12 & 128) != 0 ? null : newsfeedItemDigestHeader, (i12 & 256) != 0 ? null : newsfeedItemDigestFooter, (i12 & 512) != 0 ? null : str2);
        }

        public static /* synthetic */ NewsfeedItemDigest copy$default(NewsfeedItemDigest newsfeedItemDigest, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, List list, List list2, Template template, NewsfeedItemDigestHeader newsfeedItemDigestHeader, NewsfeedItemDigestFooter newsfeedItemDigestFooter, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemDigest.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemDigest.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemDigest.date;
            }
            if ((i12 & 8) != 0) {
                str = newsfeedItemDigest.feedId;
            }
            if ((i12 & 16) != 0) {
                list = newsfeedItemDigest.items;
            }
            if ((i12 & 32) != 0) {
                list2 = newsfeedItemDigest.mainPostIds;
            }
            if ((i12 & 64) != 0) {
                template = newsfeedItemDigest.template;
            }
            if ((i12 & 128) != 0) {
                newsfeedItemDigestHeader = newsfeedItemDigest.header;
            }
            if ((i12 & 256) != 0) {
                newsfeedItemDigestFooter = newsfeedItemDigest.footer;
            }
            if ((i12 & 512) != 0) {
                str2 = newsfeedItemDigest.trackCode;
            }
            NewsfeedItemDigestFooter newsfeedItemDigestFooter2 = newsfeedItemDigestFooter;
            String str3 = str2;
            Template template2 = template;
            NewsfeedItemDigestHeader newsfeedItemDigestHeader2 = newsfeedItemDigestHeader;
            List list3 = list;
            List list4 = list2;
            return newsfeedItemDigest.copy(newsfeedNewsfeedItemType, userId, i11, str, list3, list4, template2, newsfeedItemDigestHeader2, newsfeedItemDigestFooter2, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getFeedId() {
            return this.feedId;
        }

        @Nullable
        public final List<NewsfeedItemDigestItem> component5() {
            return this.items;
        }

        @Nullable
        public final List<String> component6() {
            return this.mainPostIds;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final Template getTemplate() {
            return this.template;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final NewsfeedItemDigestHeader getHeader() {
            return this.header;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final NewsfeedItemDigestFooter getFooter() {
            return this.footer;
        }

        @NotNull
        public final NewsfeedItemDigest copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String feedId, @Nullable List<NewsfeedItemDigestItem> items, @Nullable List<String> mainPostIds, @Nullable Template template, @Nullable NewsfeedItemDigestHeader header, @Nullable NewsfeedItemDigestFooter footer, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemDigest(type, sourceId, date, feedId, items, mainPostIds, template, header, footer, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemDigest)) {
                return false;
            }
            NewsfeedItemDigest newsfeedItemDigest = (NewsfeedItemDigest) other;
            return this.type == newsfeedItemDigest.type && Intrinsics.areEqual(this.sourceId, newsfeedItemDigest.sourceId) && this.date == newsfeedItemDigest.date && Intrinsics.areEqual(this.feedId, newsfeedItemDigest.feedId) && Intrinsics.areEqual(this.items, newsfeedItemDigest.items) && Intrinsics.areEqual(this.mainPostIds, newsfeedItemDigest.mainPostIds) && this.template == newsfeedItemDigest.template && Intrinsics.areEqual(this.header, newsfeedItemDigest.header) && Intrinsics.areEqual(this.footer, newsfeedItemDigest.footer) && Intrinsics.areEqual(this.trackCode, newsfeedItemDigest.trackCode);
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final String getFeedId() {
            return this.feedId;
        }

        @Nullable
        public final NewsfeedItemDigestFooter getFooter() {
            return this.footer;
        }

        @Nullable
        public final NewsfeedItemDigestHeader getHeader() {
            return this.header;
        }

        @Nullable
        public final List<NewsfeedItemDigestItem> getItems() {
            return this.items;
        }

        @Nullable
        public final List<String> getMainPostIds() {
            return this.mainPostIds;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final Template getTemplate() {
            return this.template;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.feedId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<NewsfeedItemDigestItem> list = this.items;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.mainPostIds;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Template template = this.template;
            int iHashCode5 = (iHashCode4 + (template == null ? 0 : template.hashCode())) * 31;
            NewsfeedItemDigestHeader newsfeedItemDigestHeader = this.header;
            int iHashCode6 = (iHashCode5 + (newsfeedItemDigestHeader == null ? 0 : newsfeedItemDigestHeader.hashCode())) * 31;
            NewsfeedItemDigestFooter newsfeedItemDigestFooter = this.footer;
            int iHashCode7 = (iHashCode6 + (newsfeedItemDigestFooter == null ? 0 : newsfeedItemDigestFooter.hashCode())) * 31;
            String str2 = this.trackCode;
            return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemDigest(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", feedId=" + this.feedId + ", items=" + this.items + ", mainPostIds=" + this.mainPostIds + ", template=" + this.template + ", header=" + this.header + ", footer=" + this.footer + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemDigest(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable List<NewsfeedItemDigestItem> list, @Nullable List<String> list2, @Nullable Template template, @Nullable NewsfeedItemDigestHeader newsfeedItemDigestHeader, @Nullable NewsfeedItemDigestFooter newsfeedItemDigestFooter, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.feedId = str;
            this.items = list;
            this.mainPostIds = list2;
            this.template = template;
            this.header = newsfeedItemDigestHeader;
            this.footer = newsfeedItemDigestFooter;
            this.trackCode = str2;
        }
    }

    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemExpertCardWidget;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemExpertCardWidget$Type;", "expertCard", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidget;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemExpertCardWidget$Type;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidget;)V", "getExpertCard", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidget;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemExpertCardWidget$Type;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemExpertCardWidget extends NewsfeedNewsfeedItem {

        @SerializedName("expert_card")
        @Nullable
        private final NewsfeedExpertCardWidget expertCard;

        @SerializedName("type")
        @Nullable
        private final Type type;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemExpertCardWidget$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EXPERT_CARD", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Type {
            EXPERT_CARD("expert_card");


            @NotNull
            private final String value;

            Type(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public NewsfeedItemExpertCardWidget() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ NewsfeedItemExpertCardWidget copy$default(NewsfeedItemExpertCardWidget newsfeedItemExpertCardWidget, Type type, NewsfeedExpertCardWidget newsfeedExpertCardWidget, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                type = newsfeedItemExpertCardWidget.type;
            }
            if ((i11 & 2) != 0) {
                newsfeedExpertCardWidget = newsfeedItemExpertCardWidget.expertCard;
            }
            return newsfeedItemExpertCardWidget.copy(type, newsfeedExpertCardWidget);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final NewsfeedExpertCardWidget getExpertCard() {
            return this.expertCard;
        }

        @NotNull
        public final NewsfeedItemExpertCardWidget copy(@Nullable Type type, @Nullable NewsfeedExpertCardWidget expertCard) {
            return new NewsfeedItemExpertCardWidget(type, expertCard);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemExpertCardWidget)) {
                return false;
            }
            NewsfeedItemExpertCardWidget newsfeedItemExpertCardWidget = (NewsfeedItemExpertCardWidget) other;
            return this.type == newsfeedItemExpertCardWidget.type && Intrinsics.areEqual(this.expertCard, newsfeedItemExpertCardWidget.expertCard);
        }

        @Nullable
        public final NewsfeedExpertCardWidget getExpertCard() {
            return this.expertCard;
        }

        @Nullable
        public final Type getType() {
            return this.type;
        }

        public int hashCode() {
            Type type = this.type;
            int iHashCode = (type == null ? 0 : type.hashCode()) * 31;
            NewsfeedExpertCardWidget newsfeedExpertCardWidget = this.expertCard;
            return iHashCode + (newsfeedExpertCardWidget != null ? newsfeedExpertCardWidget.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemExpertCardWidget(type=" + this.type + ", expertCard=" + this.expertCard + ")";
        }

        public /* synthetic */ NewsfeedItemExpertCardWidget(Type type, NewsfeedExpertCardWidget newsfeedExpertCardWidget, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : type, (i11 & 2) != 0 ? null : newsfeedExpertCardWidget);
        }

        public NewsfeedItemExpertCardWidget(@Nullable Type type, @Nullable NewsfeedExpertCardWidget newsfeedExpertCardWidget) {
            super(null);
            this.type = type;
            this.expertCard = newsfeedExpertCardWidget;
        }
    }

    @Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\t\u0010'\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemFeedbackPoll;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", AdFormat.BANNER, "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollBanner;", "poll", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollPoll;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "trackCode", "", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollBanner;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollPoll;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;)V", "getBanner", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollBanner;", "getDate", "()I", "getPoll", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollPoll;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTrackCode", "()Ljava/lang/String;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemFeedbackPoll extends NewsfeedNewsfeedItem {

        @SerializedName(AdFormat.BANNER)
        @NotNull
        private final NewsfeedItemFeedbackPollBanner banner;

        @SerializedName("date")
        private final int date;

        @SerializedName("poll")
        @NotNull
        private final NewsfeedItemFeedbackPollPoll poll;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemFeedbackPoll(NewsfeedItemFeedbackPollBanner newsfeedItemFeedbackPollBanner, NewsfeedItemFeedbackPollPoll newsfeedItemFeedbackPollPoll, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedItemFeedbackPollBanner, newsfeedItemFeedbackPollPoll, newsfeedNewsfeedItemType, userId, i11, (i12 & 32) != 0 ? null : str);
        }

        public static /* synthetic */ NewsfeedItemFeedbackPoll copy$default(NewsfeedItemFeedbackPoll newsfeedItemFeedbackPoll, NewsfeedItemFeedbackPollBanner newsfeedItemFeedbackPollBanner, NewsfeedItemFeedbackPollPoll newsfeedItemFeedbackPollPoll, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedItemFeedbackPollBanner = newsfeedItemFeedbackPoll.banner;
            }
            if ((i12 & 2) != 0) {
                newsfeedItemFeedbackPollPoll = newsfeedItemFeedbackPoll.poll;
            }
            if ((i12 & 4) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemFeedbackPoll.type;
            }
            if ((i12 & 8) != 0) {
                userId = newsfeedItemFeedbackPoll.sourceId;
            }
            if ((i12 & 16) != 0) {
                i11 = newsfeedItemFeedbackPoll.date;
            }
            if ((i12 & 32) != 0) {
                str = newsfeedItemFeedbackPoll.trackCode;
            }
            int i13 = i11;
            String str2 = str;
            return newsfeedItemFeedbackPoll.copy(newsfeedItemFeedbackPollBanner, newsfeedItemFeedbackPollPoll, newsfeedNewsfeedItemType, userId, i13, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedItemFeedbackPollBanner getBanner() {
            return this.banner;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final NewsfeedItemFeedbackPollPoll getPoll() {
            return this.poll;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component5, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedItemFeedbackPoll copy(@NotNull NewsfeedItemFeedbackPollBanner banner, @NotNull NewsfeedItemFeedbackPollPoll poll, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(poll, "poll");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemFeedbackPoll(banner, poll, type, sourceId, date, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemFeedbackPoll)) {
                return false;
            }
            NewsfeedItemFeedbackPoll newsfeedItemFeedbackPoll = (NewsfeedItemFeedbackPoll) other;
            return Intrinsics.areEqual(this.banner, newsfeedItemFeedbackPoll.banner) && Intrinsics.areEqual(this.poll, newsfeedItemFeedbackPoll.poll) && this.type == newsfeedItemFeedbackPoll.type && Intrinsics.areEqual(this.sourceId, newsfeedItemFeedbackPoll.sourceId) && this.date == newsfeedItemFeedbackPoll.date && Intrinsics.areEqual(this.trackCode, newsfeedItemFeedbackPoll.trackCode);
        }

        @NotNull
        public final NewsfeedItemFeedbackPollBanner getBanner() {
            return this.banner;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final NewsfeedItemFeedbackPollPoll getPoll() {
            return this.poll;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.banner.hashCode() * 31) + this.poll.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.trackCode;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemFeedbackPoll(banner=" + this.banner + ", poll=" + this.poll + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemFeedbackPoll(@NotNull NewsfeedItemFeedbackPollBanner banner, @NotNull NewsfeedItemFeedbackPollPoll poll, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(poll, "poll");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.banner = banner;
            this.poll = poll;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.trackCode = str;
        }
    }

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemFriend;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "friends", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFriendFriends;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFriendFriends;)V", "getDate", "()I", "getFriends", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFriendFriends;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemFriend extends NewsfeedNewsfeedItem {

        @SerializedName("date")
        private final int date;

        @SerializedName("friends")
        @Nullable
        private final NewsfeedItemFriendFriends friends;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemFriend(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemFriendFriends newsfeedItemFriendFriends, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : newsfeedItemFriendFriends);
        }

        public static /* synthetic */ NewsfeedItemFriend copy$default(NewsfeedItemFriend newsfeedItemFriend, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemFriendFriends newsfeedItemFriendFriends, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemFriend.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemFriend.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemFriend.date;
            }
            if ((i12 & 8) != 0) {
                newsfeedItemFriendFriends = newsfeedItemFriend.friends;
            }
            return newsfeedItemFriend.copy(newsfeedNewsfeedItemType, userId, i11, newsfeedItemFriendFriends);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final NewsfeedItemFriendFriends getFriends() {
            return this.friends;
        }

        @NotNull
        public final NewsfeedItemFriend copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable NewsfeedItemFriendFriends friends) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemFriend(type, sourceId, date, friends);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemFriend)) {
                return false;
            }
            NewsfeedItemFriend newsfeedItemFriend = (NewsfeedItemFriend) other;
            return this.type == newsfeedItemFriend.type && Intrinsics.areEqual(this.sourceId, newsfeedItemFriend.sourceId) && this.date == newsfeedItemFriend.date && Intrinsics.areEqual(this.friends, newsfeedItemFriend.friends);
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final NewsfeedItemFriendFriends getFriends() {
            return this.friends;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            NewsfeedItemFriendFriends newsfeedItemFriendFriends = this.friends;
            return iHashCode + (newsfeedItemFriendFriends == null ? 0 : newsfeedItemFriendFriends.hashCode());
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemFriend(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", friends=" + this.friends + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemFriend(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable NewsfeedItemFriendFriends newsfeedItemFriendFriends) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.friends = newsfeedItemFriendFriends;
        }
    }

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJP\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPhoto;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "photos", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoPhotos;", "postId", "carouselOffset", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoPhotos;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCarouselOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate", "()I", "getPhotos", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoPhotos;", "getPostId", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoPhotos;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPhoto;", "equals", "", "other", "", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemPhoto extends NewsfeedNewsfeedItem {

        @SerializedName("carousel_offset")
        @Nullable
        private final Integer carouselOffset;

        @SerializedName("date")
        private final int date;

        @SerializedName("photos")
        @Nullable
        private final NewsfeedItemPhotoPhotos photos;

        @SerializedName("post_id")
        @Nullable
        private final Integer postId;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemPhoto(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemPhotoPhotos newsfeedItemPhotoPhotos, Integer num, Integer num2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : newsfeedItemPhotoPhotos, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : num2);
        }

        public static /* synthetic */ NewsfeedItemPhoto copy$default(NewsfeedItemPhoto newsfeedItemPhoto, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemPhotoPhotos newsfeedItemPhotoPhotos, Integer num, Integer num2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemPhoto.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemPhoto.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemPhoto.date;
            }
            if ((i12 & 8) != 0) {
                newsfeedItemPhotoPhotos = newsfeedItemPhoto.photos;
            }
            if ((i12 & 16) != 0) {
                num = newsfeedItemPhoto.postId;
            }
            if ((i12 & 32) != 0) {
                num2 = newsfeedItemPhoto.carouselOffset;
            }
            Integer num3 = num;
            Integer num4 = num2;
            return newsfeedItemPhoto.copy(newsfeedNewsfeedItemType, userId, i11, newsfeedItemPhotoPhotos, num3, num4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final NewsfeedItemPhotoPhotos getPhotos() {
            return this.photos;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Integer getPostId() {
            return this.postId;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        @NotNull
        public final NewsfeedItemPhoto copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable NewsfeedItemPhotoPhotos photos, @Nullable Integer postId, @Nullable Integer carouselOffset) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemPhoto(type, sourceId, date, photos, postId, carouselOffset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemPhoto)) {
                return false;
            }
            NewsfeedItemPhoto newsfeedItemPhoto = (NewsfeedItemPhoto) other;
            return this.type == newsfeedItemPhoto.type && Intrinsics.areEqual(this.sourceId, newsfeedItemPhoto.sourceId) && this.date == newsfeedItemPhoto.date && Intrinsics.areEqual(this.photos, newsfeedItemPhoto.photos) && Intrinsics.areEqual(this.postId, newsfeedItemPhoto.postId) && Intrinsics.areEqual(this.carouselOffset, newsfeedItemPhoto.carouselOffset);
        }

        @Nullable
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final NewsfeedItemPhotoPhotos getPhotos() {
            return this.photos;
        }

        @Nullable
        public final Integer getPostId() {
            return this.postId;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            NewsfeedItemPhotoPhotos newsfeedItemPhotoPhotos = this.photos;
            int iHashCode2 = (iHashCode + (newsfeedItemPhotoPhotos == null ? 0 : newsfeedItemPhotoPhotos.hashCode())) * 31;
            Integer num = this.postId;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.carouselOffset;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemPhoto(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", photos=" + this.photos + ", postId=" + this.postId + ", carouselOffset=" + this.carouselOffset + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemPhoto(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable NewsfeedItemPhotoPhotos newsfeedItemPhotoPhotos, @Nullable Integer num, @Nullable Integer num2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.photos = newsfeedItemPhotoPhotos;
            this.postId = num;
            this.carouselOffset = num2;
        }
    }

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJP\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPhotoTag;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "photoTags", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoTagPhotoTags;", "postId", "carouselOffset", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoTagPhotoTags;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCarouselOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate", "()I", "getPhotoTags", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoTagPhotoTags;", "getPostId", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPhotoTagPhotoTags;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPhotoTag;", "equals", "", "other", "", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemPhotoTag extends NewsfeedNewsfeedItem {

        @SerializedName("carousel_offset")
        @Nullable
        private final Integer carouselOffset;

        @SerializedName("date")
        private final int date;

        @SerializedName("photo_tags")
        @Nullable
        private final NewsfeedItemPhotoTagPhotoTags photoTags;

        @SerializedName("post_id")
        @Nullable
        private final Integer postId;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemPhotoTag(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemPhotoTagPhotoTags newsfeedItemPhotoTagPhotoTags, Integer num, Integer num2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : newsfeedItemPhotoTagPhotoTags, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : num2);
        }

        public static /* synthetic */ NewsfeedItemPhotoTag copy$default(NewsfeedItemPhotoTag newsfeedItemPhotoTag, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemPhotoTagPhotoTags newsfeedItemPhotoTagPhotoTags, Integer num, Integer num2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemPhotoTag.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemPhotoTag.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemPhotoTag.date;
            }
            if ((i12 & 8) != 0) {
                newsfeedItemPhotoTagPhotoTags = newsfeedItemPhotoTag.photoTags;
            }
            if ((i12 & 16) != 0) {
                num = newsfeedItemPhotoTag.postId;
            }
            if ((i12 & 32) != 0) {
                num2 = newsfeedItemPhotoTag.carouselOffset;
            }
            Integer num3 = num;
            Integer num4 = num2;
            return newsfeedItemPhotoTag.copy(newsfeedNewsfeedItemType, userId, i11, newsfeedItemPhotoTagPhotoTags, num3, num4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final NewsfeedItemPhotoTagPhotoTags getPhotoTags() {
            return this.photoTags;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Integer getPostId() {
            return this.postId;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        @NotNull
        public final NewsfeedItemPhotoTag copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable NewsfeedItemPhotoTagPhotoTags photoTags, @Nullable Integer postId, @Nullable Integer carouselOffset) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemPhotoTag(type, sourceId, date, photoTags, postId, carouselOffset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemPhotoTag)) {
                return false;
            }
            NewsfeedItemPhotoTag newsfeedItemPhotoTag = (NewsfeedItemPhotoTag) other;
            return this.type == newsfeedItemPhotoTag.type && Intrinsics.areEqual(this.sourceId, newsfeedItemPhotoTag.sourceId) && this.date == newsfeedItemPhotoTag.date && Intrinsics.areEqual(this.photoTags, newsfeedItemPhotoTag.photoTags) && Intrinsics.areEqual(this.postId, newsfeedItemPhotoTag.postId) && Intrinsics.areEqual(this.carouselOffset, newsfeedItemPhotoTag.carouselOffset);
        }

        @Nullable
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final NewsfeedItemPhotoTagPhotoTags getPhotoTags() {
            return this.photoTags;
        }

        @Nullable
        public final Integer getPostId() {
            return this.postId;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            NewsfeedItemPhotoTagPhotoTags newsfeedItemPhotoTagPhotoTags = this.photoTags;
            int iHashCode2 = (iHashCode + (newsfeedItemPhotoTagPhotoTags == null ? 0 : newsfeedItemPhotoTagPhotoTags.hashCode())) * 31;
            Integer num = this.postId;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.carouselOffset;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemPhotoTag(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", photoTags=" + this.photoTags + ", postId=" + this.postId + ", carouselOffset=" + this.carouselOffset + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemPhotoTag(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable NewsfeedItemPhotoTagPhotoTags newsfeedItemPhotoTagPhotoTags, @Nullable Integer num, @Nullable Integer num2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.photoTags = newsfeedItemPhotoTagPhotoTags;
            this.postId = num;
            this.carouselOffset = num2;
        }
    }

    @Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020\tHÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemPromoButton;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "text", "", ShareConstants.SHARE_TITLE, "action", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPromoButtonAction;", "images", "", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPromoButtonImage;", "trackCode", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPromoButtonAction;Ljava/util/List;Ljava/lang/String;)V", "getAction", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemPromoButtonAction;", "getDate", "()I", "getImages", "()Ljava/util/List;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getText", "()Ljava/lang/String;", "getTitle", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemPromoButton extends NewsfeedNewsfeedItem {

        @SerializedName("action")
        @Nullable
        private final NewsfeedItemPromoButtonAction action;

        @SerializedName("date")
        private final int date;

        @SerializedName("images")
        @Nullable
        private final List<NewsfeedItemPromoButtonImage> images;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("text")
        @Nullable
        private final String text;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @Nullable
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemPromoButton(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, NewsfeedItemPromoButtonAction newsfeedItemPromoButtonAction, List list, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : newsfeedItemPromoButtonAction, (i12 & 64) != 0 ? null : list, (i12 & 128) != 0 ? null : str3);
        }

        public static /* synthetic */ NewsfeedItemPromoButton copy$default(NewsfeedItemPromoButton newsfeedItemPromoButton, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, NewsfeedItemPromoButtonAction newsfeedItemPromoButtonAction, List list, String str3, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemPromoButton.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemPromoButton.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemPromoButton.date;
            }
            if ((i12 & 8) != 0) {
                str = newsfeedItemPromoButton.text;
            }
            if ((i12 & 16) != 0) {
                str2 = newsfeedItemPromoButton.title;
            }
            if ((i12 & 32) != 0) {
                newsfeedItemPromoButtonAction = newsfeedItemPromoButton.action;
            }
            if ((i12 & 64) != 0) {
                list = newsfeedItemPromoButton.images;
            }
            if ((i12 & 128) != 0) {
                str3 = newsfeedItemPromoButton.trackCode;
            }
            List list2 = list;
            String str4 = str3;
            String str5 = str2;
            NewsfeedItemPromoButtonAction newsfeedItemPromoButtonAction2 = newsfeedItemPromoButtonAction;
            return newsfeedItemPromoButton.copy(newsfeedNewsfeedItemType, userId, i11, str, str5, newsfeedItemPromoButtonAction2, list2, str4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final NewsfeedItemPromoButtonAction getAction() {
            return this.action;
        }

        @Nullable
        public final List<NewsfeedItemPromoButtonImage> component7() {
            return this.images;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedItemPromoButton copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String text, @Nullable String title, @Nullable NewsfeedItemPromoButtonAction action, @Nullable List<NewsfeedItemPromoButtonImage> images, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemPromoButton(type, sourceId, date, text, title, action, images, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemPromoButton)) {
                return false;
            }
            NewsfeedItemPromoButton newsfeedItemPromoButton = (NewsfeedItemPromoButton) other;
            return this.type == newsfeedItemPromoButton.type && Intrinsics.areEqual(this.sourceId, newsfeedItemPromoButton.sourceId) && this.date == newsfeedItemPromoButton.date && Intrinsics.areEqual(this.text, newsfeedItemPromoButton.text) && Intrinsics.areEqual(this.title, newsfeedItemPromoButton.title) && Intrinsics.areEqual(this.action, newsfeedItemPromoButton.action) && Intrinsics.areEqual(this.images, newsfeedItemPromoButton.images) && Intrinsics.areEqual(this.trackCode, newsfeedItemPromoButton.trackCode);
        }

        @Nullable
        public final NewsfeedItemPromoButtonAction getAction() {
            return this.action;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final List<NewsfeedItemPromoButtonImage> getImages() {
            return this.images;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.text;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.title;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            NewsfeedItemPromoButtonAction newsfeedItemPromoButtonAction = this.action;
            int iHashCode4 = (iHashCode3 + (newsfeedItemPromoButtonAction == null ? 0 : newsfeedItemPromoButtonAction.hashCode())) * 31;
            List<NewsfeedItemPromoButtonImage> list = this.images;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            String str3 = this.trackCode;
            return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemPromoButton(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", text=" + this.text + ", title=" + this.title + ", action=" + this.action + ", images=" + this.images + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemPromoButton(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable String str2, @Nullable NewsfeedItemPromoButtonAction newsfeedItemPromoButtonAction, @Nullable List<NewsfeedItemPromoButtonImage> list, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.text = str;
            this.title = str2;
            this.action = newsfeedItemPromoButtonAction;
            this.images = list;
            this.trackCode = str3;
        }
    }

    @Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u000bHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecognizeBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "endCard", "Lcom/vk/sdk/api/photos/dto/PhotosTagsSuggestionItemEndCard;", "recognitionArticleLink", "", "trackCode", "items", "", "Lcom/vk/sdk/api/photos/dto/PhotosTagsSuggestionItem;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/photos/dto/PhotosTagsSuggestionItemEndCard;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDate", "()I", "getEndCard", "()Lcom/vk/sdk/api/photos/dto/PhotosTagsSuggestionItemEndCard;", "getItems", "()Ljava/util/List;", "getRecognitionArticleLink", "()Ljava/lang/String;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemRecognizeBlock extends NewsfeedNewsfeedItem {

        @SerializedName("date")
        private final int date;

        @SerializedName("end_card")
        @Nullable
        private final PhotosTagsSuggestionItemEndCard endCard;

        @SerializedName("items")
        @Nullable
        private final List<PhotosTagsSuggestionItem> items;

        @SerializedName("recognition_article_link")
        @Nullable
        private final String recognitionArticleLink;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemRecognizeBlock(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, PhotosTagsSuggestionItemEndCard photosTagsSuggestionItemEndCard, String str, String str2, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : photosTagsSuggestionItemEndCard, (i12 & 16) != 0 ? null : str, (i12 & 32) != 0 ? null : str2, (i12 & 64) != 0 ? null : list);
        }

        public static /* synthetic */ NewsfeedItemRecognizeBlock copy$default(NewsfeedItemRecognizeBlock newsfeedItemRecognizeBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, PhotosTagsSuggestionItemEndCard photosTagsSuggestionItemEndCard, String str, String str2, List list, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemRecognizeBlock.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemRecognizeBlock.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemRecognizeBlock.date;
            }
            if ((i12 & 8) != 0) {
                photosTagsSuggestionItemEndCard = newsfeedItemRecognizeBlock.endCard;
            }
            if ((i12 & 16) != 0) {
                str = newsfeedItemRecognizeBlock.recognitionArticleLink;
            }
            if ((i12 & 32) != 0) {
                str2 = newsfeedItemRecognizeBlock.trackCode;
            }
            if ((i12 & 64) != 0) {
                list = newsfeedItemRecognizeBlock.items;
            }
            String str3 = str2;
            List list2 = list;
            String str4 = str;
            int i13 = i11;
            return newsfeedItemRecognizeBlock.copy(newsfeedNewsfeedItemType, userId, i13, photosTagsSuggestionItemEndCard, str4, str3, list2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final PhotosTagsSuggestionItemEndCard getEndCard() {
            return this.endCard;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getRecognitionArticleLink() {
            return this.recognitionArticleLink;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        public final List<PhotosTagsSuggestionItem> component7() {
            return this.items;
        }

        @NotNull
        public final NewsfeedItemRecognizeBlock copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable PhotosTagsSuggestionItemEndCard endCard, @Nullable String recognitionArticleLink, @Nullable String trackCode, @Nullable List<PhotosTagsSuggestionItem> items) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemRecognizeBlock(type, sourceId, date, endCard, recognitionArticleLink, trackCode, items);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemRecognizeBlock)) {
                return false;
            }
            NewsfeedItemRecognizeBlock newsfeedItemRecognizeBlock = (NewsfeedItemRecognizeBlock) other;
            return this.type == newsfeedItemRecognizeBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemRecognizeBlock.sourceId) && this.date == newsfeedItemRecognizeBlock.date && Intrinsics.areEqual(this.endCard, newsfeedItemRecognizeBlock.endCard) && Intrinsics.areEqual(this.recognitionArticleLink, newsfeedItemRecognizeBlock.recognitionArticleLink) && Intrinsics.areEqual(this.trackCode, newsfeedItemRecognizeBlock.trackCode) && Intrinsics.areEqual(this.items, newsfeedItemRecognizeBlock.items);
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final PhotosTagsSuggestionItemEndCard getEndCard() {
            return this.endCard;
        }

        @Nullable
        public final List<PhotosTagsSuggestionItem> getItems() {
            return this.items;
        }

        @Nullable
        public final String getRecognitionArticleLink() {
            return this.recognitionArticleLink;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            PhotosTagsSuggestionItemEndCard photosTagsSuggestionItemEndCard = this.endCard;
            int iHashCode2 = (iHashCode + (photosTagsSuggestionItemEndCard == null ? 0 : photosTagsSuggestionItemEndCard.hashCode())) * 31;
            String str = this.recognitionArticleLink;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.trackCode;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<PhotosTagsSuggestionItem> list = this.items;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemRecognizeBlock(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", endCard=" + this.endCard + ", recognitionArticleLink=" + this.recognitionArticleLink + ", trackCode=" + this.trackCode + ", items=" + this.items + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemRecognizeBlock(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable PhotosTagsSuggestionItemEndCard photosTagsSuggestionItemEndCard, @Nullable String str, @Nullable String str2, @Nullable List<PhotosTagsSuggestionItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.endCard = photosTagsSuggestionItemEndCard;
            this.recognitionArticleLink = str;
            this.trackCode = str2;
            this.items = list;
        }
    }

    @Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010HÆ\u0003J\u0087\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\fHÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecommendedAppBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "app", "Lcom/vk/sdk/api/apps/dto/AppsApp;", ShareConstants.SHARE_TITLE, "", "buttonText", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "trackCode", "friendsPlayingText", "friendsAvatars", "", "Lcom/vk/sdk/api/base/dto/BaseImage;", "appCover", "(Lcom/vk/sdk/api/apps/dto/AppsApp;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getApp", "()Lcom/vk/sdk/api/apps/dto/AppsApp;", "getAppCover", "()Ljava/util/List;", "getButtonText", "()Ljava/lang/String;", "getDate", "()I", "getFriendsAvatars", "getFriendsPlayingText", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemRecommendedAppBlock extends NewsfeedNewsfeedItem {

        @SerializedName("app")
        @NotNull
        private final AppsApp app;

        @SerializedName("app_cover")
        @Nullable
        private final List<BaseImage> appCover;

        @SerializedName("button_text")
        @NotNull
        private final String buttonText;

        @SerializedName("date")
        private final int date;

        @SerializedName("friends_avatars")
        @Nullable
        private final List<List<BaseImage>> friendsAvatars;

        @SerializedName("friends_playing_text")
        @Nullable
        private final String friendsPlayingText;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @NotNull
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemRecommendedAppBlock(AppsApp appsApp, String str, String str2, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str3, String str4, List list, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(appsApp, str, str2, newsfeedNewsfeedItemType, userId, i11, (i12 & 64) != 0 ? null : str3, (i12 & 128) != 0 ? null : str4, (i12 & 256) != 0 ? null : list, (i12 & 512) != 0 ? null : list2);
        }

        public static /* synthetic */ NewsfeedItemRecommendedAppBlock copy$default(NewsfeedItemRecommendedAppBlock newsfeedItemRecommendedAppBlock, AppsApp appsApp, String str, String str2, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str3, String str4, List list, List list2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                appsApp = newsfeedItemRecommendedAppBlock.app;
            }
            if ((i12 & 2) != 0) {
                str = newsfeedItemRecommendedAppBlock.title;
            }
            if ((i12 & 4) != 0) {
                str2 = newsfeedItemRecommendedAppBlock.buttonText;
            }
            if ((i12 & 8) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemRecommendedAppBlock.type;
            }
            if ((i12 & 16) != 0) {
                userId = newsfeedItemRecommendedAppBlock.sourceId;
            }
            if ((i12 & 32) != 0) {
                i11 = newsfeedItemRecommendedAppBlock.date;
            }
            if ((i12 & 64) != 0) {
                str3 = newsfeedItemRecommendedAppBlock.trackCode;
            }
            if ((i12 & 128) != 0) {
                str4 = newsfeedItemRecommendedAppBlock.friendsPlayingText;
            }
            if ((i12 & 256) != 0) {
                list = newsfeedItemRecommendedAppBlock.friendsAvatars;
            }
            if ((i12 & 512) != 0) {
                list2 = newsfeedItemRecommendedAppBlock.appCover;
            }
            List list3 = list;
            List list4 = list2;
            String str5 = str3;
            String str6 = str4;
            UserId userId2 = userId;
            int i13 = i11;
            return newsfeedItemRecommendedAppBlock.copy(appsApp, str, str2, newsfeedNewsfeedItemType, userId2, i13, str5, str6, list3, list4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final AppsApp getApp() {
            return this.app;
        }

        @Nullable
        public final List<BaseImage> component10() {
            return this.appCover;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component6, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final String getFriendsPlayingText() {
            return this.friendsPlayingText;
        }

        @Nullable
        public final List<List<BaseImage>> component9() {
            return this.friendsAvatars;
        }

        @NotNull
        public final NewsfeedItemRecommendedAppBlock copy(@NotNull AppsApp app, @NotNull String title, @NotNull String buttonText, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String trackCode, @Nullable String friendsPlayingText, @Nullable List<? extends List<BaseImage>> friendsAvatars, @Nullable List<BaseImage> appCover) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemRecommendedAppBlock(app, title, buttonText, type, sourceId, date, trackCode, friendsPlayingText, friendsAvatars, appCover);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemRecommendedAppBlock)) {
                return false;
            }
            NewsfeedItemRecommendedAppBlock newsfeedItemRecommendedAppBlock = (NewsfeedItemRecommendedAppBlock) other;
            return Intrinsics.areEqual(this.app, newsfeedItemRecommendedAppBlock.app) && Intrinsics.areEqual(this.title, newsfeedItemRecommendedAppBlock.title) && Intrinsics.areEqual(this.buttonText, newsfeedItemRecommendedAppBlock.buttonText) && this.type == newsfeedItemRecommendedAppBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemRecommendedAppBlock.sourceId) && this.date == newsfeedItemRecommendedAppBlock.date && Intrinsics.areEqual(this.trackCode, newsfeedItemRecommendedAppBlock.trackCode) && Intrinsics.areEqual(this.friendsPlayingText, newsfeedItemRecommendedAppBlock.friendsPlayingText) && Intrinsics.areEqual(this.friendsAvatars, newsfeedItemRecommendedAppBlock.friendsAvatars) && Intrinsics.areEqual(this.appCover, newsfeedItemRecommendedAppBlock.appCover);
        }

        @NotNull
        public final AppsApp getApp() {
            return this.app;
        }

        @Nullable
        public final List<BaseImage> getAppCover() {
            return this.appCover;
        }

        @NotNull
        public final String getButtonText() {
            return this.buttonText;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final List<List<BaseImage>> getFriendsAvatars() {
            return this.friendsAvatars;
        }

        @Nullable
        public final String getFriendsPlayingText() {
            return this.friendsPlayingText;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.app.hashCode() * 31) + this.title.hashCode()) * 31) + this.buttonText.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.trackCode;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.friendsPlayingText;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<List<BaseImage>> list = this.friendsAvatars;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            List<BaseImage> list2 = this.appCover;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemRecommendedAppBlock(app=" + this.app + ", title=" + this.title + ", buttonText=" + this.buttonText + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", trackCode=" + this.trackCode + ", friendsPlayingText=" + this.friendsPlayingText + ", friendsAvatars=" + this.friendsAvatars + ", appCover=" + this.appCover + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NewsfeedItemRecommendedAppBlock(@NotNull AppsApp app, @NotNull String title, @NotNull String buttonText, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable String str2, @Nullable List<? extends List<BaseImage>> list, @Nullable List<BaseImage> list2) {
            super(null);
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.app = app;
            this.title = title;
            this.buttonText = buttonText;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.trackCode = str;
            this.friendsPlayingText = str2;
            this.friendsAvatars = list;
            this.appCover = list2;
        }
    }

    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0011J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003Ja\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\t\u0010.\u001a\u00020\bHÖ\u0001R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecommendedChatsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "items", "", "Lcom/vk/sdk/api/messages/dto/MessagesChatSuggestion;", "count", "", "trackCode", "", "button", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "nextFrom", "(Ljava/util/List;ILjava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;)V", "getButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getCount", "()I", "getDate", "getItems", "()Ljava/util/List;", "getNextFrom", "()Ljava/lang/String;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemRecommendedChatsBlock extends NewsfeedNewsfeedItem {

        @SerializedName("button")
        @NotNull
        private final BaseLinkButton button;

        @SerializedName("count")
        private final int count;

        @SerializedName("date")
        private final int date;

        @SerializedName("items")
        @NotNull
        private final List<MessagesChatSuggestion> items;

        @SerializedName("next_from")
        @Nullable
        private final String nextFrom;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("track_code")
        @NotNull
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemRecommendedChatsBlock(List list, int i11, String str, BaseLinkButton baseLinkButton, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i12, String str2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, i11, str, baseLinkButton, newsfeedNewsfeedItemType, userId, i12, (i13 & 128) != 0 ? null : str2);
        }

        public static /* synthetic */ NewsfeedItemRecommendedChatsBlock copy$default(NewsfeedItemRecommendedChatsBlock newsfeedItemRecommendedChatsBlock, List list, int i11, String str, BaseLinkButton baseLinkButton, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i12, String str2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                list = newsfeedItemRecommendedChatsBlock.items;
            }
            if ((i13 & 2) != 0) {
                i11 = newsfeedItemRecommendedChatsBlock.count;
            }
            if ((i13 & 4) != 0) {
                str = newsfeedItemRecommendedChatsBlock.trackCode;
            }
            if ((i13 & 8) != 0) {
                baseLinkButton = newsfeedItemRecommendedChatsBlock.button;
            }
            if ((i13 & 16) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemRecommendedChatsBlock.type;
            }
            if ((i13 & 32) != 0) {
                userId = newsfeedItemRecommendedChatsBlock.sourceId;
            }
            if ((i13 & 64) != 0) {
                i12 = newsfeedItemRecommendedChatsBlock.date;
            }
            if ((i13 & 128) != 0) {
                str2 = newsfeedItemRecommendedChatsBlock.nextFrom;
            }
            int i14 = i12;
            String str3 = str2;
            NewsfeedNewsfeedItemType newsfeedNewsfeedItemType2 = newsfeedNewsfeedItemType;
            UserId userId2 = userId;
            return newsfeedItemRecommendedChatsBlock.copy(list, i11, str, baseLinkButton, newsfeedNewsfeedItemType2, userId2, i14, str3);
        }

        @NotNull
        public final List<MessagesChatSuggestion> component1() {
            return this.items;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final BaseLinkButton getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component6, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component7, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @NotNull
        public final NewsfeedItemRecommendedChatsBlock copy(@NotNull List<MessagesChatSuggestion> items, int count, @NotNull String trackCode, @NotNull BaseLinkButton button, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String nextFrom) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemRecommendedChatsBlock(items, count, trackCode, button, type, sourceId, date, nextFrom);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemRecommendedChatsBlock)) {
                return false;
            }
            NewsfeedItemRecommendedChatsBlock newsfeedItemRecommendedChatsBlock = (NewsfeedItemRecommendedChatsBlock) other;
            return Intrinsics.areEqual(this.items, newsfeedItemRecommendedChatsBlock.items) && this.count == newsfeedItemRecommendedChatsBlock.count && Intrinsics.areEqual(this.trackCode, newsfeedItemRecommendedChatsBlock.trackCode) && Intrinsics.areEqual(this.button, newsfeedItemRecommendedChatsBlock.button) && this.type == newsfeedItemRecommendedChatsBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemRecommendedChatsBlock.sourceId) && this.date == newsfeedItemRecommendedChatsBlock.date && Intrinsics.areEqual(this.nextFrom, newsfeedItemRecommendedChatsBlock.nextFrom);
        }

        @NotNull
        public final BaseLinkButton getButton() {
            return this.button;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final List<MessagesChatSuggestion> getItems() {
            return this.items;
        }

        @Nullable
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.items.hashCode() * 31) + this.count) * 31) + this.trackCode.hashCode()) * 31) + this.button.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.nextFrom;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemRecommendedChatsBlock(items=" + this.items + ", count=" + this.count + ", trackCode=" + this.trackCode + ", button=" + this.button + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", nextFrom=" + this.nextFrom + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemRecommendedChatsBlock(@NotNull List<MessagesChatSuggestion> items, int i11, @NotNull String trackCode, @NotNull BaseLinkButton button, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i12, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.items = items;
            this.count = i11;
            this.trackCode = trackCode;
            this.button = button;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i12;
            this.nextFrom = str;
        }
    }

    @Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jk\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\bHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemRecommendedGroupsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", ShareConstants.SHARE_TITLE, "", "items", "", "Lcom/vk/sdk/api/groups/dto/GroupsSuggestion;", "count", "", "trackCode", "button", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "nextFrom", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;)V", "getButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getCount", "()I", "getDate", "getItems", "()Ljava/util/List;", "getNextFrom", "()Ljava/lang/String;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemRecommendedGroupsBlock extends NewsfeedNewsfeedItem {

        @SerializedName("button")
        @NotNull
        private final BaseLinkButton button;

        @SerializedName("count")
        private final int count;

        @SerializedName("date")
        private final int date;

        @SerializedName("items")
        @NotNull
        private final List<GroupsSuggestion> items;

        @SerializedName("next_from")
        @Nullable
        private final String nextFrom;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @NotNull
        private final String title;

        @SerializedName("track_code")
        @NotNull
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemRecommendedGroupsBlock(String str, List list, int i11, String str2, BaseLinkButton baseLinkButton, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i12, String str3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, i11, str2, baseLinkButton, newsfeedNewsfeedItemType, userId, i12, (i13 & 256) != 0 ? null : str3);
        }

        public static /* synthetic */ NewsfeedItemRecommendedGroupsBlock copy$default(NewsfeedItemRecommendedGroupsBlock newsfeedItemRecommendedGroupsBlock, String str, List list, int i11, String str2, BaseLinkButton baseLinkButton, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i12, String str3, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = newsfeedItemRecommendedGroupsBlock.title;
            }
            if ((i13 & 2) != 0) {
                list = newsfeedItemRecommendedGroupsBlock.items;
            }
            if ((i13 & 4) != 0) {
                i11 = newsfeedItemRecommendedGroupsBlock.count;
            }
            if ((i13 & 8) != 0) {
                str2 = newsfeedItemRecommendedGroupsBlock.trackCode;
            }
            if ((i13 & 16) != 0) {
                baseLinkButton = newsfeedItemRecommendedGroupsBlock.button;
            }
            if ((i13 & 32) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemRecommendedGroupsBlock.type;
            }
            if ((i13 & 64) != 0) {
                userId = newsfeedItemRecommendedGroupsBlock.sourceId;
            }
            if ((i13 & 128) != 0) {
                i12 = newsfeedItemRecommendedGroupsBlock.date;
            }
            if ((i13 & 256) != 0) {
                str3 = newsfeedItemRecommendedGroupsBlock.nextFrom;
            }
            int i14 = i12;
            String str4 = str3;
            NewsfeedNewsfeedItemType newsfeedNewsfeedItemType2 = newsfeedNewsfeedItemType;
            UserId userId2 = userId;
            BaseLinkButton baseLinkButton2 = baseLinkButton;
            int i15 = i11;
            return newsfeedItemRecommendedGroupsBlock.copy(str, list, i15, str2, baseLinkButton2, newsfeedNewsfeedItemType2, userId2, i14, str4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final List<GroupsSuggestion> component2() {
            return this.items;
        }

        /* renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final BaseLinkButton getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: component6, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component7, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component8, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @NotNull
        public final NewsfeedItemRecommendedGroupsBlock copy(@NotNull String title, @NotNull List<GroupsSuggestion> items, int count, @NotNull String trackCode, @NotNull BaseLinkButton button, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String nextFrom) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemRecommendedGroupsBlock(title, items, count, trackCode, button, type, sourceId, date, nextFrom);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemRecommendedGroupsBlock)) {
                return false;
            }
            NewsfeedItemRecommendedGroupsBlock newsfeedItemRecommendedGroupsBlock = (NewsfeedItemRecommendedGroupsBlock) other;
            return Intrinsics.areEqual(this.title, newsfeedItemRecommendedGroupsBlock.title) && Intrinsics.areEqual(this.items, newsfeedItemRecommendedGroupsBlock.items) && this.count == newsfeedItemRecommendedGroupsBlock.count && Intrinsics.areEqual(this.trackCode, newsfeedItemRecommendedGroupsBlock.trackCode) && Intrinsics.areEqual(this.button, newsfeedItemRecommendedGroupsBlock.button) && this.type == newsfeedItemRecommendedGroupsBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemRecommendedGroupsBlock.sourceId) && this.date == newsfeedItemRecommendedGroupsBlock.date && Intrinsics.areEqual(this.nextFrom, newsfeedItemRecommendedGroupsBlock.nextFrom);
        }

        @NotNull
        public final BaseLinkButton getButton() {
            return this.button;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final List<GroupsSuggestion> getItems() {
            return this.items;
        }

        @Nullable
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.title.hashCode() * 31) + this.items.hashCode()) * 31) + this.count) * 31) + this.trackCode.hashCode()) * 31) + this.button.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.nextFrom;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemRecommendedGroupsBlock(title=" + this.title + ", items=" + this.items + ", count=" + this.count + ", trackCode=" + this.trackCode + ", button=" + this.button + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", nextFrom=" + this.nextFrom + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemRecommendedGroupsBlock(@NotNull String title, @NotNull List<GroupsSuggestion> items, int i11, @NotNull String trackCode, @NotNull BaseLinkButton button, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i12, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.title = title;
            this.items = items;
            this.count = i11;
            this.trackCode = trackCode;
            this.button = button;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i12;
            this.nextFrom = str;
        }
    }

    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u000eHÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemStoriesBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "blockType", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemStoriesBlock$BlockType;", "stories", "", "Lcom/vk/sdk/api/stories/dto/StoriesStory;", ShareConstants.SHARE_TITLE, "", "trackCode", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemStoriesBlock$BlockType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getBlockType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemStoriesBlock$BlockType;", "getDate", "()I", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getStories", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "BlockType", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemStoriesBlock extends NewsfeedNewsfeedItem {

        @SerializedName("block_type")
        @Nullable
        private final BlockType blockType;

        @SerializedName("date")
        private final int date;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("stories")
        @Nullable
        private final List<StoriesStory> stories;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @Nullable
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemStoriesBlock$BlockType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LOCAL", "REMOTE", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum BlockType {
            LOCAL(AgooConstants.MESSAGE_LOCAL),
            REMOTE("remote");


            @NotNull
            private final String value;

            BlockType(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemStoriesBlock(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, BlockType blockType, List list, String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : blockType, (i12 & 16) != 0 ? null : list, (i12 & 32) != 0 ? null : str, (i12 & 64) != 0 ? null : str2);
        }

        public static /* synthetic */ NewsfeedItemStoriesBlock copy$default(NewsfeedItemStoriesBlock newsfeedItemStoriesBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, BlockType blockType, List list, String str, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemStoriesBlock.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemStoriesBlock.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemStoriesBlock.date;
            }
            if ((i12 & 8) != 0) {
                blockType = newsfeedItemStoriesBlock.blockType;
            }
            if ((i12 & 16) != 0) {
                list = newsfeedItemStoriesBlock.stories;
            }
            if ((i12 & 32) != 0) {
                str = newsfeedItemStoriesBlock.title;
            }
            if ((i12 & 64) != 0) {
                str2 = newsfeedItemStoriesBlock.trackCode;
            }
            String str3 = str;
            String str4 = str2;
            List list2 = list;
            int i13 = i11;
            return newsfeedItemStoriesBlock.copy(newsfeedNewsfeedItemType, userId, i13, blockType, list2, str3, str4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final BlockType getBlockType() {
            return this.blockType;
        }

        @Nullable
        public final List<StoriesStory> component5() {
            return this.stories;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedItemStoriesBlock copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable BlockType blockType, @Nullable List<StoriesStory> stories, @Nullable String title, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemStoriesBlock(type, sourceId, date, blockType, stories, title, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemStoriesBlock)) {
                return false;
            }
            NewsfeedItemStoriesBlock newsfeedItemStoriesBlock = (NewsfeedItemStoriesBlock) other;
            return this.type == newsfeedItemStoriesBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemStoriesBlock.sourceId) && this.date == newsfeedItemStoriesBlock.date && this.blockType == newsfeedItemStoriesBlock.blockType && Intrinsics.areEqual(this.stories, newsfeedItemStoriesBlock.stories) && Intrinsics.areEqual(this.title, newsfeedItemStoriesBlock.title) && Intrinsics.areEqual(this.trackCode, newsfeedItemStoriesBlock.trackCode);
        }

        @Nullable
        public final BlockType getBlockType() {
            return this.blockType;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final List<StoriesStory> getStories() {
            return this.stories;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            BlockType blockType = this.blockType;
            int iHashCode2 = (iHashCode + (blockType == null ? 0 : blockType.hashCode())) * 31;
            List<StoriesStory> list = this.stories;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.title;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.trackCode;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemStoriesBlock(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", blockType=" + this.blockType + ", stories=" + this.stories + ", title=" + this.title + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemStoriesBlock(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable BlockType blockType, @Nullable List<StoriesStory> list, @Nullable String str, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.blockType = blockType;
            this.stories = list;
            this.title = str;
            this.trackCode = str2;
        }
    }

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\tHÖ\u0001J\t\u0010\"\u001a\u00020\u000bHÖ\u0001R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemTextliveBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "textliveTextpostBlock", "Lcom/vk/sdk/api/textlives/dto/TextlivesTextliveTextpostBlock;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "trackCode", "", "(Lcom/vk/sdk/api/textlives/dto/TextlivesTextliveTextpostBlock;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;)V", "getDate", "()I", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTextliveTextpostBlock", "()Lcom/vk/sdk/api/textlives/dto/TextlivesTextliveTextpostBlock;", "getTrackCode", "()Ljava/lang/String;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemTextliveBlock extends NewsfeedNewsfeedItem {

        @SerializedName("date")
        private final int date;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("textlive_textpost_block")
        @NotNull
        private final TextlivesTextliveTextpostBlock textliveTextpostBlock;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemTextliveBlock(TextlivesTextliveTextpostBlock textlivesTextliveTextpostBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(textlivesTextliveTextpostBlock, newsfeedNewsfeedItemType, userId, i11, (i12 & 16) != 0 ? null : str);
        }

        public static /* synthetic */ NewsfeedItemTextliveBlock copy$default(NewsfeedItemTextliveBlock newsfeedItemTextliveBlock, TextlivesTextliveTextpostBlock textlivesTextliveTextpostBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                textlivesTextliveTextpostBlock = newsfeedItemTextliveBlock.textliveTextpostBlock;
            }
            if ((i12 & 2) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemTextliveBlock.type;
            }
            if ((i12 & 4) != 0) {
                userId = newsfeedItemTextliveBlock.sourceId;
            }
            if ((i12 & 8) != 0) {
                i11 = newsfeedItemTextliveBlock.date;
            }
            if ((i12 & 16) != 0) {
                str = newsfeedItemTextliveBlock.trackCode;
            }
            String str2 = str;
            UserId userId2 = userId;
            return newsfeedItemTextliveBlock.copy(textlivesTextliveTextpostBlock, newsfeedNewsfeedItemType, userId2, i11, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TextlivesTextliveTextpostBlock getTextliveTextpostBlock() {
            return this.textliveTextpostBlock;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component4, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedItemTextliveBlock copy(@NotNull TextlivesTextliveTextpostBlock textliveTextpostBlock, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(textliveTextpostBlock, "textliveTextpostBlock");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemTextliveBlock(textliveTextpostBlock, type, sourceId, date, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemTextliveBlock)) {
                return false;
            }
            NewsfeedItemTextliveBlock newsfeedItemTextliveBlock = (NewsfeedItemTextliveBlock) other;
            return Intrinsics.areEqual(this.textliveTextpostBlock, newsfeedItemTextliveBlock.textliveTextpostBlock) && this.type == newsfeedItemTextliveBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemTextliveBlock.sourceId) && this.date == newsfeedItemTextliveBlock.date && Intrinsics.areEqual(this.trackCode, newsfeedItemTextliveBlock.trackCode);
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final TextlivesTextliveTextpostBlock getTextliveTextpostBlock() {
            return this.textliveTextpostBlock;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((this.textliveTextpostBlock.hashCode() * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.trackCode;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemTextliveBlock(textliveTextpostBlock=" + this.textliveTextpostBlock + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemTextliveBlock(@NotNull TextlivesTextliveTextpostBlock textliveTextpostBlock, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(textliveTextpostBlock, "textliveTextpostBlock");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.textliveTextpostBlock = textliveTextpostBlock;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.trackCode = str;
        }
    }

    @Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003JS\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemTopic;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "postId", "", "text", "", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "comments", "Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "(ILjava/lang/String;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;)V", "getComments", "()Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "getDate", "()I", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "getPostId", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getText", "()Ljava/lang/String;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemTopic extends NewsfeedNewsfeedItem {

        @SerializedName("comments")
        @Nullable
        private final BaseCommentsInfo comments;

        @SerializedName("date")
        private final int date;

        @SerializedName("likes")
        @Nullable
        private final BaseLikesInfo likes;

        @SerializedName("post_id")
        private final int postId;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("text")
        @NotNull
        private final String text;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemTopic(int i11, String str, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i12, BaseCommentsInfo baseCommentsInfo, BaseLikesInfo baseLikesInfo, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, str, newsfeedNewsfeedItemType, userId, i12, (i13 & 32) != 0 ? null : baseCommentsInfo, (i13 & 64) != 0 ? null : baseLikesInfo);
        }

        public static /* synthetic */ NewsfeedItemTopic copy$default(NewsfeedItemTopic newsfeedItemTopic, int i11, String str, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i12, BaseCommentsInfo baseCommentsInfo, BaseLikesInfo baseLikesInfo, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = newsfeedItemTopic.postId;
            }
            if ((i13 & 2) != 0) {
                str = newsfeedItemTopic.text;
            }
            if ((i13 & 4) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemTopic.type;
            }
            if ((i13 & 8) != 0) {
                userId = newsfeedItemTopic.sourceId;
            }
            if ((i13 & 16) != 0) {
                i12 = newsfeedItemTopic.date;
            }
            if ((i13 & 32) != 0) {
                baseCommentsInfo = newsfeedItemTopic.comments;
            }
            if ((i13 & 64) != 0) {
                baseLikesInfo = newsfeedItemTopic.likes;
            }
            BaseCommentsInfo baseCommentsInfo2 = baseCommentsInfo;
            BaseLikesInfo baseLikesInfo2 = baseLikesInfo;
            int i14 = i12;
            NewsfeedNewsfeedItemType newsfeedNewsfeedItemType2 = newsfeedNewsfeedItemType;
            return newsfeedItemTopic.copy(i11, str, newsfeedNewsfeedItemType2, userId, i14, baseCommentsInfo2, baseLikesInfo2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getPostId() {
            return this.postId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component5, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final BaseCommentsInfo getComments() {
            return this.comments;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final BaseLikesInfo getLikes() {
            return this.likes;
        }

        @NotNull
        public final NewsfeedItemTopic copy(int postId, @NotNull String text, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable BaseCommentsInfo comments, @Nullable BaseLikesInfo likes) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemTopic(postId, text, type, sourceId, date, comments, likes);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemTopic)) {
                return false;
            }
            NewsfeedItemTopic newsfeedItemTopic = (NewsfeedItemTopic) other;
            return this.postId == newsfeedItemTopic.postId && Intrinsics.areEqual(this.text, newsfeedItemTopic.text) && this.type == newsfeedItemTopic.type && Intrinsics.areEqual(this.sourceId, newsfeedItemTopic.sourceId) && this.date == newsfeedItemTopic.date && Intrinsics.areEqual(this.comments, newsfeedItemTopic.comments) && Intrinsics.areEqual(this.likes, newsfeedItemTopic.likes);
        }

        @Nullable
        public final BaseCommentsInfo getComments() {
            return this.comments;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final BaseLikesInfo getLikes() {
            return this.likes;
        }

        public final int getPostId() {
            return this.postId;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.postId * 31) + this.text.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            BaseCommentsInfo baseCommentsInfo = this.comments;
            int iHashCode2 = (iHashCode + (baseCommentsInfo == null ? 0 : baseCommentsInfo.hashCode())) * 31;
            BaseLikesInfo baseLikesInfo = this.likes;
            return iHashCode2 + (baseLikesInfo != null ? baseLikesInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemTopic(postId=" + this.postId + ", text=" + this.text + ", type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", comments=" + this.comments + ", likes=" + this.likes + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemTopic(int i11, @NotNull String text, @NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i12, @Nullable BaseCommentsInfo baseCommentsInfo, @Nullable BaseLikesInfo baseLikesInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.postId = i11;
            this.text = text;
            this.type = type;
            this.sourceId = sourceId;
            this.date = i12;
            this.comments = baseCommentsInfo;
            this.likes = baseLikesInfo;
        }
    }

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJD\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideo;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "video", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemVideoVideo;", "carouselOffset", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemVideoVideo;Ljava/lang/Integer;)V", "getCarouselOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate", "()I", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "getVideo", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemVideoVideo;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemVideoVideo;Ljava/lang/Integer;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideo;", "equals", "", "other", "", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemVideo extends NewsfeedNewsfeedItem {

        @SerializedName("carousel_offset")
        @Nullable
        private final Integer carouselOffset;

        @SerializedName("date")
        private final int date;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        @SerializedName("video")
        @Nullable
        private final NewsfeedItemVideoVideo video;

        public /* synthetic */ NewsfeedItemVideo(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemVideoVideo newsfeedItemVideoVideo, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : newsfeedItemVideoVideo, (i12 & 16) != 0 ? null : num);
        }

        public static /* synthetic */ NewsfeedItemVideo copy$default(NewsfeedItemVideo newsfeedItemVideo, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemVideoVideo newsfeedItemVideoVideo, Integer num, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemVideo.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemVideo.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemVideo.date;
            }
            if ((i12 & 8) != 0) {
                newsfeedItemVideoVideo = newsfeedItemVideo.video;
            }
            if ((i12 & 16) != 0) {
                num = newsfeedItemVideo.carouselOffset;
            }
            Integer num2 = num;
            int i13 = i11;
            return newsfeedItemVideo.copy(newsfeedNewsfeedItemType, userId, i13, newsfeedItemVideoVideo, num2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final NewsfeedItemVideoVideo getVideo() {
            return this.video;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        @NotNull
        public final NewsfeedItemVideo copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable NewsfeedItemVideoVideo video, @Nullable Integer carouselOffset) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemVideo(type, sourceId, date, video, carouselOffset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemVideo)) {
                return false;
            }
            NewsfeedItemVideo newsfeedItemVideo = (NewsfeedItemVideo) other;
            return this.type == newsfeedItemVideo.type && Intrinsics.areEqual(this.sourceId, newsfeedItemVideo.sourceId) && this.date == newsfeedItemVideo.date && Intrinsics.areEqual(this.video, newsfeedItemVideo.video) && Intrinsics.areEqual(this.carouselOffset, newsfeedItemVideo.carouselOffset);
        }

        @Nullable
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @Nullable
        public final NewsfeedItemVideoVideo getVideo() {
            return this.video;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            NewsfeedItemVideoVideo newsfeedItemVideoVideo = this.video;
            int iHashCode2 = (iHashCode + (newsfeedItemVideoVideo == null ? 0 : newsfeedItemVideoVideo.hashCode())) * 31;
            Integer num = this.carouselOffset;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemVideo(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", video=" + this.video + ", carouselOffset=" + this.carouselOffset + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemVideo(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable NewsfeedItemVideoVideo newsfeedItemVideoVideo, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.video = newsfeedItemVideoVideo;
            this.carouselOffset = num;
        }
    }

    @Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003Ju\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0007HÖ\u0001J\t\u00101\u001a\u00020\tHÖ\u0001R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideoPostcardBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", ShareConstants.SHARE_TITLE, "", "description", "privacyText", "trackCode", "item", "Lcom/vk/sdk/api/video/dto/VideoVideoFull;", "buttons", "", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/video/dto/VideoVideoFull;Ljava/util/List;)V", "getButtons", "()Ljava/util/List;", "getDate", "()I", "getDescription", "()Ljava/lang/String;", "getItem", "()Lcom/vk/sdk/api/video/dto/VideoVideoFull;", "getPrivacyText", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemVideoPostcardBlock extends NewsfeedNewsfeedItem {

        @SerializedName("buttons")
        @Nullable
        private final List<BaseLinkButton> buttons;

        @SerializedName("date")
        private final int date;

        @SerializedName("description")
        @Nullable
        private final String description;

        @SerializedName("item")
        @Nullable
        private final VideoVideoFull item;

        @SerializedName("privacy_text")
        @Nullable
        private final String privacyText;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @Nullable
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemVideoPostcardBlock(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, String str3, String str4, VideoVideoFull videoVideoFull, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : str3, (i12 & 64) != 0 ? null : str4, (i12 & 128) != 0 ? null : videoVideoFull, (i12 & 256) != 0 ? null : list);
        }

        public static /* synthetic */ NewsfeedItemVideoPostcardBlock copy$default(NewsfeedItemVideoPostcardBlock newsfeedItemVideoPostcardBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, String str3, String str4, VideoVideoFull videoVideoFull, List list, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemVideoPostcardBlock.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemVideoPostcardBlock.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemVideoPostcardBlock.date;
            }
            if ((i12 & 8) != 0) {
                str = newsfeedItemVideoPostcardBlock.title;
            }
            if ((i12 & 16) != 0) {
                str2 = newsfeedItemVideoPostcardBlock.description;
            }
            if ((i12 & 32) != 0) {
                str3 = newsfeedItemVideoPostcardBlock.privacyText;
            }
            if ((i12 & 64) != 0) {
                str4 = newsfeedItemVideoPostcardBlock.trackCode;
            }
            if ((i12 & 128) != 0) {
                videoVideoFull = newsfeedItemVideoPostcardBlock.item;
            }
            if ((i12 & 256) != 0) {
                list = newsfeedItemVideoPostcardBlock.buttons;
            }
            VideoVideoFull videoVideoFull2 = videoVideoFull;
            List list2 = list;
            String str5 = str3;
            String str6 = str4;
            String str7 = str2;
            int i13 = i11;
            return newsfeedItemVideoPostcardBlock.copy(newsfeedNewsfeedItemType, userId, i13, str, str7, str5, str6, videoVideoFull2, list2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getPrivacyText() {
            return this.privacyText;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final VideoVideoFull getItem() {
            return this.item;
        }

        @Nullable
        public final List<BaseLinkButton> component9() {
            return this.buttons;
        }

        @NotNull
        public final NewsfeedItemVideoPostcardBlock copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String title, @Nullable String description, @Nullable String privacyText, @Nullable String trackCode, @Nullable VideoVideoFull item, @Nullable List<BaseLinkButton> buttons) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemVideoPostcardBlock(type, sourceId, date, title, description, privacyText, trackCode, item, buttons);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemVideoPostcardBlock)) {
                return false;
            }
            NewsfeedItemVideoPostcardBlock newsfeedItemVideoPostcardBlock = (NewsfeedItemVideoPostcardBlock) other;
            return this.type == newsfeedItemVideoPostcardBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemVideoPostcardBlock.sourceId) && this.date == newsfeedItemVideoPostcardBlock.date && Intrinsics.areEqual(this.title, newsfeedItemVideoPostcardBlock.title) && Intrinsics.areEqual(this.description, newsfeedItemVideoPostcardBlock.description) && Intrinsics.areEqual(this.privacyText, newsfeedItemVideoPostcardBlock.privacyText) && Intrinsics.areEqual(this.trackCode, newsfeedItemVideoPostcardBlock.trackCode) && Intrinsics.areEqual(this.item, newsfeedItemVideoPostcardBlock.item) && Intrinsics.areEqual(this.buttons, newsfeedItemVideoPostcardBlock.buttons);
        }

        @Nullable
        public final List<BaseLinkButton> getButtons() {
            return this.buttons;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final VideoVideoFull getItem() {
            return this.item;
        }

        @Nullable
        public final String getPrivacyText() {
            return this.privacyText;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.privacyText;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.trackCode;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            VideoVideoFull videoVideoFull = this.item;
            int iHashCode6 = (iHashCode5 + (videoVideoFull == null ? 0 : videoVideoFull.hashCode())) * 31;
            List<BaseLinkButton> list = this.buttons;
            return iHashCode6 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemVideoPostcardBlock(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", title=" + this.title + ", description=" + this.description + ", privacyText=" + this.privacyText + ", trackCode=" + this.trackCode + ", item=" + this.item + ", buttons=" + this.buttons + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemVideoPostcardBlock(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable VideoVideoFull videoVideoFull, @Nullable List<BaseLinkButton> list) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.title = str;
            this.description = str2;
            this.privacyText = str3;
            this.trackCode = str4;
            this.item = videoVideoFull;
            this.buttons = list;
        }
    }

    @Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020\tHÖ\u0001R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemVideosForYouBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", ShareConstants.SHARE_TITLE, "", "trackCode", "items", "", "Lcom/vk/sdk/api/video/dto/VideoVideoFull;", "nextFrom", "button", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;)V", "getButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getDate", "()I", "getItems", "()Ljava/util/List;", "getNextFrom", "()Ljava/lang/String;", "getSourceId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemVideosForYouBlock extends NewsfeedNewsfeedItem {

        @SerializedName("button")
        @Nullable
        private final BaseLinkButton button;

        @SerializedName("date")
        private final int date;

        @SerializedName("items")
        @Nullable
        private final List<VideoVideoFull> items;

        @SerializedName("next_from")
        @Nullable
        private final String nextFrom;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @Nullable
        private final String title;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        public /* synthetic */ NewsfeedItemVideosForYouBlock(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, List list, String str3, BaseLinkButton baseLinkButton, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : list, (i12 & 64) != 0 ? null : str3, (i12 & 128) != 0 ? null : baseLinkButton);
        }

        public static /* synthetic */ NewsfeedItemVideosForYouBlock copy$default(NewsfeedItemVideosForYouBlock newsfeedItemVideosForYouBlock, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, String str, String str2, List list, String str3, BaseLinkButton baseLinkButton, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                newsfeedNewsfeedItemType = newsfeedItemVideosForYouBlock.type;
            }
            if ((i12 & 2) != 0) {
                userId = newsfeedItemVideosForYouBlock.sourceId;
            }
            if ((i12 & 4) != 0) {
                i11 = newsfeedItemVideosForYouBlock.date;
            }
            if ((i12 & 8) != 0) {
                str = newsfeedItemVideosForYouBlock.title;
            }
            if ((i12 & 16) != 0) {
                str2 = newsfeedItemVideosForYouBlock.trackCode;
            }
            if ((i12 & 32) != 0) {
                list = newsfeedItemVideosForYouBlock.items;
            }
            if ((i12 & 64) != 0) {
                str3 = newsfeedItemVideosForYouBlock.nextFrom;
            }
            if ((i12 & 128) != 0) {
                baseLinkButton = newsfeedItemVideosForYouBlock.button;
            }
            String str4 = str3;
            BaseLinkButton baseLinkButton2 = baseLinkButton;
            String str5 = str2;
            List list2 = list;
            return newsfeedItemVideosForYouBlock.copy(newsfeedNewsfeedItemType, userId, i11, str, str5, list2, str4, baseLinkButton2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        public final List<VideoVideoFull> component6() {
            return this.items;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final BaseLinkButton getButton() {
            return this.button;
        }

        @NotNull
        public final NewsfeedItemVideosForYouBlock copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable String title, @Nullable String trackCode, @Nullable List<VideoVideoFull> items, @Nullable String nextFrom, @Nullable BaseLinkButton button) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemVideosForYouBlock(type, sourceId, date, title, trackCode, items, nextFrom, button);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemVideosForYouBlock)) {
                return false;
            }
            NewsfeedItemVideosForYouBlock newsfeedItemVideosForYouBlock = (NewsfeedItemVideosForYouBlock) other;
            return this.type == newsfeedItemVideosForYouBlock.type && Intrinsics.areEqual(this.sourceId, newsfeedItemVideosForYouBlock.sourceId) && this.date == newsfeedItemVideosForYouBlock.date && Intrinsics.areEqual(this.title, newsfeedItemVideosForYouBlock.title) && Intrinsics.areEqual(this.trackCode, newsfeedItemVideosForYouBlock.trackCode) && Intrinsics.areEqual(this.items, newsfeedItemVideosForYouBlock.items) && Intrinsics.areEqual(this.nextFrom, newsfeedItemVideosForYouBlock.nextFrom) && Intrinsics.areEqual(this.button, newsfeedItemVideosForYouBlock.button);
        }

        @Nullable
        public final BaseLinkButton getButton() {
            return this.button;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final List<VideoVideoFull> getItems() {
            return this.items;
        }

        @Nullable
        public final String getNextFrom() {
            return this.nextFrom;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.trackCode;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<VideoVideoFull> list = this.items;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            String str3 = this.nextFrom;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            BaseLinkButton baseLinkButton = this.button;
            return iHashCode5 + (baseLinkButton != null ? baseLinkButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemVideosForYouBlock(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", title=" + this.title + ", trackCode=" + this.trackCode + ", items=" + this.items + ", nextFrom=" + this.nextFrom + ", button=" + this.button + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemVideosForYouBlock(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable String str, @Nullable String str2, @Nullable List<VideoVideoFull> list, @Nullable String str3, @Nullable BaseLinkButton baseLinkButton) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.title = str;
            this.trackCode = str2;
            this.items = list;
            this.nextFrom = str3;
            this.button = baseLinkButton;
        }
    }

    @Metadata(m57990d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bb\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002¡\u0001BÇ\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\f\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;¢\u0006\u0002\u0010<J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010y\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0010\u0010|\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010jJ\u000b\u0010}\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u0010\u0010\u007f\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0002\u0010[J\n\u0010\u0080\u0001\u001a\u00020\u0005HÆ\u0003J\u0012\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\fHÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010%HÆ\u0003J\u0011\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010\u0087\u0001\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0002\u0010[J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0002\u0010[J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010FJ\u0012\u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fHÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u000107HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010;HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010FJ\u0012\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u000fHÆ\u0003JØ\u0003\u0010\u009a\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;HÆ\u0001¢\u0006\u0003\u0010\u009b\u0001J\u0016\u0010\u009c\u0001\u001a\u00020!2\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001HÖ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0007HÖ\u0001J\n\u0010 \u0001\u001a\u00020\u001eHÖ\u0001R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010BR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010BR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010@R\u0018\u0010$\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u001a\u0010&\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bS\u0010FR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0018\u0010'\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010NR\u0018\u0010(\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010>R\u001a\u0010*\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bZ\u0010FR\u001a\u0010+\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\\\u001a\u0004\b+\u0010[R\u001a\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\\\u001a\u0004\b \u0010[R\u001a\u0010,\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\\\u001a\u0004\b,\u0010[R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\b\u0015\u0010FR\u0018\u0010-\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010BR\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010NR\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010@R\u001a\u00100\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bb\u0010FR\u0018\u00102\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0018\u00104\u001a\u0004\u0018\u0001058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0018\u00106\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010hR\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010k\u001a\u0004\bi\u0010jR\u0018\u00108\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010NR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010NR\u0018\u00109\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010>R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u0018\u0010:\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010t¨\u0006¢\u0001"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "sourceId", "Lcom/vk/dto/common/id/UserId;", "date", "", "feedback", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemWallpostFeedback;", "carouselOffset", "copyHistory", "", "Lcom/vk/sdk/api/wall/dto/WallWallpostFull;", "canEdit", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "createdBy", "canDelete", "canPin", "donut", "Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;", "isPinned", "comments", "Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "markedAsAds", "topicId", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost$TopicId;", "shortTextRate", "", "hash", "", "accessKey", "isDeleted", "", "attachments", "Lcom/vk/sdk/api/wall/dto/WallWallpostAttachment;", "copyright", "Lcom/vk/sdk/api/wall/dto/WallPostCopyright;", "edited", "fromId", "geo", "Lcom/vk/sdk/api/wall/dto/WallGeo;", "id", "isArchived", "isFavorite", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "ownerId", "postId", "parentsStack", "postSource", "Lcom/vk/sdk/api/wall/dto/WallPostSource;", "postType", "Lcom/vk/sdk/api/wall/dto/WallPostType;", "reposts", "Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "signerId", "text", "views", "Lcom/vk/sdk/api/wall/dto/WallViews;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemWallpostFeedback;Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost$TopicId;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostCopyright;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/wall/dto/WallGeo;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostSource;Lcom/vk/sdk/api/wall/dto/WallPostType;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/wall/dto/WallViews;)V", "getAccessKey", "()Ljava/lang/String;", "getAttachments", "()Ljava/util/List;", "getCanDelete", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCanEdit", "getCanPin", "getCarouselOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getComments", "()Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "getCopyHistory", "getCopyright", "()Lcom/vk/sdk/api/wall/dto/WallPostCopyright;", "getCreatedBy", "()Lcom/vk/dto/common/id/UserId;", "getDate", "()I", "getDonut", "()Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;", "getEdited", "getFeedback", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemWallpostFeedback;", "getFromId", "getGeo", "()Lcom/vk/sdk/api/wall/dto/WallGeo;", "getHash", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "getMarkedAsAds", "getOwnerId", "getParentsStack", "getPostId", "getPostSource", "()Lcom/vk/sdk/api/wall/dto/WallPostSource;", "getPostType", "()Lcom/vk/sdk/api/wall/dto/WallPostType;", "getReposts", "()Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "getShortTextRate", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSignerId", "getSourceId", "getText", "getTopicId", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost$TopicId;", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;", "getViews", "()Lcom/vk/sdk/api/wall/dto/WallViews;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItemType;Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/newsfeed/dto/NewsfeedItemWallpostFeedback;Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost$TopicId;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostCopyright;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/wall/dto/WallGeo;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostSource;Lcom/vk/sdk/api/wall/dto/WallPostType;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/wall/dto/WallViews;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost;", "equals", "other", "", "hashCode", "toString", "TopicId", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemWallpost extends NewsfeedNewsfeedItem {

        @SerializedName("access_key")
        @Nullable
        private final String accessKey;

        @SerializedName("attachments")
        @Nullable
        private final List<WallWallpostAttachment> attachments;

        @SerializedName("can_delete")
        @Nullable
        private final BaseBoolInt canDelete;

        @SerializedName("can_edit")
        @Nullable
        private final BaseBoolInt canEdit;

        @SerializedName("can_pin")
        @Nullable
        private final BaseBoolInt canPin;

        @SerializedName("carousel_offset")
        @Nullable
        private final Integer carouselOffset;

        @SerializedName("comments")
        @Nullable
        private final BaseCommentsInfo comments;

        @SerializedName("copy_history")
        @Nullable
        private final List<WallWallpostFull> copyHistory;

        @SerializedName("copyright")
        @Nullable
        private final WallPostCopyright copyright;

        @SerializedName("created_by")
        @Nullable
        private final UserId createdBy;

        @SerializedName("date")
        private final int date;

        @SerializedName("donut")
        @Nullable
        private final WallWallpostDonut donut;

        @SerializedName("edited")
        @Nullable
        private final Integer edited;

        @SerializedName("feedback")
        @Nullable
        private final NewsfeedItemWallpostFeedback feedback;

        @SerializedName("from_id")
        @Nullable
        private final UserId fromId;

        @SerializedName("geo")
        @Nullable
        private final WallGeo geo;

        @SerializedName("hash")
        @Nullable
        private final String hash;

        @SerializedName("id")
        @Nullable
        private final Integer id;

        @SerializedName("is_archived")
        @Nullable
        private final Boolean isArchived;

        @SerializedName("is_deleted")
        @Nullable
        private final Boolean isDeleted;

        @SerializedName("is_favorite")
        @Nullable
        private final Boolean isFavorite;

        @SerializedName("is_pinned")
        @Nullable
        private final Integer isPinned;

        @SerializedName("likes")
        @Nullable
        private final BaseLikesInfo likes;

        @SerializedName("marked_as_ads")
        @Nullable
        private final BaseBoolInt markedAsAds;

        @SerializedName(ABDataObject.COLUMN_OWNER_ID)
        @Nullable
        private final UserId ownerId;

        @SerializedName("parents_stack")
        @Nullable
        private final List<Integer> parentsStack;

        @SerializedName("post_id")
        @Nullable
        private final Integer postId;

        @SerializedName("post_source")
        @Nullable
        private final WallPostSource postSource;

        @SerializedName("post_type")
        @Nullable
        private final WallPostType postType;

        @SerializedName("reposts")
        @Nullable
        private final BaseRepostsInfo reposts;

        @SerializedName("short_text_rate")
        @Nullable
        private final Float shortTextRate;

        @SerializedName("signer_id")
        @Nullable
        private final UserId signerId;

        @SerializedName("source_id")
        @NotNull
        private final UserId sourceId;

        @SerializedName("text")
        @Nullable
        private final String text;

        @SerializedName("topic_id")
        @Nullable
        private final TopicId topicId;

        @SerializedName("type")
        @NotNull
        private final NewsfeedNewsfeedItemType type;

        @SerializedName("views")
        @Nullable
        private final WallViews views;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWallpost$TopicId;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "EMPTY_TOPIC", "ART", "IT", "GAMES", "MUSIC", "PHOTO", "SCIENCE_AND_TECH", "SPORT", "TRAVEL", "TV_AND_CINEMA", "HUMOR", "FASHION", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum TopicId {
            EMPTY_TOPIC(0),
            ART(1),
            IT(7),
            GAMES(12),
            MUSIC(16),
            PHOTO(19),
            SCIENCE_AND_TECH(21),
            SPORT(23),
            TRAVEL(25),
            TV_AND_CINEMA(26),
            HUMOR(32),
            FASHION(43);

            private final int value;

            TopicId(int i11) {
                this.value = i11;
            }

            public final int getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemWallpost(NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemWallpostFeedback newsfeedItemWallpostFeedback, Integer num, List list, BaseBoolInt baseBoolInt, UserId userId2, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, WallWallpostDonut wallWallpostDonut, Integer num2, BaseCommentsInfo baseCommentsInfo, BaseBoolInt baseBoolInt4, TopicId topicId, Float f11, String str, String str2, Boolean bool, List list2, WallPostCopyright wallPostCopyright, Integer num3, UserId userId3, WallGeo wallGeo, Integer num4, Boolean bool2, Boolean bool3, BaseLikesInfo baseLikesInfo, UserId userId4, Integer num5, List list3, WallPostSource wallPostSource, WallPostType wallPostType, BaseRepostsInfo baseRepostsInfo, UserId userId5, String str3, WallViews wallViews, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(newsfeedNewsfeedItemType, userId, i11, (i12 & 8) != 0 ? null : newsfeedItemWallpostFeedback, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : list, (i12 & 64) != 0 ? null : baseBoolInt, (i12 & 128) != 0 ? null : userId2, (i12 & 256) != 0 ? null : baseBoolInt2, (i12 & 512) != 0 ? null : baseBoolInt3, (i12 & 1024) != 0 ? null : wallWallpostDonut, (i12 & 2048) != 0 ? null : num2, (i12 & 4096) != 0 ? null : baseCommentsInfo, (i12 & 8192) != 0 ? null : baseBoolInt4, (i12 & 16384) != 0 ? null : topicId, (32768 & i12) != 0 ? null : f11, (65536 & i12) != 0 ? null : str, (131072 & i12) != 0 ? null : str2, (262144 & i12) != 0 ? null : bool, (524288 & i12) != 0 ? null : list2, (1048576 & i12) != 0 ? null : wallPostCopyright, (2097152 & i12) != 0 ? null : num3, (4194304 & i12) != 0 ? null : userId3, (8388608 & i12) != 0 ? null : wallGeo, (16777216 & i12) != 0 ? null : num4, (33554432 & i12) != 0 ? null : bool2, (67108864 & i12) != 0 ? null : bool3, (134217728 & i12) != 0 ? null : baseLikesInfo, (268435456 & i12) != 0 ? null : userId4, (536870912 & i12) != 0 ? null : num5, (1073741824 & i12) != 0 ? null : list3, (i12 & Integer.MIN_VALUE) != 0 ? null : wallPostSource, (i13 & 1) != 0 ? null : wallPostType, (i13 & 2) != 0 ? null : baseRepostsInfo, (i13 & 4) != 0 ? null : userId5, (i13 & 8) != 0 ? null : str3, (i13 & 16) != 0 ? null : wallViews);
        }

        public static /* synthetic */ NewsfeedItemWallpost copy$default(NewsfeedItemWallpost newsfeedItemWallpost, NewsfeedNewsfeedItemType newsfeedNewsfeedItemType, UserId userId, int i11, NewsfeedItemWallpostFeedback newsfeedItemWallpostFeedback, Integer num, List list, BaseBoolInt baseBoolInt, UserId userId2, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, WallWallpostDonut wallWallpostDonut, Integer num2, BaseCommentsInfo baseCommentsInfo, BaseBoolInt baseBoolInt4, TopicId topicId, Float f11, String str, String str2, Boolean bool, List list2, WallPostCopyright wallPostCopyright, Integer num3, UserId userId3, WallGeo wallGeo, Integer num4, Boolean bool2, Boolean bool3, BaseLikesInfo baseLikesInfo, UserId userId4, Integer num5, List list3, WallPostSource wallPostSource, WallPostType wallPostType, BaseRepostsInfo baseRepostsInfo, UserId userId5, String str3, WallViews wallViews, int i12, int i13, Object obj) {
            WallViews wallViews2;
            String str4;
            WallPostCopyright wallPostCopyright2;
            Integer num6;
            UserId userId6;
            WallGeo wallGeo2;
            Integer num7;
            Boolean bool4;
            Boolean bool5;
            BaseLikesInfo baseLikesInfo2;
            UserId userId7;
            Integer num8;
            List list4;
            WallPostSource wallPostSource2;
            WallPostType wallPostType2;
            BaseRepostsInfo baseRepostsInfo2;
            UserId userId8;
            TopicId topicId2;
            List list5;
            BaseBoolInt baseBoolInt5;
            UserId userId9;
            BaseBoolInt baseBoolInt6;
            BaseBoolInt baseBoolInt7;
            WallWallpostDonut wallWallpostDonut2;
            Integer num9;
            BaseCommentsInfo baseCommentsInfo2;
            BaseBoolInt baseBoolInt8;
            Float f12;
            String str5;
            String str6;
            Boolean bool6;
            List list6;
            UserId userId10;
            int i14;
            NewsfeedItemWallpostFeedback newsfeedItemWallpostFeedback2;
            Integer num10;
            NewsfeedNewsfeedItemType newsfeedNewsfeedItemType2 = (i12 & 1) != 0 ? newsfeedItemWallpost.type : newsfeedNewsfeedItemType;
            UserId userId11 = (i12 & 2) != 0 ? newsfeedItemWallpost.sourceId : userId;
            int i15 = (i12 & 4) != 0 ? newsfeedItemWallpost.date : i11;
            NewsfeedItemWallpostFeedback newsfeedItemWallpostFeedback3 = (i12 & 8) != 0 ? newsfeedItemWallpost.feedback : newsfeedItemWallpostFeedback;
            Integer num11 = (i12 & 16) != 0 ? newsfeedItemWallpost.carouselOffset : num;
            List list7 = (i12 & 32) != 0 ? newsfeedItemWallpost.copyHistory : list;
            BaseBoolInt baseBoolInt9 = (i12 & 64) != 0 ? newsfeedItemWallpost.canEdit : baseBoolInt;
            UserId userId12 = (i12 & 128) != 0 ? newsfeedItemWallpost.createdBy : userId2;
            BaseBoolInt baseBoolInt10 = (i12 & 256) != 0 ? newsfeedItemWallpost.canDelete : baseBoolInt2;
            BaseBoolInt baseBoolInt11 = (i12 & 512) != 0 ? newsfeedItemWallpost.canPin : baseBoolInt3;
            WallWallpostDonut wallWallpostDonut3 = (i12 & 1024) != 0 ? newsfeedItemWallpost.donut : wallWallpostDonut;
            Integer num12 = (i12 & 2048) != 0 ? newsfeedItemWallpost.isPinned : num2;
            BaseCommentsInfo baseCommentsInfo3 = (i12 & 4096) != 0 ? newsfeedItemWallpost.comments : baseCommentsInfo;
            BaseBoolInt baseBoolInt12 = (i12 & 8192) != 0 ? newsfeedItemWallpost.markedAsAds : baseBoolInt4;
            NewsfeedNewsfeedItemType newsfeedNewsfeedItemType3 = newsfeedNewsfeedItemType2;
            TopicId topicId3 = (i12 & 16384) != 0 ? newsfeedItemWallpost.topicId : topicId;
            Float f13 = (i12 & 32768) != 0 ? newsfeedItemWallpost.shortTextRate : f11;
            String str7 = (i12 & 65536) != 0 ? newsfeedItemWallpost.hash : str;
            String str8 = (i12 & 131072) != 0 ? newsfeedItemWallpost.accessKey : str2;
            Boolean bool7 = (i12 & 262144) != 0 ? newsfeedItemWallpost.isDeleted : bool;
            List list8 = (i12 & 524288) != 0 ? newsfeedItemWallpost.attachments : list2;
            WallPostCopyright wallPostCopyright3 = (i12 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? newsfeedItemWallpost.copyright : wallPostCopyright;
            Integer num13 = (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? newsfeedItemWallpost.edited : num3;
            UserId userId13 = (i12 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? newsfeedItemWallpost.fromId : userId3;
            WallGeo wallGeo3 = (i12 & 8388608) != 0 ? newsfeedItemWallpost.geo : wallGeo;
            Integer num14 = (i12 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? newsfeedItemWallpost.id : num4;
            Boolean bool8 = (i12 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? newsfeedItemWallpost.isArchived : bool2;
            Boolean bool9 = (i12 & 67108864) != 0 ? newsfeedItemWallpost.isFavorite : bool3;
            BaseLikesInfo baseLikesInfo3 = (i12 & 134217728) != 0 ? newsfeedItemWallpost.likes : baseLikesInfo;
            UserId userId14 = (i12 & 268435456) != 0 ? newsfeedItemWallpost.ownerId : userId4;
            Integer num15 = (i12 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? newsfeedItemWallpost.postId : num5;
            List list9 = (i12 & UCCore.VERIFY_POLICY_QUICK) != 0 ? newsfeedItemWallpost.parentsStack : list3;
            WallPostSource wallPostSource3 = (i12 & Integer.MIN_VALUE) != 0 ? newsfeedItemWallpost.postSource : wallPostSource;
            WallPostType wallPostType3 = (i13 & 1) != 0 ? newsfeedItemWallpost.postType : wallPostType;
            BaseRepostsInfo baseRepostsInfo3 = (i13 & 2) != 0 ? newsfeedItemWallpost.reposts : baseRepostsInfo;
            UserId userId15 = (i13 & 4) != 0 ? newsfeedItemWallpost.signerId : userId5;
            String str9 = (i13 & 8) != 0 ? newsfeedItemWallpost.text : str3;
            if ((i13 & 16) != 0) {
                str4 = str9;
                wallViews2 = newsfeedItemWallpost.views;
                num6 = num13;
                userId6 = userId13;
                wallGeo2 = wallGeo3;
                num7 = num14;
                bool4 = bool8;
                bool5 = bool9;
                baseLikesInfo2 = baseLikesInfo3;
                userId7 = userId14;
                num8 = num15;
                list4 = list9;
                wallPostSource2 = wallPostSource3;
                wallPostType2 = wallPostType3;
                baseRepostsInfo2 = baseRepostsInfo3;
                userId8 = userId15;
                topicId2 = topicId3;
                baseBoolInt5 = baseBoolInt9;
                userId9 = userId12;
                baseBoolInt6 = baseBoolInt10;
                baseBoolInt7 = baseBoolInt11;
                wallWallpostDonut2 = wallWallpostDonut3;
                num9 = num12;
                baseCommentsInfo2 = baseCommentsInfo3;
                baseBoolInt8 = baseBoolInt12;
                f12 = f13;
                str5 = str7;
                str6 = str8;
                bool6 = bool7;
                list6 = list8;
                wallPostCopyright2 = wallPostCopyright3;
                userId10 = userId11;
                i14 = i15;
                newsfeedItemWallpostFeedback2 = newsfeedItemWallpostFeedback3;
                num10 = num11;
                list5 = list7;
            } else {
                wallViews2 = wallViews;
                str4 = str9;
                wallPostCopyright2 = wallPostCopyright3;
                num6 = num13;
                userId6 = userId13;
                wallGeo2 = wallGeo3;
                num7 = num14;
                bool4 = bool8;
                bool5 = bool9;
                baseLikesInfo2 = baseLikesInfo3;
                userId7 = userId14;
                num8 = num15;
                list4 = list9;
                wallPostSource2 = wallPostSource3;
                wallPostType2 = wallPostType3;
                baseRepostsInfo2 = baseRepostsInfo3;
                userId8 = userId15;
                topicId2 = topicId3;
                list5 = list7;
                baseBoolInt5 = baseBoolInt9;
                userId9 = userId12;
                baseBoolInt6 = baseBoolInt10;
                baseBoolInt7 = baseBoolInt11;
                wallWallpostDonut2 = wallWallpostDonut3;
                num9 = num12;
                baseCommentsInfo2 = baseCommentsInfo3;
                baseBoolInt8 = baseBoolInt12;
                f12 = f13;
                str5 = str7;
                str6 = str8;
                bool6 = bool7;
                list6 = list8;
                userId10 = userId11;
                i14 = i15;
                newsfeedItemWallpostFeedback2 = newsfeedItemWallpostFeedback3;
                num10 = num11;
            }
            return newsfeedItemWallpost.copy(newsfeedNewsfeedItemType3, userId10, i14, newsfeedItemWallpostFeedback2, num10, list5, baseBoolInt5, userId9, baseBoolInt6, baseBoolInt7, wallWallpostDonut2, num9, baseCommentsInfo2, baseBoolInt8, topicId2, f12, str5, str6, bool6, list6, wallPostCopyright2, num6, userId6, wallGeo2, num7, bool4, bool5, baseLikesInfo2, userId7, num8, list4, wallPostSource2, wallPostType2, baseRepostsInfo2, userId8, str4, wallViews2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final BaseBoolInt getCanPin() {
            return this.canPin;
        }

        @Nullable
        /* renamed from: component11, reason: from getter */
        public final WallWallpostDonut getDonut() {
            return this.donut;
        }

        @Nullable
        /* renamed from: component12, reason: from getter */
        public final Integer getIsPinned() {
            return this.isPinned;
        }

        @Nullable
        /* renamed from: component13, reason: from getter */
        public final BaseCommentsInfo getComments() {
            return this.comments;
        }

        @Nullable
        /* renamed from: component14, reason: from getter */
        public final BaseBoolInt getMarkedAsAds() {
            return this.markedAsAds;
        }

        @Nullable
        /* renamed from: component15, reason: from getter */
        public final TopicId getTopicId() {
            return this.topicId;
        }

        @Nullable
        /* renamed from: component16, reason: from getter */
        public final Float getShortTextRate() {
            return this.shortTextRate;
        }

        @Nullable
        /* renamed from: component17, reason: from getter */
        public final String getHash() {
            return this.hash;
        }

        @Nullable
        /* renamed from: component18, reason: from getter */
        public final String getAccessKey() {
            return this.accessKey;
        }

        @Nullable
        /* renamed from: component19, reason: from getter */
        public final Boolean getIsDeleted() {
            return this.isDeleted;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final List<WallWallpostAttachment> component20() {
            return this.attachments;
        }

        @Nullable
        /* renamed from: component21, reason: from getter */
        public final WallPostCopyright getCopyright() {
            return this.copyright;
        }

        @Nullable
        /* renamed from: component22, reason: from getter */
        public final Integer getEdited() {
            return this.edited;
        }

        @Nullable
        /* renamed from: component23, reason: from getter */
        public final UserId getFromId() {
            return this.fromId;
        }

        @Nullable
        /* renamed from: component24, reason: from getter */
        public final WallGeo getGeo() {
            return this.geo;
        }

        @Nullable
        /* renamed from: component25, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        @Nullable
        /* renamed from: component26, reason: from getter */
        public final Boolean getIsArchived() {
            return this.isArchived;
        }

        @Nullable
        /* renamed from: component27, reason: from getter */
        public final Boolean getIsFavorite() {
            return this.isFavorite;
        }

        @Nullable
        /* renamed from: component28, reason: from getter */
        public final BaseLikesInfo getLikes() {
            return this.likes;
        }

        @Nullable
        /* renamed from: component29, reason: from getter */
        public final UserId getOwnerId() {
            return this.ownerId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        @Nullable
        /* renamed from: component30, reason: from getter */
        public final Integer getPostId() {
            return this.postId;
        }

        @Nullable
        public final List<Integer> component31() {
            return this.parentsStack;
        }

        @Nullable
        /* renamed from: component32, reason: from getter */
        public final WallPostSource getPostSource() {
            return this.postSource;
        }

        @Nullable
        /* renamed from: component33, reason: from getter */
        public final WallPostType getPostType() {
            return this.postType;
        }

        @Nullable
        /* renamed from: component34, reason: from getter */
        public final BaseRepostsInfo getReposts() {
            return this.reposts;
        }

        @Nullable
        /* renamed from: component35, reason: from getter */
        public final UserId getSignerId() {
            return this.signerId;
        }

        @Nullable
        /* renamed from: component36, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* renamed from: component37, reason: from getter */
        public final WallViews getViews() {
            return this.views;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final NewsfeedItemWallpostFeedback getFeedback() {
            return this.feedback;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        @Nullable
        public final List<WallWallpostFull> component6() {
            return this.copyHistory;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final BaseBoolInt getCanEdit() {
            return this.canEdit;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final UserId getCreatedBy() {
            return this.createdBy;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final BaseBoolInt getCanDelete() {
            return this.canDelete;
        }

        @NotNull
        public final NewsfeedItemWallpost copy(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int date, @Nullable NewsfeedItemWallpostFeedback feedback, @Nullable Integer carouselOffset, @Nullable List<WallWallpostFull> copyHistory, @Nullable BaseBoolInt canEdit, @Nullable UserId createdBy, @Nullable BaseBoolInt canDelete, @Nullable BaseBoolInt canPin, @Nullable WallWallpostDonut donut, @Nullable Integer isPinned, @Nullable BaseCommentsInfo comments, @Nullable BaseBoolInt markedAsAds, @Nullable TopicId topicId, @Nullable Float shortTextRate, @Nullable String hash, @Nullable String accessKey, @Nullable Boolean isDeleted, @Nullable List<WallWallpostAttachment> attachments, @Nullable WallPostCopyright copyright, @Nullable Integer edited, @Nullable UserId fromId, @Nullable WallGeo geo, @Nullable Integer id2, @Nullable Boolean isArchived, @Nullable Boolean isFavorite, @Nullable BaseLikesInfo likes, @Nullable UserId ownerId, @Nullable Integer postId, @Nullable List<Integer> parentsStack, @Nullable WallPostSource postSource, @Nullable WallPostType postType, @Nullable BaseRepostsInfo reposts, @Nullable UserId signerId, @Nullable String text, @Nullable WallViews views) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new NewsfeedItemWallpost(type, sourceId, date, feedback, carouselOffset, copyHistory, canEdit, createdBy, canDelete, canPin, donut, isPinned, comments, markedAsAds, topicId, shortTextRate, hash, accessKey, isDeleted, attachments, copyright, edited, fromId, geo, id2, isArchived, isFavorite, likes, ownerId, postId, parentsStack, postSource, postType, reposts, signerId, text, views);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemWallpost)) {
                return false;
            }
            NewsfeedItemWallpost newsfeedItemWallpost = (NewsfeedItemWallpost) other;
            return this.type == newsfeedItemWallpost.type && Intrinsics.areEqual(this.sourceId, newsfeedItemWallpost.sourceId) && this.date == newsfeedItemWallpost.date && Intrinsics.areEqual(this.feedback, newsfeedItemWallpost.feedback) && Intrinsics.areEqual(this.carouselOffset, newsfeedItemWallpost.carouselOffset) && Intrinsics.areEqual(this.copyHistory, newsfeedItemWallpost.copyHistory) && this.canEdit == newsfeedItemWallpost.canEdit && Intrinsics.areEqual(this.createdBy, newsfeedItemWallpost.createdBy) && this.canDelete == newsfeedItemWallpost.canDelete && this.canPin == newsfeedItemWallpost.canPin && Intrinsics.areEqual(this.donut, newsfeedItemWallpost.donut) && Intrinsics.areEqual(this.isPinned, newsfeedItemWallpost.isPinned) && Intrinsics.areEqual(this.comments, newsfeedItemWallpost.comments) && this.markedAsAds == newsfeedItemWallpost.markedAsAds && this.topicId == newsfeedItemWallpost.topicId && Intrinsics.areEqual((Object) this.shortTextRate, (Object) newsfeedItemWallpost.shortTextRate) && Intrinsics.areEqual(this.hash, newsfeedItemWallpost.hash) && Intrinsics.areEqual(this.accessKey, newsfeedItemWallpost.accessKey) && Intrinsics.areEqual(this.isDeleted, newsfeedItemWallpost.isDeleted) && Intrinsics.areEqual(this.attachments, newsfeedItemWallpost.attachments) && Intrinsics.areEqual(this.copyright, newsfeedItemWallpost.copyright) && Intrinsics.areEqual(this.edited, newsfeedItemWallpost.edited) && Intrinsics.areEqual(this.fromId, newsfeedItemWallpost.fromId) && Intrinsics.areEqual(this.geo, newsfeedItemWallpost.geo) && Intrinsics.areEqual(this.id, newsfeedItemWallpost.id) && Intrinsics.areEqual(this.isArchived, newsfeedItemWallpost.isArchived) && Intrinsics.areEqual(this.isFavorite, newsfeedItemWallpost.isFavorite) && Intrinsics.areEqual(this.likes, newsfeedItemWallpost.likes) && Intrinsics.areEqual(this.ownerId, newsfeedItemWallpost.ownerId) && Intrinsics.areEqual(this.postId, newsfeedItemWallpost.postId) && Intrinsics.areEqual(this.parentsStack, newsfeedItemWallpost.parentsStack) && Intrinsics.areEqual(this.postSource, newsfeedItemWallpost.postSource) && this.postType == newsfeedItemWallpost.postType && Intrinsics.areEqual(this.reposts, newsfeedItemWallpost.reposts) && Intrinsics.areEqual(this.signerId, newsfeedItemWallpost.signerId) && Intrinsics.areEqual(this.text, newsfeedItemWallpost.text) && Intrinsics.areEqual(this.views, newsfeedItemWallpost.views);
        }

        @Nullable
        public final String getAccessKey() {
            return this.accessKey;
        }

        @Nullable
        public final List<WallWallpostAttachment> getAttachments() {
            return this.attachments;
        }

        @Nullable
        public final BaseBoolInt getCanDelete() {
            return this.canDelete;
        }

        @Nullable
        public final BaseBoolInt getCanEdit() {
            return this.canEdit;
        }

        @Nullable
        public final BaseBoolInt getCanPin() {
            return this.canPin;
        }

        @Nullable
        public final Integer getCarouselOffset() {
            return this.carouselOffset;
        }

        @Nullable
        public final BaseCommentsInfo getComments() {
            return this.comments;
        }

        @Nullable
        public final List<WallWallpostFull> getCopyHistory() {
            return this.copyHistory;
        }

        @Nullable
        public final WallPostCopyright getCopyright() {
            return this.copyright;
        }

        @Nullable
        public final UserId getCreatedBy() {
            return this.createdBy;
        }

        public final int getDate() {
            return this.date;
        }

        @Nullable
        public final WallWallpostDonut getDonut() {
            return this.donut;
        }

        @Nullable
        public final Integer getEdited() {
            return this.edited;
        }

        @Nullable
        public final NewsfeedItemWallpostFeedback getFeedback() {
            return this.feedback;
        }

        @Nullable
        public final UserId getFromId() {
            return this.fromId;
        }

        @Nullable
        public final WallGeo getGeo() {
            return this.geo;
        }

        @Nullable
        public final String getHash() {
            return this.hash;
        }

        @Nullable
        public final Integer getId() {
            return this.id;
        }

        @Nullable
        public final BaseLikesInfo getLikes() {
            return this.likes;
        }

        @Nullable
        public final BaseBoolInt getMarkedAsAds() {
            return this.markedAsAds;
        }

        @Nullable
        public final UserId getOwnerId() {
            return this.ownerId;
        }

        @Nullable
        public final List<Integer> getParentsStack() {
            return this.parentsStack;
        }

        @Nullable
        public final Integer getPostId() {
            return this.postId;
        }

        @Nullable
        public final WallPostSource getPostSource() {
            return this.postSource;
        }

        @Nullable
        public final WallPostType getPostType() {
            return this.postType;
        }

        @Nullable
        public final BaseRepostsInfo getReposts() {
            return this.reposts;
        }

        @Nullable
        public final Float getShortTextRate() {
            return this.shortTextRate;
        }

        @Nullable
        public final UserId getSignerId() {
            return this.signerId;
        }

        @NotNull
        public final UserId getSourceId() {
            return this.sourceId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final TopicId getTopicId() {
            return this.topicId;
        }

        @NotNull
        public final NewsfeedNewsfeedItemType getType() {
            return this.type;
        }

        @Nullable
        public final WallViews getViews() {
            return this.views;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.sourceId.hashCode()) * 31) + this.date) * 31;
            NewsfeedItemWallpostFeedback newsfeedItemWallpostFeedback = this.feedback;
            int iHashCode2 = (iHashCode + (newsfeedItemWallpostFeedback == null ? 0 : newsfeedItemWallpostFeedback.hashCode())) * 31;
            Integer num = this.carouselOffset;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            List<WallWallpostFull> list = this.copyHistory;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            BaseBoolInt baseBoolInt = this.canEdit;
            int iHashCode5 = (iHashCode4 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
            UserId userId = this.createdBy;
            int iHashCode6 = (iHashCode5 + (userId == null ? 0 : userId.hashCode())) * 31;
            BaseBoolInt baseBoolInt2 = this.canDelete;
            int iHashCode7 = (iHashCode6 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
            BaseBoolInt baseBoolInt3 = this.canPin;
            int iHashCode8 = (iHashCode7 + (baseBoolInt3 == null ? 0 : baseBoolInt3.hashCode())) * 31;
            WallWallpostDonut wallWallpostDonut = this.donut;
            int iHashCode9 = (iHashCode8 + (wallWallpostDonut == null ? 0 : wallWallpostDonut.hashCode())) * 31;
            Integer num2 = this.isPinned;
            int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
            BaseCommentsInfo baseCommentsInfo = this.comments;
            int iHashCode11 = (iHashCode10 + (baseCommentsInfo == null ? 0 : baseCommentsInfo.hashCode())) * 31;
            BaseBoolInt baseBoolInt4 = this.markedAsAds;
            int iHashCode12 = (iHashCode11 + (baseBoolInt4 == null ? 0 : baseBoolInt4.hashCode())) * 31;
            TopicId topicId = this.topicId;
            int iHashCode13 = (iHashCode12 + (topicId == null ? 0 : topicId.hashCode())) * 31;
            Float f11 = this.shortTextRate;
            int iHashCode14 = (iHashCode13 + (f11 == null ? 0 : f11.hashCode())) * 31;
            String str = this.hash;
            int iHashCode15 = (iHashCode14 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.accessKey;
            int iHashCode16 = (iHashCode15 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.isDeleted;
            int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
            List<WallWallpostAttachment> list2 = this.attachments;
            int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
            WallPostCopyright wallPostCopyright = this.copyright;
            int iHashCode19 = (iHashCode18 + (wallPostCopyright == null ? 0 : wallPostCopyright.hashCode())) * 31;
            Integer num3 = this.edited;
            int iHashCode20 = (iHashCode19 + (num3 == null ? 0 : num3.hashCode())) * 31;
            UserId userId2 = this.fromId;
            int iHashCode21 = (iHashCode20 + (userId2 == null ? 0 : userId2.hashCode())) * 31;
            WallGeo wallGeo = this.geo;
            int iHashCode22 = (iHashCode21 + (wallGeo == null ? 0 : wallGeo.hashCode())) * 31;
            Integer num4 = this.id;
            int iHashCode23 = (iHashCode22 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Boolean bool2 = this.isArchived;
            int iHashCode24 = (iHashCode23 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.isFavorite;
            int iHashCode25 = (iHashCode24 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            BaseLikesInfo baseLikesInfo = this.likes;
            int iHashCode26 = (iHashCode25 + (baseLikesInfo == null ? 0 : baseLikesInfo.hashCode())) * 31;
            UserId userId3 = this.ownerId;
            int iHashCode27 = (iHashCode26 + (userId3 == null ? 0 : userId3.hashCode())) * 31;
            Integer num5 = this.postId;
            int iHashCode28 = (iHashCode27 + (num5 == null ? 0 : num5.hashCode())) * 31;
            List<Integer> list3 = this.parentsStack;
            int iHashCode29 = (iHashCode28 + (list3 == null ? 0 : list3.hashCode())) * 31;
            WallPostSource wallPostSource = this.postSource;
            int iHashCode30 = (iHashCode29 + (wallPostSource == null ? 0 : wallPostSource.hashCode())) * 31;
            WallPostType wallPostType = this.postType;
            int iHashCode31 = (iHashCode30 + (wallPostType == null ? 0 : wallPostType.hashCode())) * 31;
            BaseRepostsInfo baseRepostsInfo = this.reposts;
            int iHashCode32 = (iHashCode31 + (baseRepostsInfo == null ? 0 : baseRepostsInfo.hashCode())) * 31;
            UserId userId4 = this.signerId;
            int iHashCode33 = (iHashCode32 + (userId4 == null ? 0 : userId4.hashCode())) * 31;
            String str3 = this.text;
            int iHashCode34 = (iHashCode33 + (str3 == null ? 0 : str3.hashCode())) * 31;
            WallViews wallViews = this.views;
            return iHashCode34 + (wallViews != null ? wallViews.hashCode() : 0);
        }

        @Nullable
        public final Boolean isArchived() {
            return this.isArchived;
        }

        @Nullable
        public final Boolean isDeleted() {
            return this.isDeleted;
        }

        @Nullable
        public final Boolean isFavorite() {
            return this.isFavorite;
        }

        @Nullable
        public final Integer isPinned() {
            return this.isPinned;
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemWallpost(type=" + this.type + ", sourceId=" + this.sourceId + ", date=" + this.date + ", feedback=" + this.feedback + ", carouselOffset=" + this.carouselOffset + ", copyHistory=" + this.copyHistory + ", canEdit=" + this.canEdit + ", createdBy=" + this.createdBy + ", canDelete=" + this.canDelete + ", canPin=" + this.canPin + ", donut=" + this.donut + ", isPinned=" + this.isPinned + ", comments=" + this.comments + ", markedAsAds=" + this.markedAsAds + ", topicId=" + this.topicId + ", shortTextRate=" + this.shortTextRate + ", hash=" + this.hash + ", accessKey=" + this.accessKey + ", isDeleted=" + this.isDeleted + ", attachments=" + this.attachments + ", copyright=" + this.copyright + ", edited=" + this.edited + ", fromId=" + this.fromId + ", geo=" + this.geo + ", id=" + this.id + ", isArchived=" + this.isArchived + ", isFavorite=" + this.isFavorite + ", likes=" + this.likes + ", ownerId=" + this.ownerId + ", postId=" + this.postId + ", parentsStack=" + this.parentsStack + ", postSource=" + this.postSource + ", postType=" + this.postType + ", reposts=" + this.reposts + ", signerId=" + this.signerId + ", text=" + this.text + ", views=" + this.views + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemWallpost(@NotNull NewsfeedNewsfeedItemType type, @NotNull UserId sourceId, int i11, @Nullable NewsfeedItemWallpostFeedback newsfeedItemWallpostFeedback, @Nullable Integer num, @Nullable List<WallWallpostFull> list, @Nullable BaseBoolInt baseBoolInt, @Nullable UserId userId, @Nullable BaseBoolInt baseBoolInt2, @Nullable BaseBoolInt baseBoolInt3, @Nullable WallWallpostDonut wallWallpostDonut, @Nullable Integer num2, @Nullable BaseCommentsInfo baseCommentsInfo, @Nullable BaseBoolInt baseBoolInt4, @Nullable TopicId topicId, @Nullable Float f11, @Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable List<WallWallpostAttachment> list2, @Nullable WallPostCopyright wallPostCopyright, @Nullable Integer num3, @Nullable UserId userId2, @Nullable WallGeo wallGeo, @Nullable Integer num4, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable BaseLikesInfo baseLikesInfo, @Nullable UserId userId3, @Nullable Integer num5, @Nullable List<Integer> list3, @Nullable WallPostSource wallPostSource, @Nullable WallPostType wallPostType, @Nullable BaseRepostsInfo baseRepostsInfo, @Nullable UserId userId4, @Nullable String str3, @Nullable WallViews wallViews) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.type = type;
            this.sourceId = sourceId;
            this.date = i11;
            this.feedback = newsfeedItemWallpostFeedback;
            this.carouselOffset = num;
            this.copyHistory = list;
            this.canEdit = baseBoolInt;
            this.createdBy = userId;
            this.canDelete = baseBoolInt2;
            this.canPin = baseBoolInt3;
            this.donut = wallWallpostDonut;
            this.isPinned = num2;
            this.comments = baseCommentsInfo;
            this.markedAsAds = baseBoolInt4;
            this.topicId = topicId;
            this.shortTextRate = f11;
            this.hash = str;
            this.accessKey = str2;
            this.isDeleted = bool;
            this.attachments = list2;
            this.copyright = wallPostCopyright;
            this.edited = num3;
            this.fromId = userId2;
            this.geo = wallGeo;
            this.id = num4;
            this.isArchived = bool2;
            this.isFavorite = bool3;
            this.likes = baseLikesInfo;
            this.ownerId = userId3;
            this.postId = num5;
            this.parentsStack = list3;
            this.postSource = wallPostSource;
            this.postType = wallPostType;
            this.reposts = baseRepostsInfo;
            this.signerId = userId4;
            this.text = str3;
            this.views = wallViews;
        }
    }

    @Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWorkiCarouselBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWorkiCarouselBlock$Type;", "items", "", "Lcom/vk/sdk/api/classifieds/dto/ClassifiedsWorkiCarouselItem;", "blockTitle", "", "moreButton", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "trackCode", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWorkiCarouselBlock$Type;Ljava/util/List;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Ljava/lang/String;)V", "getBlockTitle", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getMoreButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWorkiCarouselBlock$Type;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemWorkiCarouselBlock extends NewsfeedNewsfeedItem {

        @SerializedName("block_title")
        @Nullable
        private final String blockTitle;

        @SerializedName("items")
        @NotNull
        private final List<ClassifiedsWorkiCarouselItem> items;

        @SerializedName("more_button")
        @Nullable
        private final BaseLinkButton moreButton;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final Type type;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemWorkiCarouselBlock$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "WORKI_CAROUSEL", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Type {
            WORKI_CAROUSEL("worki_carousel");


            @NotNull
            private final String value;

            Type(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemWorkiCarouselBlock(Type type, List list, String str, BaseLinkButton baseLinkButton, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(type, list, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : baseLinkButton, (i11 & 16) != 0 ? null : str2);
        }

        public static /* synthetic */ NewsfeedItemWorkiCarouselBlock copy$default(NewsfeedItemWorkiCarouselBlock newsfeedItemWorkiCarouselBlock, Type type, List list, String str, BaseLinkButton baseLinkButton, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                type = newsfeedItemWorkiCarouselBlock.type;
            }
            if ((i11 & 2) != 0) {
                list = newsfeedItemWorkiCarouselBlock.items;
            }
            if ((i11 & 4) != 0) {
                str = newsfeedItemWorkiCarouselBlock.blockTitle;
            }
            if ((i11 & 8) != 0) {
                baseLinkButton = newsfeedItemWorkiCarouselBlock.moreButton;
            }
            if ((i11 & 16) != 0) {
                str2 = newsfeedItemWorkiCarouselBlock.trackCode;
            }
            String str3 = str2;
            String str4 = str;
            return newsfeedItemWorkiCarouselBlock.copy(type, list, str4, baseLinkButton, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        @NotNull
        public final List<ClassifiedsWorkiCarouselItem> component2() {
            return this.items;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getBlockTitle() {
            return this.blockTitle;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final BaseLinkButton getMoreButton() {
            return this.moreButton;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final NewsfeedItemWorkiCarouselBlock copy(@NotNull Type type, @NotNull List<ClassifiedsWorkiCarouselItem> items, @Nullable String blockTitle, @Nullable BaseLinkButton moreButton, @Nullable String trackCode) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(items, "items");
            return new NewsfeedItemWorkiCarouselBlock(type, items, blockTitle, moreButton, trackCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemWorkiCarouselBlock)) {
                return false;
            }
            NewsfeedItemWorkiCarouselBlock newsfeedItemWorkiCarouselBlock = (NewsfeedItemWorkiCarouselBlock) other;
            return this.type == newsfeedItemWorkiCarouselBlock.type && Intrinsics.areEqual(this.items, newsfeedItemWorkiCarouselBlock.items) && Intrinsics.areEqual(this.blockTitle, newsfeedItemWorkiCarouselBlock.blockTitle) && Intrinsics.areEqual(this.moreButton, newsfeedItemWorkiCarouselBlock.moreButton) && Intrinsics.areEqual(this.trackCode, newsfeedItemWorkiCarouselBlock.trackCode);
        }

        @Nullable
        public final String getBlockTitle() {
            return this.blockTitle;
        }

        @NotNull
        public final List<ClassifiedsWorkiCarouselItem> getItems() {
            return this.items;
        }

        @Nullable
        public final BaseLinkButton getMoreButton() {
            return this.moreButton;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((this.type.hashCode() * 31) + this.items.hashCode()) * 31;
            String str = this.blockTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            BaseLinkButton baseLinkButton = this.moreButton;
            int iHashCode3 = (iHashCode2 + (baseLinkButton == null ? 0 : baseLinkButton.hashCode())) * 31;
            String str2 = this.trackCode;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemWorkiCarouselBlock(type=" + this.type + ", items=" + this.items + ", blockTitle=" + this.blockTitle + ", moreButton=" + this.moreButton + ", trackCode=" + this.trackCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemWorkiCarouselBlock(@NotNull Type type, @NotNull List<ClassifiedsWorkiCarouselItem> items, @Nullable String str, @Nullable BaseLinkButton baseLinkButton, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(items, "items");
            this.type = type;
            this.items = items;
            this.blockTitle = str;
            this.moreButton = baseLinkButton;
            this.trackCode = str2;
        }
    }

    @Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003Js\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\bHÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00060"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaCarouselBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaCarouselBlock$Type;", "items", "", "Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemExtended;", "createButtonUrl", "", "moreButtonUrl", "blockTitle", "blockDescription", "trackCode", "group", "Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaCarouselBlockGroup;", "viewStyle", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaCarouselBlock$Type;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaCarouselBlockGroup;Ljava/lang/String;)V", "getBlockDescription", "()Ljava/lang/String;", "getBlockTitle", "getCreateButtonUrl", "getGroup", "()Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaCarouselBlockGroup;", "getItems", "()Ljava/util/List;", "getMoreButtonUrl", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaCarouselBlock$Type;", "getViewStyle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemYoulaCarouselBlock extends NewsfeedNewsfeedItem {

        @SerializedName("block_description")
        @Nullable
        private final String blockDescription;

        @SerializedName("block_title")
        @Nullable
        private final String blockTitle;

        @SerializedName("create_button_url")
        @NotNull
        private final String createButtonUrl;

        @SerializedName("group")
        @Nullable
        private final ClassifiedsYoulaCarouselBlockGroup group;

        @SerializedName("items")
        @NotNull
        private final List<ClassifiedsYoulaItemExtended> items;

        @SerializedName("more_button_url")
        @NotNull
        private final String moreButtonUrl;

        @SerializedName("track_code")
        @Nullable
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final Type type;

        @SerializedName("view_style")
        @Nullable
        private final String viewStyle;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaCarouselBlock$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "YOULA_CAROUSEL", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Type {
            YOULA_CAROUSEL("youla_carousel");


            @NotNull
            private final String value;

            Type(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemYoulaCarouselBlock(Type type, List list, String str, String str2, String str3, String str4, String str5, ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(type, list, str, str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : classifiedsYoulaCarouselBlockGroup, (i11 & 256) != 0 ? null : str6);
        }

        public static /* synthetic */ NewsfeedItemYoulaCarouselBlock copy$default(NewsfeedItemYoulaCarouselBlock newsfeedItemYoulaCarouselBlock, Type type, List list, String str, String str2, String str3, String str4, String str5, ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup, String str6, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                type = newsfeedItemYoulaCarouselBlock.type;
            }
            if ((i11 & 2) != 0) {
                list = newsfeedItemYoulaCarouselBlock.items;
            }
            if ((i11 & 4) != 0) {
                str = newsfeedItemYoulaCarouselBlock.createButtonUrl;
            }
            if ((i11 & 8) != 0) {
                str2 = newsfeedItemYoulaCarouselBlock.moreButtonUrl;
            }
            if ((i11 & 16) != 0) {
                str3 = newsfeedItemYoulaCarouselBlock.blockTitle;
            }
            if ((i11 & 32) != 0) {
                str4 = newsfeedItemYoulaCarouselBlock.blockDescription;
            }
            if ((i11 & 64) != 0) {
                str5 = newsfeedItemYoulaCarouselBlock.trackCode;
            }
            if ((i11 & 128) != 0) {
                classifiedsYoulaCarouselBlockGroup = newsfeedItemYoulaCarouselBlock.group;
            }
            if ((i11 & 256) != 0) {
                str6 = newsfeedItemYoulaCarouselBlock.viewStyle;
            }
            ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup2 = classifiedsYoulaCarouselBlockGroup;
            String str7 = str6;
            String str8 = str4;
            String str9 = str5;
            String str10 = str3;
            String str11 = str;
            return newsfeedItemYoulaCarouselBlock.copy(type, list, str11, str2, str10, str8, str9, classifiedsYoulaCarouselBlockGroup2, str7);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        @NotNull
        public final List<ClassifiedsYoulaItemExtended> component2() {
            return this.items;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getCreateButtonUrl() {
            return this.createButtonUrl;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getMoreButtonUrl() {
            return this.moreButtonUrl;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getBlockTitle() {
            return this.blockTitle;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getBlockDescription() {
            return this.blockDescription;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final ClassifiedsYoulaCarouselBlockGroup getGroup() {
            return this.group;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final String getViewStyle() {
            return this.viewStyle;
        }

        @NotNull
        public final NewsfeedItemYoulaCarouselBlock copy(@NotNull Type type, @NotNull List<ClassifiedsYoulaItemExtended> items, @NotNull String createButtonUrl, @NotNull String moreButtonUrl, @Nullable String blockTitle, @Nullable String blockDescription, @Nullable String trackCode, @Nullable ClassifiedsYoulaCarouselBlockGroup group, @Nullable String viewStyle) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(createButtonUrl, "createButtonUrl");
            Intrinsics.checkNotNullParameter(moreButtonUrl, "moreButtonUrl");
            return new NewsfeedItemYoulaCarouselBlock(type, items, createButtonUrl, moreButtonUrl, blockTitle, blockDescription, trackCode, group, viewStyle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemYoulaCarouselBlock)) {
                return false;
            }
            NewsfeedItemYoulaCarouselBlock newsfeedItemYoulaCarouselBlock = (NewsfeedItemYoulaCarouselBlock) other;
            return this.type == newsfeedItemYoulaCarouselBlock.type && Intrinsics.areEqual(this.items, newsfeedItemYoulaCarouselBlock.items) && Intrinsics.areEqual(this.createButtonUrl, newsfeedItemYoulaCarouselBlock.createButtonUrl) && Intrinsics.areEqual(this.moreButtonUrl, newsfeedItemYoulaCarouselBlock.moreButtonUrl) && Intrinsics.areEqual(this.blockTitle, newsfeedItemYoulaCarouselBlock.blockTitle) && Intrinsics.areEqual(this.blockDescription, newsfeedItemYoulaCarouselBlock.blockDescription) && Intrinsics.areEqual(this.trackCode, newsfeedItemYoulaCarouselBlock.trackCode) && Intrinsics.areEqual(this.group, newsfeedItemYoulaCarouselBlock.group) && Intrinsics.areEqual(this.viewStyle, newsfeedItemYoulaCarouselBlock.viewStyle);
        }

        @Nullable
        public final String getBlockDescription() {
            return this.blockDescription;
        }

        @Nullable
        public final String getBlockTitle() {
            return this.blockTitle;
        }

        @NotNull
        public final String getCreateButtonUrl() {
            return this.createButtonUrl;
        }

        @Nullable
        public final ClassifiedsYoulaCarouselBlockGroup getGroup() {
            return this.group;
        }

        @NotNull
        public final List<ClassifiedsYoulaItemExtended> getItems() {
            return this.items;
        }

        @NotNull
        public final String getMoreButtonUrl() {
            return this.moreButtonUrl;
        }

        @Nullable
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @Nullable
        public final String getViewStyle() {
            return this.viewStyle;
        }

        public int hashCode() {
            int iHashCode = ((((((this.type.hashCode() * 31) + this.items.hashCode()) * 31) + this.createButtonUrl.hashCode()) * 31) + this.moreButtonUrl.hashCode()) * 31;
            String str = this.blockTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.blockDescription;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.trackCode;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup = this.group;
            int iHashCode5 = (iHashCode4 + (classifiedsYoulaCarouselBlockGroup == null ? 0 : classifiedsYoulaCarouselBlockGroup.hashCode())) * 31;
            String str4 = this.viewStyle;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemYoulaCarouselBlock(type=" + this.type + ", items=" + this.items + ", createButtonUrl=" + this.createButtonUrl + ", moreButtonUrl=" + this.moreButtonUrl + ", blockTitle=" + this.blockTitle + ", blockDescription=" + this.blockDescription + ", trackCode=" + this.trackCode + ", group=" + this.group + ", viewStyle=" + this.viewStyle + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemYoulaCarouselBlock(@NotNull Type type, @NotNull List<ClassifiedsYoulaItemExtended> items, @NotNull String createButtonUrl, @NotNull String moreButtonUrl, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ClassifiedsYoulaCarouselBlockGroup classifiedsYoulaCarouselBlockGroup, @Nullable String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(createButtonUrl, "createButtonUrl");
            Intrinsics.checkNotNullParameter(moreButtonUrl, "moreButtonUrl");
            this.type = type;
            this.items = items;
            this.createButtonUrl = createButtonUrl;
            this.moreButtonUrl = moreButtonUrl;
            this.blockTitle = str;
            this.blockDescription = str2;
            this.trackCode = str3;
            this.group = classifiedsYoulaCarouselBlockGroup;
            this.viewStyle = str4;
        }
    }

    @Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaGroupsBlock;", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem;", "type", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaGroupsBlock$Type;", ShareConstants.SHARE_TITLE, "", "trackCode", "isAsync", "", "data", "Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaGroupsBlock;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaGroupsBlock$Type;Ljava/lang/String;Ljava/lang/String;ZLcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaGroupsBlock;)V", "getData", "()Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaGroupsBlock;", "()Z", "getTitle", "()Ljava/lang/String;", "getTrackCode", "getType", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaGroupsBlock$Type;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final /* data */ class NewsfeedItemYoulaGroupsBlock extends NewsfeedNewsfeedItem {

        @SerializedName("data")
        @Nullable
        private final ClassifiedsYoulaGroupsBlock data;

        @SerializedName("is_async")
        private final boolean isAsync;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @NotNull
        private final String title;

        @SerializedName("track_code")
        @NotNull
        private final String trackCode;

        @SerializedName("type")
        @NotNull
        private final Type type;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedNewsfeedItem$NewsfeedItemYoulaGroupsBlock$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "YOULA_GROUPS_BLOCK", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
        public enum Type {
            YOULA_GROUPS_BLOCK("youla_groups_block");


            @NotNull
            private final String value;

            Type(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ NewsfeedItemYoulaGroupsBlock(Type type, String str, String str2, boolean z11, ClassifiedsYoulaGroupsBlock classifiedsYoulaGroupsBlock, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(type, str, str2, z11, (i11 & 16) != 0 ? null : classifiedsYoulaGroupsBlock);
        }

        public static /* synthetic */ NewsfeedItemYoulaGroupsBlock copy$default(NewsfeedItemYoulaGroupsBlock newsfeedItemYoulaGroupsBlock, Type type, String str, String str2, boolean z11, ClassifiedsYoulaGroupsBlock classifiedsYoulaGroupsBlock, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                type = newsfeedItemYoulaGroupsBlock.type;
            }
            if ((i11 & 2) != 0) {
                str = newsfeedItemYoulaGroupsBlock.title;
            }
            if ((i11 & 4) != 0) {
                str2 = newsfeedItemYoulaGroupsBlock.trackCode;
            }
            if ((i11 & 8) != 0) {
                z11 = newsfeedItemYoulaGroupsBlock.isAsync;
            }
            if ((i11 & 16) != 0) {
                classifiedsYoulaGroupsBlock = newsfeedItemYoulaGroupsBlock.data;
            }
            ClassifiedsYoulaGroupsBlock classifiedsYoulaGroupsBlock2 = classifiedsYoulaGroupsBlock;
            String str3 = str2;
            return newsfeedItemYoulaGroupsBlock.copy(type, str, str3, z11, classifiedsYoulaGroupsBlock2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getTrackCode() {
            return this.trackCode;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsAsync() {
            return this.isAsync;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final ClassifiedsYoulaGroupsBlock getData() {
            return this.data;
        }

        @NotNull
        public final NewsfeedItemYoulaGroupsBlock copy(@NotNull Type type, @NotNull String title, @NotNull String trackCode, boolean isAsync, @Nullable ClassifiedsYoulaGroupsBlock data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            return new NewsfeedItemYoulaGroupsBlock(type, title, trackCode, isAsync, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewsfeedItemYoulaGroupsBlock)) {
                return false;
            }
            NewsfeedItemYoulaGroupsBlock newsfeedItemYoulaGroupsBlock = (NewsfeedItemYoulaGroupsBlock) other;
            return this.type == newsfeedItemYoulaGroupsBlock.type && Intrinsics.areEqual(this.title, newsfeedItemYoulaGroupsBlock.title) && Intrinsics.areEqual(this.trackCode, newsfeedItemYoulaGroupsBlock.trackCode) && this.isAsync == newsfeedItemYoulaGroupsBlock.isAsync && Intrinsics.areEqual(this.data, newsfeedItemYoulaGroupsBlock.data);
        }

        @Nullable
        public final ClassifiedsYoulaGroupsBlock getData() {
            return this.data;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTrackCode() {
            return this.trackCode;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.trackCode.hashCode()) * 31;
            boolean z11 = this.isAsync;
            int i11 = z11;
            if (z11 != 0) {
                i11 = 1;
            }
            int i12 = (iHashCode + i11) * 31;
            ClassifiedsYoulaGroupsBlock classifiedsYoulaGroupsBlock = this.data;
            return i12 + (classifiedsYoulaGroupsBlock == null ? 0 : classifiedsYoulaGroupsBlock.hashCode());
        }

        public final boolean isAsync() {
            return this.isAsync;
        }

        @NotNull
        public String toString() {
            return "NewsfeedItemYoulaGroupsBlock(type=" + this.type + ", title=" + this.title + ", trackCode=" + this.trackCode + ", isAsync=" + this.isAsync + ", data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewsfeedItemYoulaGroupsBlock(@NotNull Type type, @NotNull String title, @NotNull String trackCode, boolean z11, @Nullable ClassifiedsYoulaGroupsBlock classifiedsYoulaGroupsBlock) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(trackCode, "trackCode");
            this.type = type;
            this.title = title;
            this.trackCode = trackCode;
            this.isAsync = z11;
            this.data = classifiedsYoulaGroupsBlock;
        }
    }

    public /* synthetic */ NewsfeedNewsfeedItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NewsfeedNewsfeedItem() {
    }
}
