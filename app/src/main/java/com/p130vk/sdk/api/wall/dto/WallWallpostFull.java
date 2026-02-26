package com.p130vk.sdk.api.wall.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseCommentsInfo;
import com.p130vk.sdk.api.base.dto.BaseLikesInfo;
import com.p130vk.sdk.api.base.dto.BaseRepostsInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b]\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0091\u0001B¯\u0003\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105¢\u0006\u0002\u00106J\u0011\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010aJ\u000b\u0010l\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010@J\u000b\u0010n\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010RJ\u0011\u0010p\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u0010\u0010r\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010@J\u0010\u0010s\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010@J\u000b\u0010t\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010#HÆ\u0003J\u0010\u0010w\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010@J\u0010\u0010x\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010RJ\u0010\u0010y\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010RJ\u000b\u0010z\u001a\u0004\u0018\u00010(HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010|\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010}\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010-HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010@J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jº\u0003\u0010\u008b\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u00104\u001a\u0004\u0018\u000105HÆ\u0001¢\u0006\u0003\u0010\u008c\u0001J\u0015\u0010\u008d\u0001\u001a\u00020\u001a2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008f\u0001\u001a\u00020\rHÖ\u0001J\n\u0010\u0090\u0001\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\b?\u0010@R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001a\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\bI\u0010@R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001a\u0010 \u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\bL\u0010@R\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010HR\u0018\u0010\"\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u00108R\u001a\u0010$\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\bQ\u0010@R\u001a\u0010%\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010S\u001a\u0004\b%\u0010RR\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010S\u001a\u0004\b\u0019\u0010RR\u001a\u0010&\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010S\u001a\u0004\b&\u0010RR\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\b\f\u0010@R\u0018\u0010'\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010<R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010HR\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010:R\u001a\u0010*\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010A\u001a\u0004\bY\u0010@R\u0018\u0010,\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0018\u0010.\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0018\u00100\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010b\u001a\u0004\b`\u0010aR\u0018\u00102\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010HR\u0018\u00103\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u00108R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0018\u00104\u001a\u0004\u0018\u0001058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010h¨\u0006\u0092\u0001"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallWallpostFull;", "", "copyHistory", "", "canEdit", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "createdBy", "Lcom/vk/dto/common/id/UserId;", "canDelete", "canPin", "donut", "Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;", "isPinned", "", "comments", "Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "markedAsAds", "topicId", "Lcom/vk/sdk/api/wall/dto/WallWallpostFull$TopicId;", "shortTextRate", "", "hash", "", "carouselOffset", "accessKey", "isDeleted", "", "attachments", "Lcom/vk/sdk/api/wall/dto/WallWallpostAttachment;", "copyright", "Lcom/vk/sdk/api/wall/dto/WallPostCopyright;", "date", "edited", "fromId", "geo", "Lcom/vk/sdk/api/wall/dto/WallGeo;", "id", "isArchived", "isFavorite", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "ownerId", "postId", "parentsStack", "postSource", "Lcom/vk/sdk/api/wall/dto/WallPostSource;", "postType", "Lcom/vk/sdk/api/wall/dto/WallPostType;", "reposts", "Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "signerId", "text", "views", "Lcom/vk/sdk/api/wall/dto/WallViews;", "(Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/wall/dto/WallWallpostFull$TopicId;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostCopyright;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/wall/dto/WallGeo;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostSource;Lcom/vk/sdk/api/wall/dto/WallPostType;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/wall/dto/WallViews;)V", "getAccessKey", "()Ljava/lang/String;", "getAttachments", "()Ljava/util/List;", "getCanDelete", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCanEdit", "getCanPin", "getCarouselOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getComments", "()Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "getCopyHistory", "getCopyright", "()Lcom/vk/sdk/api/wall/dto/WallPostCopyright;", "getCreatedBy", "()Lcom/vk/dto/common/id/UserId;", "getDate", "getDonut", "()Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;", "getEdited", "getFromId", "getGeo", "()Lcom/vk/sdk/api/wall/dto/WallGeo;", "getHash", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "getMarkedAsAds", "getOwnerId", "getParentsStack", "getPostId", "getPostSource", "()Lcom/vk/sdk/api/wall/dto/WallPostSource;", "getPostType", "()Lcom/vk/sdk/api/wall/dto/WallPostType;", "getReposts", "()Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "getShortTextRate", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSignerId", "getText", "getTopicId", "()Lcom/vk/sdk/api/wall/dto/WallWallpostFull$TopicId;", "getViews", "()Lcom/vk/sdk/api/wall/dto/WallViews;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/wall/dto/WallWallpostDonut;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/wall/dto/WallWallpostFull$TopicId;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostCopyright;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/wall/dto/WallGeo;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/wall/dto/WallPostSource;Lcom/vk/sdk/api/wall/dto/WallPostType;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/wall/dto/WallViews;)Lcom/vk/sdk/api/wall/dto/WallWallpostFull;", "equals", "other", "hashCode", "toString", "TopicId", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallWallpostFull {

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
    @Nullable
    private final Integer date;

    @SerializedName("donut")
    @Nullable
    private final WallWallpostDonut donut;

    @SerializedName("edited")
    @Nullable
    private final Integer edited;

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

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("topic_id")
    @Nullable
    private final TopicId topicId;

    @SerializedName("views")
    @Nullable
    private final WallViews views;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallWallpostFull$TopicId;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "EMPTY_TOPIC", "ART", "IT", "GAMES", "MUSIC", "PHOTO", "SCIENCE_AND_TECH", "SPORT", "TRAVEL", "TV_AND_CINEMA", "HUMOR", "FASHION", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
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

    public WallWallpostFull() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 3, null);
    }

    public static /* synthetic */ WallWallpostFull copy$default(WallWallpostFull wallWallpostFull, List list, BaseBoolInt baseBoolInt, UserId userId, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, WallWallpostDonut wallWallpostDonut, Integer num, BaseCommentsInfo baseCommentsInfo, BaseBoolInt baseBoolInt4, TopicId topicId, Float f11, String str, Integer num2, String str2, Boolean bool, List list2, WallPostCopyright wallPostCopyright, Integer num3, Integer num4, UserId userId2, WallGeo wallGeo, Integer num5, Boolean bool2, Boolean bool3, BaseLikesInfo baseLikesInfo, UserId userId3, Integer num6, List list3, WallPostSource wallPostSource, WallPostType wallPostType, BaseRepostsInfo baseRepostsInfo, UserId userId4, String str3, WallViews wallViews, int i11, int i12, Object obj) {
        WallViews wallViews2;
        String str4;
        Integer num7;
        Integer num8;
        UserId userId5;
        WallGeo wallGeo2;
        Integer num9;
        Boolean bool4;
        Boolean bool5;
        BaseLikesInfo baseLikesInfo2;
        UserId userId6;
        Integer num10;
        List list4;
        WallPostSource wallPostSource2;
        WallPostType wallPostType2;
        BaseRepostsInfo baseRepostsInfo2;
        UserId userId7;
        Boolean bool6;
        UserId userId8;
        BaseBoolInt baseBoolInt5;
        BaseBoolInt baseBoolInt6;
        WallWallpostDonut wallWallpostDonut2;
        Integer num11;
        BaseCommentsInfo baseCommentsInfo2;
        BaseBoolInt baseBoolInt7;
        TopicId topicId2;
        Float f12;
        String str5;
        Integer num12;
        String str6;
        List list5;
        WallPostCopyright wallPostCopyright2;
        BaseBoolInt baseBoolInt8;
        List list6 = (i11 & 1) != 0 ? wallWallpostFull.copyHistory : list;
        BaseBoolInt baseBoolInt9 = (i11 & 2) != 0 ? wallWallpostFull.canEdit : baseBoolInt;
        UserId userId9 = (i11 & 4) != 0 ? wallWallpostFull.createdBy : userId;
        BaseBoolInt baseBoolInt10 = (i11 & 8) != 0 ? wallWallpostFull.canDelete : baseBoolInt2;
        BaseBoolInt baseBoolInt11 = (i11 & 16) != 0 ? wallWallpostFull.canPin : baseBoolInt3;
        WallWallpostDonut wallWallpostDonut3 = (i11 & 32) != 0 ? wallWallpostFull.donut : wallWallpostDonut;
        Integer num13 = (i11 & 64) != 0 ? wallWallpostFull.isPinned : num;
        BaseCommentsInfo baseCommentsInfo3 = (i11 & 128) != 0 ? wallWallpostFull.comments : baseCommentsInfo;
        BaseBoolInt baseBoolInt12 = (i11 & 256) != 0 ? wallWallpostFull.markedAsAds : baseBoolInt4;
        TopicId topicId3 = (i11 & 512) != 0 ? wallWallpostFull.topicId : topicId;
        Float f13 = (i11 & 1024) != 0 ? wallWallpostFull.shortTextRate : f11;
        String str7 = (i11 & 2048) != 0 ? wallWallpostFull.hash : str;
        Integer num14 = (i11 & 4096) != 0 ? wallWallpostFull.carouselOffset : num2;
        String str8 = (i11 & 8192) != 0 ? wallWallpostFull.accessKey : str2;
        List list7 = list6;
        Boolean bool7 = (i11 & 16384) != 0 ? wallWallpostFull.isDeleted : bool;
        List list8 = (i11 & 32768) != 0 ? wallWallpostFull.attachments : list2;
        WallPostCopyright wallPostCopyright3 = (i11 & 65536) != 0 ? wallWallpostFull.copyright : wallPostCopyright;
        Integer num15 = (i11 & 131072) != 0 ? wallWallpostFull.date : num3;
        Integer num16 = (i11 & 262144) != 0 ? wallWallpostFull.edited : num4;
        UserId userId10 = (i11 & 524288) != 0 ? wallWallpostFull.fromId : userId2;
        WallGeo wallGeo3 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? wallWallpostFull.geo : wallGeo;
        Integer num17 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? wallWallpostFull.id : num5;
        Boolean bool8 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? wallWallpostFull.isArchived : bool2;
        Boolean bool9 = (i11 & 8388608) != 0 ? wallWallpostFull.isFavorite : bool3;
        BaseLikesInfo baseLikesInfo3 = (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? wallWallpostFull.likes : baseLikesInfo;
        UserId userId11 = (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? wallWallpostFull.ownerId : userId3;
        Integer num18 = (i11 & 67108864) != 0 ? wallWallpostFull.postId : num6;
        List list9 = (i11 & 134217728) != 0 ? wallWallpostFull.parentsStack : list3;
        WallPostSource wallPostSource3 = (i11 & 268435456) != 0 ? wallWallpostFull.postSource : wallPostSource;
        WallPostType wallPostType3 = (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? wallWallpostFull.postType : wallPostType;
        BaseRepostsInfo baseRepostsInfo3 = (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? wallWallpostFull.reposts : baseRepostsInfo;
        UserId userId12 = (i11 & Integer.MIN_VALUE) != 0 ? wallWallpostFull.signerId : userId4;
        String str9 = (i12 & 1) != 0 ? wallWallpostFull.text : str3;
        if ((i12 & 2) != 0) {
            str4 = str9;
            wallViews2 = wallWallpostFull.views;
            num8 = num16;
            userId5 = userId10;
            wallGeo2 = wallGeo3;
            num9 = num17;
            bool4 = bool8;
            bool5 = bool9;
            baseLikesInfo2 = baseLikesInfo3;
            userId6 = userId11;
            num10 = num18;
            list4 = list9;
            wallPostSource2 = wallPostSource3;
            wallPostType2 = wallPostType3;
            baseRepostsInfo2 = baseRepostsInfo3;
            userId7 = userId12;
            bool6 = bool7;
            baseBoolInt5 = baseBoolInt10;
            baseBoolInt6 = baseBoolInt11;
            wallWallpostDonut2 = wallWallpostDonut3;
            num11 = num13;
            baseCommentsInfo2 = baseCommentsInfo3;
            baseBoolInt7 = baseBoolInt12;
            topicId2 = topicId3;
            f12 = f13;
            str5 = str7;
            num12 = num14;
            str6 = str8;
            list5 = list8;
            wallPostCopyright2 = wallPostCopyright3;
            num7 = num15;
            baseBoolInt8 = baseBoolInt9;
            userId8 = userId9;
        } else {
            wallViews2 = wallViews;
            str4 = str9;
            num7 = num15;
            num8 = num16;
            userId5 = userId10;
            wallGeo2 = wallGeo3;
            num9 = num17;
            bool4 = bool8;
            bool5 = bool9;
            baseLikesInfo2 = baseLikesInfo3;
            userId6 = userId11;
            num10 = num18;
            list4 = list9;
            wallPostSource2 = wallPostSource3;
            wallPostType2 = wallPostType3;
            baseRepostsInfo2 = baseRepostsInfo3;
            userId7 = userId12;
            bool6 = bool7;
            userId8 = userId9;
            baseBoolInt5 = baseBoolInt10;
            baseBoolInt6 = baseBoolInt11;
            wallWallpostDonut2 = wallWallpostDonut3;
            num11 = num13;
            baseCommentsInfo2 = baseCommentsInfo3;
            baseBoolInt7 = baseBoolInt12;
            topicId2 = topicId3;
            f12 = f13;
            str5 = str7;
            num12 = num14;
            str6 = str8;
            list5 = list8;
            wallPostCopyright2 = wallPostCopyright3;
            baseBoolInt8 = baseBoolInt9;
        }
        return wallWallpostFull.copy(list7, baseBoolInt8, userId8, baseBoolInt5, baseBoolInt6, wallWallpostDonut2, num11, baseCommentsInfo2, baseBoolInt7, topicId2, f12, str5, num12, str6, bool6, list5, wallPostCopyright2, num7, num8, userId5, wallGeo2, num9, bool4, bool5, baseLikesInfo2, userId6, num10, list4, wallPostSource2, wallPostType2, baseRepostsInfo2, userId7, str4, wallViews2);
    }

    @Nullable
    public final List<WallWallpostFull> component1() {
        return this.copyHistory;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final TopicId getTopicId() {
        return this.topicId;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Float getShortTextRate() {
        return this.shortTextRate;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getCarouselOffset() {
        return this.carouselOffset;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Boolean getIsDeleted() {
        return this.isDeleted;
    }

    @Nullable
    public final List<WallWallpostAttachment> component16() {
        return this.attachments;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final WallPostCopyright getCopyright() {
        return this.copyright;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Integer getEdited() {
        return this.edited;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final BaseBoolInt getCanEdit() {
        return this.canEdit;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final UserId getFromId() {
        return this.fromId;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final WallGeo getGeo() {
        return this.geo;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final Boolean getIsArchived() {
        return this.isArchived;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final Boolean getIsFavorite() {
        return this.isFavorite;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final BaseLikesInfo getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    public final List<Integer> component28() {
        return this.parentsStack;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final WallPostSource getPostSource() {
        return this.postSource;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final UserId getCreatedBy() {
        return this.createdBy;
    }

    @Nullable
    /* renamed from: component30, reason: from getter */
    public final WallPostType getPostType() {
        return this.postType;
    }

    @Nullable
    /* renamed from: component31, reason: from getter */
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
    }

    @Nullable
    /* renamed from: component32, reason: from getter */
    public final UserId getSignerId() {
        return this.signerId;
    }

    @Nullable
    /* renamed from: component33, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component34, reason: from getter */
    public final WallViews getViews() {
        return this.views;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final BaseBoolInt getCanDelete() {
        return this.canDelete;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BaseBoolInt getCanPin() {
        return this.canPin;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final WallWallpostDonut getDonut() {
        return this.donut;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getIsPinned() {
        return this.isPinned;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BaseCommentsInfo getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final BaseBoolInt getMarkedAsAds() {
        return this.markedAsAds;
    }

    @NotNull
    public final WallWallpostFull copy(@Nullable List<WallWallpostFull> copyHistory, @Nullable BaseBoolInt canEdit, @Nullable UserId createdBy, @Nullable BaseBoolInt canDelete, @Nullable BaseBoolInt canPin, @Nullable WallWallpostDonut donut, @Nullable Integer isPinned, @Nullable BaseCommentsInfo comments, @Nullable BaseBoolInt markedAsAds, @Nullable TopicId topicId, @Nullable Float shortTextRate, @Nullable String hash, @Nullable Integer carouselOffset, @Nullable String accessKey, @Nullable Boolean isDeleted, @Nullable List<WallWallpostAttachment> attachments, @Nullable WallPostCopyright copyright, @Nullable Integer date, @Nullable Integer edited, @Nullable UserId fromId, @Nullable WallGeo geo, @Nullable Integer id2, @Nullable Boolean isArchived, @Nullable Boolean isFavorite, @Nullable BaseLikesInfo likes, @Nullable UserId ownerId, @Nullable Integer postId, @Nullable List<Integer> parentsStack, @Nullable WallPostSource postSource, @Nullable WallPostType postType, @Nullable BaseRepostsInfo reposts, @Nullable UserId signerId, @Nullable String text, @Nullable WallViews views) {
        return new WallWallpostFull(copyHistory, canEdit, createdBy, canDelete, canPin, donut, isPinned, comments, markedAsAds, topicId, shortTextRate, hash, carouselOffset, accessKey, isDeleted, attachments, copyright, date, edited, fromId, geo, id2, isArchived, isFavorite, likes, ownerId, postId, parentsStack, postSource, postType, reposts, signerId, text, views);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallWallpostFull)) {
            return false;
        }
        WallWallpostFull wallWallpostFull = (WallWallpostFull) other;
        return Intrinsics.areEqual(this.copyHistory, wallWallpostFull.copyHistory) && this.canEdit == wallWallpostFull.canEdit && Intrinsics.areEqual(this.createdBy, wallWallpostFull.createdBy) && this.canDelete == wallWallpostFull.canDelete && this.canPin == wallWallpostFull.canPin && Intrinsics.areEqual(this.donut, wallWallpostFull.donut) && Intrinsics.areEqual(this.isPinned, wallWallpostFull.isPinned) && Intrinsics.areEqual(this.comments, wallWallpostFull.comments) && this.markedAsAds == wallWallpostFull.markedAsAds && this.topicId == wallWallpostFull.topicId && Intrinsics.areEqual((Object) this.shortTextRate, (Object) wallWallpostFull.shortTextRate) && Intrinsics.areEqual(this.hash, wallWallpostFull.hash) && Intrinsics.areEqual(this.carouselOffset, wallWallpostFull.carouselOffset) && Intrinsics.areEqual(this.accessKey, wallWallpostFull.accessKey) && Intrinsics.areEqual(this.isDeleted, wallWallpostFull.isDeleted) && Intrinsics.areEqual(this.attachments, wallWallpostFull.attachments) && Intrinsics.areEqual(this.copyright, wallWallpostFull.copyright) && Intrinsics.areEqual(this.date, wallWallpostFull.date) && Intrinsics.areEqual(this.edited, wallWallpostFull.edited) && Intrinsics.areEqual(this.fromId, wallWallpostFull.fromId) && Intrinsics.areEqual(this.geo, wallWallpostFull.geo) && Intrinsics.areEqual(this.id, wallWallpostFull.id) && Intrinsics.areEqual(this.isArchived, wallWallpostFull.isArchived) && Intrinsics.areEqual(this.isFavorite, wallWallpostFull.isFavorite) && Intrinsics.areEqual(this.likes, wallWallpostFull.likes) && Intrinsics.areEqual(this.ownerId, wallWallpostFull.ownerId) && Intrinsics.areEqual(this.postId, wallWallpostFull.postId) && Intrinsics.areEqual(this.parentsStack, wallWallpostFull.parentsStack) && Intrinsics.areEqual(this.postSource, wallWallpostFull.postSource) && this.postType == wallWallpostFull.postType && Intrinsics.areEqual(this.reposts, wallWallpostFull.reposts) && Intrinsics.areEqual(this.signerId, wallWallpostFull.signerId) && Intrinsics.areEqual(this.text, wallWallpostFull.text) && Intrinsics.areEqual(this.views, wallWallpostFull.views);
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

    @Nullable
    public final Integer getDate() {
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

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final TopicId getTopicId() {
        return this.topicId;
    }

    @Nullable
    public final WallViews getViews() {
        return this.views;
    }

    public int hashCode() {
        List<WallWallpostFull> list = this.copyHistory;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        BaseBoolInt baseBoolInt = this.canEdit;
        int iHashCode2 = (iHashCode + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        UserId userId = this.createdBy;
        int iHashCode3 = (iHashCode2 + (userId == null ? 0 : userId.hashCode())) * 31;
        BaseBoolInt baseBoolInt2 = this.canDelete;
        int iHashCode4 = (iHashCode3 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        BaseBoolInt baseBoolInt3 = this.canPin;
        int iHashCode5 = (iHashCode4 + (baseBoolInt3 == null ? 0 : baseBoolInt3.hashCode())) * 31;
        WallWallpostDonut wallWallpostDonut = this.donut;
        int iHashCode6 = (iHashCode5 + (wallWallpostDonut == null ? 0 : wallWallpostDonut.hashCode())) * 31;
        Integer num = this.isPinned;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        BaseCommentsInfo baseCommentsInfo = this.comments;
        int iHashCode8 = (iHashCode7 + (baseCommentsInfo == null ? 0 : baseCommentsInfo.hashCode())) * 31;
        BaseBoolInt baseBoolInt4 = this.markedAsAds;
        int iHashCode9 = (iHashCode8 + (baseBoolInt4 == null ? 0 : baseBoolInt4.hashCode())) * 31;
        TopicId topicId = this.topicId;
        int iHashCode10 = (iHashCode9 + (topicId == null ? 0 : topicId.hashCode())) * 31;
        Float f11 = this.shortTextRate;
        int iHashCode11 = (iHashCode10 + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str = this.hash;
        int iHashCode12 = (iHashCode11 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.carouselOffset;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.accessKey;
        int iHashCode14 = (iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isDeleted;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<WallWallpostAttachment> list2 = this.attachments;
        int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        WallPostCopyright wallPostCopyright = this.copyright;
        int iHashCode17 = (iHashCode16 + (wallPostCopyright == null ? 0 : wallPostCopyright.hashCode())) * 31;
        Integer num3 = this.date;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.edited;
        int iHashCode19 = (iHashCode18 + (num4 == null ? 0 : num4.hashCode())) * 31;
        UserId userId2 = this.fromId;
        int iHashCode20 = (iHashCode19 + (userId2 == null ? 0 : userId2.hashCode())) * 31;
        WallGeo wallGeo = this.geo;
        int iHashCode21 = (iHashCode20 + (wallGeo == null ? 0 : wallGeo.hashCode())) * 31;
        Integer num5 = this.id;
        int iHashCode22 = (iHashCode21 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool2 = this.isArchived;
        int iHashCode23 = (iHashCode22 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isFavorite;
        int iHashCode24 = (iHashCode23 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        BaseLikesInfo baseLikesInfo = this.likes;
        int iHashCode25 = (iHashCode24 + (baseLikesInfo == null ? 0 : baseLikesInfo.hashCode())) * 31;
        UserId userId3 = this.ownerId;
        int iHashCode26 = (iHashCode25 + (userId3 == null ? 0 : userId3.hashCode())) * 31;
        Integer num6 = this.postId;
        int iHashCode27 = (iHashCode26 + (num6 == null ? 0 : num6.hashCode())) * 31;
        List<Integer> list3 = this.parentsStack;
        int iHashCode28 = (iHashCode27 + (list3 == null ? 0 : list3.hashCode())) * 31;
        WallPostSource wallPostSource = this.postSource;
        int iHashCode29 = (iHashCode28 + (wallPostSource == null ? 0 : wallPostSource.hashCode())) * 31;
        WallPostType wallPostType = this.postType;
        int iHashCode30 = (iHashCode29 + (wallPostType == null ? 0 : wallPostType.hashCode())) * 31;
        BaseRepostsInfo baseRepostsInfo = this.reposts;
        int iHashCode31 = (iHashCode30 + (baseRepostsInfo == null ? 0 : baseRepostsInfo.hashCode())) * 31;
        UserId userId4 = this.signerId;
        int iHashCode32 = (iHashCode31 + (userId4 == null ? 0 : userId4.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode33 = (iHashCode32 + (str3 == null ? 0 : str3.hashCode())) * 31;
        WallViews wallViews = this.views;
        return iHashCode33 + (wallViews != null ? wallViews.hashCode() : 0);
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
        return "WallWallpostFull(copyHistory=" + this.copyHistory + ", canEdit=" + this.canEdit + ", createdBy=" + this.createdBy + ", canDelete=" + this.canDelete + ", canPin=" + this.canPin + ", donut=" + this.donut + ", isPinned=" + this.isPinned + ", comments=" + this.comments + ", markedAsAds=" + this.markedAsAds + ", topicId=" + this.topicId + ", shortTextRate=" + this.shortTextRate + ", hash=" + this.hash + ", carouselOffset=" + this.carouselOffset + ", accessKey=" + this.accessKey + ", isDeleted=" + this.isDeleted + ", attachments=" + this.attachments + ", copyright=" + this.copyright + ", date=" + this.date + ", edited=" + this.edited + ", fromId=" + this.fromId + ", geo=" + this.geo + ", id=" + this.id + ", isArchived=" + this.isArchived + ", isFavorite=" + this.isFavorite + ", likes=" + this.likes + ", ownerId=" + this.ownerId + ", postId=" + this.postId + ", parentsStack=" + this.parentsStack + ", postSource=" + this.postSource + ", postType=" + this.postType + ", reposts=" + this.reposts + ", signerId=" + this.signerId + ", text=" + this.text + ", views=" + this.views + ")";
    }

    public WallWallpostFull(@Nullable List<WallWallpostFull> list, @Nullable BaseBoolInt baseBoolInt, @Nullable UserId userId, @Nullable BaseBoolInt baseBoolInt2, @Nullable BaseBoolInt baseBoolInt3, @Nullable WallWallpostDonut wallWallpostDonut, @Nullable Integer num, @Nullable BaseCommentsInfo baseCommentsInfo, @Nullable BaseBoolInt baseBoolInt4, @Nullable TopicId topicId, @Nullable Float f11, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable Boolean bool, @Nullable List<WallWallpostAttachment> list2, @Nullable WallPostCopyright wallPostCopyright, @Nullable Integer num3, @Nullable Integer num4, @Nullable UserId userId2, @Nullable WallGeo wallGeo, @Nullable Integer num5, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable BaseLikesInfo baseLikesInfo, @Nullable UserId userId3, @Nullable Integer num6, @Nullable List<Integer> list3, @Nullable WallPostSource wallPostSource, @Nullable WallPostType wallPostType, @Nullable BaseRepostsInfo baseRepostsInfo, @Nullable UserId userId4, @Nullable String str3, @Nullable WallViews wallViews) {
        this.copyHistory = list;
        this.canEdit = baseBoolInt;
        this.createdBy = userId;
        this.canDelete = baseBoolInt2;
        this.canPin = baseBoolInt3;
        this.donut = wallWallpostDonut;
        this.isPinned = num;
        this.comments = baseCommentsInfo;
        this.markedAsAds = baseBoolInt4;
        this.topicId = topicId;
        this.shortTextRate = f11;
        this.hash = str;
        this.carouselOffset = num2;
        this.accessKey = str2;
        this.isDeleted = bool;
        this.attachments = list2;
        this.copyright = wallPostCopyright;
        this.date = num3;
        this.edited = num4;
        this.fromId = userId2;
        this.geo = wallGeo;
        this.id = num5;
        this.isArchived = bool2;
        this.isFavorite = bool3;
        this.likes = baseLikesInfo;
        this.ownerId = userId3;
        this.postId = num6;
        this.parentsStack = list3;
        this.postSource = wallPostSource;
        this.postType = wallPostType;
        this.reposts = baseRepostsInfo;
        this.signerId = userId4;
        this.text = str3;
        this.views = wallViews;
    }

    public /* synthetic */ WallWallpostFull(List list, BaseBoolInt baseBoolInt, UserId userId, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, WallWallpostDonut wallWallpostDonut, Integer num, BaseCommentsInfo baseCommentsInfo, BaseBoolInt baseBoolInt4, TopicId topicId, Float f11, String str, Integer num2, String str2, Boolean bool, List list2, WallPostCopyright wallPostCopyright, Integer num3, Integer num4, UserId userId2, WallGeo wallGeo, Integer num5, Boolean bool2, Boolean bool3, BaseLikesInfo baseLikesInfo, UserId userId3, Integer num6, List list3, WallPostSource wallPostSource, WallPostType wallPostType, BaseRepostsInfo baseRepostsInfo, UserId userId4, String str3, WallViews wallViews, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : baseBoolInt, (i11 & 4) != 0 ? null : userId, (i11 & 8) != 0 ? null : baseBoolInt2, (i11 & 16) != 0 ? null : baseBoolInt3, (i11 & 32) != 0 ? null : wallWallpostDonut, (i11 & 64) != 0 ? null : num, (i11 & 128) != 0 ? null : baseCommentsInfo, (i11 & 256) != 0 ? null : baseBoolInt4, (i11 & 512) != 0 ? null : topicId, (i11 & 1024) != 0 ? null : f11, (i11 & 2048) != 0 ? null : str, (i11 & 4096) != 0 ? null : num2, (i11 & 8192) != 0 ? null : str2, (i11 & 16384) != 0 ? null : bool, (i11 & 32768) != 0 ? null : list2, (i11 & 65536) != 0 ? null : wallPostCopyright, (i11 & 131072) != 0 ? null : num3, (i11 & 262144) != 0 ? null : num4, (i11 & 524288) != 0 ? null : userId2, (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : wallGeo, (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : num5, (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : bool2, (i11 & 8388608) != 0 ? null : bool3, (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? null : baseLikesInfo, (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : userId3, (i11 & 67108864) != 0 ? null : num6, (i11 & 134217728) != 0 ? null : list3, (i11 & 268435456) != 0 ? null : wallPostSource, (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : wallPostType, (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : baseRepostsInfo, (i11 & Integer.MIN_VALUE) != 0 ? null : userId4, (i12 & 1) != 0 ? null : str3, (i12 & 2) != 0 ? null : wallViews);
    }
}
