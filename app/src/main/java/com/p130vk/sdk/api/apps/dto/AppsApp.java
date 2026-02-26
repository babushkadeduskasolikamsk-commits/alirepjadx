package com.p130vk.sdk.api.apps.dto;

import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b`\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010*J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010W\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010BJ\u0010\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0010\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010d\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010i\u001a\u00020\u0007HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010n\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\rHÆ\u0003J\u009a\u0003\u0010t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010uJ\u0013\u0010v\u001a\u00020\u00172\b\u0010w\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010x\u001a\u00020\u0005HÖ\u0001J\t\u0010y\u001a\u00020\u0007HÖ\u0001R\u001a\u0010 \u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u0010&\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b3\u0010,R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b8\u0010,R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0018\u0010#\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0018\u0010$\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010/R\u0018\u0010%\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010/R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010/R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b\u0018\u0010,R\u001a\u0010!\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010C\u001a\u0004\b!\u0010BR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010DR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0018\u0010'\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010/R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\bH\u0010,R\u001a\u0010)\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010C\u001a\u0004\bI\u0010BR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010/R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\bK\u0010,R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010DR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010/R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\bN\u0010,R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010/R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010/R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010R¨\u0006z"}, m57991d2 = {"Lcom/vk/sdk/api/apps/dto/AppsApp;", "", "type", "Lcom/vk/sdk/api/apps/dto/AppsAppType;", "id", "", ShareConstants.SHARE_TITLE, "", "authorUrl", "banner1120", "banner560", "icon16", "isNew", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "pushEnabled", "screenOrientation", "friends", "", "catalogPosition", "description", "genre", "genreId", "international", "", "isInCatalog", "leaderboardType", "Lcom/vk/sdk/api/apps/dto/AppsAppLeaderboardType;", "membersCount", "platformId", "publishedDate", "screenName", Area.SECTION_TYPE, "authorOwnerId", "isInstalled", "icon139", "icon150", "icon278", "icon576", "backgroundLoaderColor", "loaderIcon", "icon75", "openInExternalBrowser", "(Lcom/vk/sdk/api/apps/dto/AppsAppType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/vk/sdk/api/apps/dto/AppsAppLeaderboardType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAuthorOwnerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAuthorUrl", "()Ljava/lang/String;", "getBackgroundLoaderColor", "getBanner1120", "getBanner560", "getCatalogPosition", "getDescription", "getFriends", "()Ljava/util/List;", "getGenre", "getGenreId", "getIcon139", "getIcon150", "getIcon16", "getIcon278", "getIcon576", "getIcon75", "getId", "()I", "getInternational", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getLeaderboardType", "()Lcom/vk/sdk/api/apps/dto/AppsAppLeaderboardType;", "getLoaderIcon", "getMembersCount", "getOpenInExternalBrowser", "getPlatformId", "getPublishedDate", "getPushEnabled", "getScreenName", "getScreenOrientation", "getSection", "getTitle", "getType", "()Lcom/vk/sdk/api/apps/dto/AppsAppType;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/apps/dto/AppsAppType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/vk/sdk/api/apps/dto/AppsAppLeaderboardType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/vk/sdk/api/apps/dto/AppsApp;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AppsApp {

    @SerializedName("author_owner_id")
    @Nullable
    private final Integer authorOwnerId;

    @SerializedName("author_url")
    @Nullable
    private final String authorUrl;

    @SerializedName("background_loader_color")
    @Nullable
    private final String backgroundLoaderColor;

    @SerializedName("banner_1120")
    @Nullable
    private final String banner1120;

    @SerializedName("banner_560")
    @Nullable
    private final String banner560;

    @SerializedName("catalog_position")
    @Nullable
    private final Integer catalogPosition;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("friends")
    @Nullable
    private final List<Integer> friends;

    @SerializedName("genre")
    @Nullable
    private final String genre;

    @SerializedName("genre_id")
    @Nullable
    private final Integer genreId;

    @SerializedName("icon_139")
    @Nullable
    private final String icon139;

    @SerializedName("icon_150")
    @Nullable
    private final String icon150;

    @SerializedName("icon_16")
    @Nullable
    private final String icon16;

    @SerializedName("icon_278")
    @Nullable
    private final String icon278;

    @SerializedName("icon_576")
    @Nullable
    private final String icon576;

    @SerializedName("icon_75")
    @Nullable
    private final String icon75;

    @SerializedName("id")
    private final int id;

    @SerializedName("international")
    @Nullable
    private final Boolean international;

    @SerializedName("is_in_catalog")
    @Nullable
    private final Integer isInCatalog;

    @SerializedName("is_installed")
    @Nullable
    private final Boolean isInstalled;

    @SerializedName("is_new")
    @Nullable
    private final BaseBoolInt isNew;

    @SerializedName("leaderboard_type")
    @Nullable
    private final AppsAppLeaderboardType leaderboardType;

    @SerializedName("loader_icon")
    @Nullable
    private final String loaderIcon;

    @SerializedName("members_count")
    @Nullable
    private final Integer membersCount;

    @SerializedName("open_in_external_browser")
    @Nullable
    private final Boolean openInExternalBrowser;

    @SerializedName("platform_id")
    @Nullable
    private final String platformId;

    @SerializedName("published_date")
    @Nullable
    private final Integer publishedDate;

    @SerializedName("push_enabled")
    @Nullable
    private final BaseBoolInt pushEnabled;

    @SerializedName("screen_name")
    @Nullable
    private final String screenName;

    @SerializedName("screen_orientation")
    @Nullable
    private final Integer screenOrientation;

    @SerializedName(Area.SECTION_TYPE)
    @Nullable
    private final String section;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final AppsAppType type;

    public AppsApp(@NotNull AppsAppType type, int i11, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable Integer num, @Nullable List<Integer> list, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable Integer num3, @Nullable Boolean bool, @Nullable Integer num4, @Nullable AppsAppLeaderboardType appsAppLeaderboardType, @Nullable Integer num5, @Nullable String str7, @Nullable Integer num6, @Nullable String str8, @Nullable String str9, @Nullable Integer num7, @Nullable Boolean bool2, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable Boolean bool3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.id = i11;
        this.title = title;
        this.authorUrl = str;
        this.banner1120 = str2;
        this.banner560 = str3;
        this.icon16 = str4;
        this.isNew = baseBoolInt;
        this.pushEnabled = baseBoolInt2;
        this.screenOrientation = num;
        this.friends = list;
        this.catalogPosition = num2;
        this.description = str5;
        this.genre = str6;
        this.genreId = num3;
        this.international = bool;
        this.isInCatalog = num4;
        this.leaderboardType = appsAppLeaderboardType;
        this.membersCount = num5;
        this.platformId = str7;
        this.publishedDate = num6;
        this.screenName = str8;
        this.section = str9;
        this.authorOwnerId = num7;
        this.isInstalled = bool2;
        this.icon139 = str10;
        this.icon150 = str11;
        this.icon278 = str12;
        this.icon576 = str13;
        this.backgroundLoaderColor = str14;
        this.loaderIcon = str15;
        this.icon75 = str16;
        this.openInExternalBrowser = bool3;
    }

    public static /* synthetic */ AppsApp copy$default(AppsApp appsApp, AppsAppType appsAppType, int i11, String str, String str2, String str3, String str4, String str5, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, Integer num, List list, Integer num2, String str6, String str7, Integer num3, Boolean bool, Integer num4, AppsAppLeaderboardType appsAppLeaderboardType, Integer num5, String str8, Integer num6, String str9, String str10, Integer num7, Boolean bool2, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool3, int i12, int i13, Object obj) {
        Boolean bool4;
        String str18;
        Integer num8;
        AppsAppLeaderboardType appsAppLeaderboardType2;
        Integer num9;
        String str19;
        Integer num10;
        String str20;
        String str21;
        Integer num11;
        Boolean bool5;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        Integer num12;
        int i14;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        BaseBoolInt baseBoolInt3;
        BaseBoolInt baseBoolInt4;
        Integer num13;
        List list2;
        Integer num14;
        String str33;
        String str34;
        Boolean bool6;
        AppsAppType appsAppType2 = (i12 & 1) != 0 ? appsApp.type : appsAppType;
        int i15 = (i12 & 2) != 0 ? appsApp.id : i11;
        String str35 = (i12 & 4) != 0 ? appsApp.title : str;
        String str36 = (i12 & 8) != 0 ? appsApp.authorUrl : str2;
        String str37 = (i12 & 16) != 0 ? appsApp.banner1120 : str3;
        String str38 = (i12 & 32) != 0 ? appsApp.banner560 : str4;
        String str39 = (i12 & 64) != 0 ? appsApp.icon16 : str5;
        BaseBoolInt baseBoolInt5 = (i12 & 128) != 0 ? appsApp.isNew : baseBoolInt;
        BaseBoolInt baseBoolInt6 = (i12 & 256) != 0 ? appsApp.pushEnabled : baseBoolInt2;
        Integer num15 = (i12 & 512) != 0 ? appsApp.screenOrientation : num;
        List list3 = (i12 & 1024) != 0 ? appsApp.friends : list;
        Integer num16 = (i12 & 2048) != 0 ? appsApp.catalogPosition : num2;
        String str40 = (i12 & 4096) != 0 ? appsApp.description : str6;
        String str41 = (i12 & 8192) != 0 ? appsApp.genre : str7;
        AppsAppType appsAppType3 = appsAppType2;
        Integer num17 = (i12 & 16384) != 0 ? appsApp.genreId : num3;
        Boolean bool7 = (i12 & 32768) != 0 ? appsApp.international : bool;
        Integer num18 = (i12 & 65536) != 0 ? appsApp.isInCatalog : num4;
        AppsAppLeaderboardType appsAppLeaderboardType3 = (i12 & 131072) != 0 ? appsApp.leaderboardType : appsAppLeaderboardType;
        Integer num19 = (i12 & 262144) != 0 ? appsApp.membersCount : num5;
        String str42 = (i12 & 524288) != 0 ? appsApp.platformId : str8;
        Integer num20 = (i12 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? appsApp.publishedDate : num6;
        String str43 = (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? appsApp.screenName : str9;
        String str44 = (i12 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? appsApp.section : str10;
        Integer num21 = (i12 & 8388608) != 0 ? appsApp.authorOwnerId : num7;
        Boolean bool8 = (i12 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? appsApp.isInstalled : bool2;
        String str45 = (i12 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? appsApp.icon139 : str11;
        String str46 = (i12 & 67108864) != 0 ? appsApp.icon150 : str12;
        String str47 = (i12 & 134217728) != 0 ? appsApp.icon278 : str13;
        String str48 = (i12 & 268435456) != 0 ? appsApp.icon576 : str14;
        String str49 = (i12 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? appsApp.backgroundLoaderColor : str15;
        String str50 = (i12 & UCCore.VERIFY_POLICY_QUICK) != 0 ? appsApp.loaderIcon : str16;
        String str51 = (i12 & Integer.MIN_VALUE) != 0 ? appsApp.icon75 : str17;
        if ((i13 & 1) != 0) {
            str18 = str51;
            bool4 = appsApp.openInExternalBrowser;
            appsAppLeaderboardType2 = appsAppLeaderboardType3;
            num9 = num19;
            str19 = str42;
            num10 = num20;
            str20 = str43;
            str21 = str44;
            num11 = num21;
            bool5 = bool8;
            str22 = str45;
            str23 = str46;
            str24 = str47;
            str25 = str48;
            str26 = str49;
            str27 = str50;
            num12 = num17;
            str28 = str35;
            str29 = str36;
            str30 = str37;
            str31 = str38;
            str32 = str39;
            baseBoolInt3 = baseBoolInt5;
            baseBoolInt4 = baseBoolInt6;
            num13 = num15;
            list2 = list3;
            num14 = num16;
            str33 = str40;
            str34 = str41;
            bool6 = bool7;
            num8 = num18;
            i14 = i15;
        } else {
            bool4 = bool3;
            str18 = str51;
            num8 = num18;
            appsAppLeaderboardType2 = appsAppLeaderboardType3;
            num9 = num19;
            str19 = str42;
            num10 = num20;
            str20 = str43;
            str21 = str44;
            num11 = num21;
            bool5 = bool8;
            str22 = str45;
            str23 = str46;
            str24 = str47;
            str25 = str48;
            str26 = str49;
            str27 = str50;
            num12 = num17;
            i14 = i15;
            str28 = str35;
            str29 = str36;
            str30 = str37;
            str31 = str38;
            str32 = str39;
            baseBoolInt3 = baseBoolInt5;
            baseBoolInt4 = baseBoolInt6;
            num13 = num15;
            list2 = list3;
            num14 = num16;
            str33 = str40;
            str34 = str41;
            bool6 = bool7;
        }
        return appsApp.copy(appsAppType3, i14, str28, str29, str30, str31, str32, baseBoolInt3, baseBoolInt4, num13, list2, num14, str33, str34, num12, bool6, num8, appsAppLeaderboardType2, num9, str19, num10, str20, str21, num11, bool5, str22, str23, str24, str25, str26, str27, str18, bool4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AppsAppType getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getScreenOrientation() {
        return this.screenOrientation;
    }

    @Nullable
    public final List<Integer> component11() {
        return this.friends;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Integer getCatalogPosition() {
        return this.catalogPosition;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getGenre() {
        return this.genre;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getGenreId() {
        return this.genreId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Boolean getInternational() {
        return this.international;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Integer getIsInCatalog() {
        return this.isInCatalog;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final AppsAppLeaderboardType getLeaderboardType() {
        return this.leaderboardType;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Integer getMembersCount() {
        return this.membersCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final String getPlatformId() {
        return this.platformId;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final Integer getPublishedDate() {
        return this.publishedDate;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final Integer getAuthorOwnerId() {
        return this.authorOwnerId;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final Boolean getIsInstalled() {
        return this.isInstalled;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final String getIcon139() {
        return this.icon139;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final String getIcon150() {
        return this.icon150;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final String getIcon278() {
        return this.icon278;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final String getIcon576() {
        return this.icon576;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component30, reason: from getter */
    public final String getBackgroundLoaderColor() {
        return this.backgroundLoaderColor;
    }

    @Nullable
    /* renamed from: component31, reason: from getter */
    public final String getLoaderIcon() {
        return this.loaderIcon;
    }

    @Nullable
    /* renamed from: component32, reason: from getter */
    public final String getIcon75() {
        return this.icon75;
    }

    @Nullable
    /* renamed from: component33, reason: from getter */
    public final Boolean getOpenInExternalBrowser() {
        return this.openInExternalBrowser;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getAuthorUrl() {
        return this.authorUrl;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getBanner1120() {
        return this.banner1120;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getBanner560() {
        return this.banner560;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getIcon16() {
        return this.icon16;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BaseBoolInt getIsNew() {
        return this.isNew;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final BaseBoolInt getPushEnabled() {
        return this.pushEnabled;
    }

    @NotNull
    public final AppsApp copy(@NotNull AppsAppType type, int id2, @NotNull String title, @Nullable String authorUrl, @Nullable String banner1120, @Nullable String banner560, @Nullable String icon16, @Nullable BaseBoolInt isNew, @Nullable BaseBoolInt pushEnabled, @Nullable Integer screenOrientation, @Nullable List<Integer> friends, @Nullable Integer catalogPosition, @Nullable String description, @Nullable String genre, @Nullable Integer genreId, @Nullable Boolean international, @Nullable Integer isInCatalog, @Nullable AppsAppLeaderboardType leaderboardType, @Nullable Integer membersCount, @Nullable String platformId, @Nullable Integer publishedDate, @Nullable String screenName, @Nullable String section, @Nullable Integer authorOwnerId, @Nullable Boolean isInstalled, @Nullable String icon139, @Nullable String icon150, @Nullable String icon278, @Nullable String icon576, @Nullable String backgroundLoaderColor, @Nullable String loaderIcon, @Nullable String icon75, @Nullable Boolean openInExternalBrowser) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new AppsApp(type, id2, title, authorUrl, banner1120, banner560, icon16, isNew, pushEnabled, screenOrientation, friends, catalogPosition, description, genre, genreId, international, isInCatalog, leaderboardType, membersCount, platformId, publishedDate, screenName, section, authorOwnerId, isInstalled, icon139, icon150, icon278, icon576, backgroundLoaderColor, loaderIcon, icon75, openInExternalBrowser);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppsApp)) {
            return false;
        }
        AppsApp appsApp = (AppsApp) other;
        return this.type == appsApp.type && this.id == appsApp.id && Intrinsics.areEqual(this.title, appsApp.title) && Intrinsics.areEqual(this.authorUrl, appsApp.authorUrl) && Intrinsics.areEqual(this.banner1120, appsApp.banner1120) && Intrinsics.areEqual(this.banner560, appsApp.banner560) && Intrinsics.areEqual(this.icon16, appsApp.icon16) && this.isNew == appsApp.isNew && this.pushEnabled == appsApp.pushEnabled && Intrinsics.areEqual(this.screenOrientation, appsApp.screenOrientation) && Intrinsics.areEqual(this.friends, appsApp.friends) && Intrinsics.areEqual(this.catalogPosition, appsApp.catalogPosition) && Intrinsics.areEqual(this.description, appsApp.description) && Intrinsics.areEqual(this.genre, appsApp.genre) && Intrinsics.areEqual(this.genreId, appsApp.genreId) && Intrinsics.areEqual(this.international, appsApp.international) && Intrinsics.areEqual(this.isInCatalog, appsApp.isInCatalog) && this.leaderboardType == appsApp.leaderboardType && Intrinsics.areEqual(this.membersCount, appsApp.membersCount) && Intrinsics.areEqual(this.platformId, appsApp.platformId) && Intrinsics.areEqual(this.publishedDate, appsApp.publishedDate) && Intrinsics.areEqual(this.screenName, appsApp.screenName) && Intrinsics.areEqual(this.section, appsApp.section) && Intrinsics.areEqual(this.authorOwnerId, appsApp.authorOwnerId) && Intrinsics.areEqual(this.isInstalled, appsApp.isInstalled) && Intrinsics.areEqual(this.icon139, appsApp.icon139) && Intrinsics.areEqual(this.icon150, appsApp.icon150) && Intrinsics.areEqual(this.icon278, appsApp.icon278) && Intrinsics.areEqual(this.icon576, appsApp.icon576) && Intrinsics.areEqual(this.backgroundLoaderColor, appsApp.backgroundLoaderColor) && Intrinsics.areEqual(this.loaderIcon, appsApp.loaderIcon) && Intrinsics.areEqual(this.icon75, appsApp.icon75) && Intrinsics.areEqual(this.openInExternalBrowser, appsApp.openInExternalBrowser);
    }

    @Nullable
    public final Integer getAuthorOwnerId() {
        return this.authorOwnerId;
    }

    @Nullable
    public final String getAuthorUrl() {
        return this.authorUrl;
    }

    @Nullable
    public final String getBackgroundLoaderColor() {
        return this.backgroundLoaderColor;
    }

    @Nullable
    public final String getBanner1120() {
        return this.banner1120;
    }

    @Nullable
    public final String getBanner560() {
        return this.banner560;
    }

    @Nullable
    public final Integer getCatalogPosition() {
        return this.catalogPosition;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final List<Integer> getFriends() {
        return this.friends;
    }

    @Nullable
    public final String getGenre() {
        return this.genre;
    }

    @Nullable
    public final Integer getGenreId() {
        return this.genreId;
    }

    @Nullable
    public final String getIcon139() {
        return this.icon139;
    }

    @Nullable
    public final String getIcon150() {
        return this.icon150;
    }

    @Nullable
    public final String getIcon16() {
        return this.icon16;
    }

    @Nullable
    public final String getIcon278() {
        return this.icon278;
    }

    @Nullable
    public final String getIcon576() {
        return this.icon576;
    }

    @Nullable
    public final String getIcon75() {
        return this.icon75;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final Boolean getInternational() {
        return this.international;
    }

    @Nullable
    public final AppsAppLeaderboardType getLeaderboardType() {
        return this.leaderboardType;
    }

    @Nullable
    public final String getLoaderIcon() {
        return this.loaderIcon;
    }

    @Nullable
    public final Integer getMembersCount() {
        return this.membersCount;
    }

    @Nullable
    public final Boolean getOpenInExternalBrowser() {
        return this.openInExternalBrowser;
    }

    @Nullable
    public final String getPlatformId() {
        return this.platformId;
    }

    @Nullable
    public final Integer getPublishedDate() {
        return this.publishedDate;
    }

    @Nullable
    public final BaseBoolInt getPushEnabled() {
        return this.pushEnabled;
    }

    @Nullable
    public final String getScreenName() {
        return this.screenName;
    }

    @Nullable
    public final Integer getScreenOrientation() {
        return this.screenOrientation;
    }

    @Nullable
    public final String getSection() {
        return this.section;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final AppsAppType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.authorUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.banner1120;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.banner560;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.icon16;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.isNew;
        int iHashCode6 = (iHashCode5 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseBoolInt baseBoolInt2 = this.pushEnabled;
        int iHashCode7 = (iHashCode6 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        Integer num = this.screenOrientation;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list = this.friends;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.catalogPosition;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.genre;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.genreId;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.international;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num4 = this.isInCatalog;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        AppsAppLeaderboardType appsAppLeaderboardType = this.leaderboardType;
        int iHashCode16 = (iHashCode15 + (appsAppLeaderboardType == null ? 0 : appsAppLeaderboardType.hashCode())) * 31;
        Integer num5 = this.membersCount;
        int iHashCode17 = (iHashCode16 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str7 = this.platformId;
        int iHashCode18 = (iHashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num6 = this.publishedDate;
        int iHashCode19 = (iHashCode18 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str8 = this.screenName;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.section;
        int iHashCode21 = (iHashCode20 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num7 = this.authorOwnerId;
        int iHashCode22 = (iHashCode21 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Boolean bool2 = this.isInstalled;
        int iHashCode23 = (iHashCode22 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str10 = this.icon139;
        int iHashCode24 = (iHashCode23 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.icon150;
        int iHashCode25 = (iHashCode24 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.icon278;
        int iHashCode26 = (iHashCode25 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.icon576;
        int iHashCode27 = (iHashCode26 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.backgroundLoaderColor;
        int iHashCode28 = (iHashCode27 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.loaderIcon;
        int iHashCode29 = (iHashCode28 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.icon75;
        int iHashCode30 = (iHashCode29 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool3 = this.openInExternalBrowser;
        return iHashCode30 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @Nullable
    public final Integer isInCatalog() {
        return this.isInCatalog;
    }

    @Nullable
    public final Boolean isInstalled() {
        return this.isInstalled;
    }

    @Nullable
    public final BaseBoolInt isNew() {
        return this.isNew;
    }

    @NotNull
    public String toString() {
        return "AppsApp(type=" + this.type + ", id=" + this.id + ", title=" + this.title + ", authorUrl=" + this.authorUrl + ", banner1120=" + this.banner1120 + ", banner560=" + this.banner560 + ", icon16=" + this.icon16 + ", isNew=" + this.isNew + ", pushEnabled=" + this.pushEnabled + ", screenOrientation=" + this.screenOrientation + ", friends=" + this.friends + ", catalogPosition=" + this.catalogPosition + ", description=" + this.description + ", genre=" + this.genre + ", genreId=" + this.genreId + ", international=" + this.international + ", isInCatalog=" + this.isInCatalog + ", leaderboardType=" + this.leaderboardType + ", membersCount=" + this.membersCount + ", platformId=" + this.platformId + ", publishedDate=" + this.publishedDate + ", screenName=" + this.screenName + ", section=" + this.section + ", authorOwnerId=" + this.authorOwnerId + ", isInstalled=" + this.isInstalled + ", icon139=" + this.icon139 + ", icon150=" + this.icon150 + ", icon278=" + this.icon278 + ", icon576=" + this.icon576 + ", backgroundLoaderColor=" + this.backgroundLoaderColor + ", loaderIcon=" + this.loaderIcon + ", icon75=" + this.icon75 + ", openInExternalBrowser=" + this.openInExternalBrowser + ")";
    }

    public /* synthetic */ AppsApp(AppsAppType appsAppType, int i11, String str, String str2, String str3, String str4, String str5, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, Integer num, List list, Integer num2, String str6, String str7, Integer num3, Boolean bool, Integer num4, AppsAppLeaderboardType appsAppLeaderboardType, Integer num5, String str8, Integer num6, String str9, String str10, Integer num7, Boolean bool2, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool3, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(appsAppType, i11, str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? null : str5, (i12 & 128) != 0 ? null : baseBoolInt, (i12 & 256) != 0 ? null : baseBoolInt2, (i12 & 512) != 0 ? null : num, (i12 & 1024) != 0 ? null : list, (i12 & 2048) != 0 ? null : num2, (i12 & 4096) != 0 ? null : str6, (i12 & 8192) != 0 ? null : str7, (i12 & 16384) != 0 ? null : num3, (32768 & i12) != 0 ? null : bool, (65536 & i12) != 0 ? null : num4, (131072 & i12) != 0 ? null : appsAppLeaderboardType, (262144 & i12) != 0 ? null : num5, (524288 & i12) != 0 ? null : str8, (1048576 & i12) != 0 ? null : num6, (2097152 & i12) != 0 ? null : str9, (4194304 & i12) != 0 ? null : str10, (8388608 & i12) != 0 ? null : num7, (16777216 & i12) != 0 ? null : bool2, (33554432 & i12) != 0 ? null : str11, (67108864 & i12) != 0 ? null : str12, (134217728 & i12) != 0 ? null : str13, (268435456 & i12) != 0 ? null : str14, (536870912 & i12) != 0 ? null : str15, (1073741824 & i12) != 0 ? null : str16, (i12 & Integer.MIN_VALUE) != 0 ? null : str17, (i13 & 1) != 0 ? null : bool3);
    }
}
