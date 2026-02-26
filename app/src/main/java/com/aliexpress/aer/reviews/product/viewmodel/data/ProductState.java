package com.aliexpress.aer.reviews.product.viewmodel.data;

import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.model.Status;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001:\u0005BCDEFB\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012$\b\u0002\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011`\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J%\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011`\u0012HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010'J\t\u0010:\u001a\u00020\u0016HÆ\u0003J\t\u0010;\u001a\u00020\u0018HÆ\u0003J\u009e\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2$\b\u0002\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011`\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020.HÖ\u0001J\t\u0010A\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010#R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010#R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010#R-\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u0006G"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState;", "", "rating", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Rating;", "page", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page;", "config", "Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;", "comment", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;", "isAnonymously", "", "isEditable", "isAllPhotosUploaded", "photos", "Ljava/util/LinkedHashMap;", "", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;", "Lkotlin/collections/LinkedHashMap;", "sentReviewId", "", "detailization", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;", "sendButton", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$SendButton;", "<init>", "(Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Rating;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page;Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;ZZZLjava/util/LinkedHashMap;Ljava/lang/Long;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$SendButton;)V", "getRating", "()Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Rating;", "getPage", "()Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page;", "getConfig", "()Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;", "getComment", "()Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;", "()Z", "getPhotos", "()Ljava/util/LinkedHashMap;", "getSentReviewId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDetailization", "()Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;", "getSendButton", "()Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$SendButton;", "notErrorPhotoCount", "", "getNotErrorPhotoCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Rating;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page;Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;ZZZLjava/util/LinkedHashMap;Ljava/lang/Long;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$SendButton;)Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState;", "equals", "other", "hashCode", "toString", "Rating", "Detailization", "Comment", "SendButton", "Page", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nProductState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductState.kt\ncom/aliexpress/aer/reviews/product/viewmodel/data/ProductState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1788#2,4:47\n*S KotlinDebug\n*F\n+ 1 ProductState.kt\ncom/aliexpress/aer/reviews/product/viewmodel/data/ProductState\n*L\n22#1:47,4\n*E\n"})
/* loaded from: classes4.dex */
public final /* data */ class ProductState {

    @NotNull
    private final Comment comment;

    @Nullable
    private final ConfigResult config;

    @NotNull
    private final Detailization detailization;
    private final boolean isAllPhotosUploaded;
    private final boolean isAnonymously;
    private final boolean isEditable;

    @NotNull
    private final Page page;

    @NotNull
    private final LinkedHashMap<String, Photo> photos;

    @Nullable
    private final Rating rating;

    @NotNull
    private final SendButton sendButton;

    @Nullable
    private final Long sentReviewId;

    @Keep
    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;", "", "commentLimitExceeded", "", "text", "", "<init>", "(ZLjava/lang/String;)V", "getCommentLimitExceeded", "()Z", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Comment {
        private final boolean commentLimitExceeded;

        @Nullable
        private final String text;

        public Comment() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Comment copy$default(Comment comment, boolean z11, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = comment.commentLimitExceeded;
            }
            if ((i11 & 2) != 0) {
                str = comment.text;
            }
            return comment.copy(z11, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getCommentLimitExceeded() {
            return this.commentLimitExceeded;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final Comment copy(boolean commentLimitExceeded, @Nullable String text) {
            return new Comment(commentLimitExceeded, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Comment)) {
                return false;
            }
            Comment comment = (Comment) other;
            return this.commentLimitExceeded == comment.commentLimitExceeded && Intrinsics.areEqual(this.text, comment.text);
        }

        public final boolean getCommentLimitExceeded() {
            return this.commentLimitExceeded;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iM11299a = AbstractC2394o.m11299a(this.commentLimitExceeded) * 31;
            String str = this.text;
            return iM11299a + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Comment(commentLimitExceeded=" + this.commentLimitExceeded + ", text=" + this.text + ")";
        }

        public Comment(boolean z11, @Nullable String str) {
            this.commentLimitExceeded = z11;
            this.text = str;
        }

        public /* synthetic */ Comment(boolean z11, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str);
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;", "", "isUserRecommendation", "", "ratings", "", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRatings", "()Ljava/util/Map;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/Map;)Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;", "equals", "other", "hashCode", "toString", "", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Detailization {

        @Nullable
        private final Boolean isUserRecommendation;

        @Nullable
        private final Map<Long, Integer> ratings;

        public Detailization() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Detailization copy$default(Detailization detailization, Boolean bool, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bool = detailization.isUserRecommendation;
            }
            if ((i11 & 2) != 0) {
                map = detailization.ratings;
            }
            return detailization.copy(bool, map);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final Boolean getIsUserRecommendation() {
            return this.isUserRecommendation;
        }

        @Nullable
        public final Map<Long, Integer> component2() {
            return this.ratings;
        }

        @NotNull
        public final Detailization copy(@Nullable Boolean isUserRecommendation, @Nullable Map<Long, Integer> ratings) {
            return new Detailization(isUserRecommendation, ratings);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detailization)) {
                return false;
            }
            Detailization detailization = (Detailization) other;
            return Intrinsics.areEqual(this.isUserRecommendation, detailization.isUserRecommendation) && Intrinsics.areEqual(this.ratings, detailization.ratings);
        }

        @Nullable
        public final Map<Long, Integer> getRatings() {
            return this.ratings;
        }

        public int hashCode() {
            Boolean bool = this.isUserRecommendation;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Map<Long, Integer> map = this.ratings;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        @Nullable
        public final Boolean isUserRecommendation() {
            return this.isUserRecommendation;
        }

        @NotNull
        public String toString() {
            return "Detailization(isUserRecommendation=" + this.isUserRecommendation + ", ratings=" + this.ratings + ")";
        }

        public Detailization(@Nullable Boolean bool, @Nullable Map<Long, Integer> map) {
            this.isUserRecommendation = bool;
            this.ratings = map;
        }

        public /* synthetic */ Detailization(Boolean bool, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : map);
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0003\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page;", "", "", "isLoading", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page$a;", "error", "<init>", "(ZLcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page$a;)V", "component1", "()Z", "component2", "()Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page$a;", "copy", "(ZLcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page$a;)Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Page$a;", "getError", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Page {

        @Nullable
        private final C7380a error;
        private final boolean isLoading;

        /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.data.ProductState$Page$a */
        public static final class C7380a {

            /* renamed from: a */
            public final Exception f23028a;

            public C7380a(Exception exc) {
                this.f23028a = exc;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C7380a) && Intrinsics.areEqual(this.f23028a, ((C7380a) obj).f23028a);
            }

            public int hashCode() {
                Exception exc = this.f23028a;
                if (exc == null) {
                    return 0;
                }
                return exc.hashCode();
            }

            public String toString() {
                return "Error(exception=" + this.f23028a + ")";
            }
        }

        public Page() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Page copy$default(Page page, boolean z11, C7380a c7380a, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = page.isLoading;
            }
            if ((i11 & 2) != 0) {
                c7380a = page.error;
            }
            return page.copy(z11, c7380a);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final C7380a getError() {
            return this.error;
        }

        @NotNull
        public final Page copy(boolean isLoading, @Nullable C7380a error) {
            return new Page(isLoading, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Page)) {
                return false;
            }
            Page page = (Page) other;
            return this.isLoading == page.isLoading && Intrinsics.areEqual(this.error, page.error);
        }

        @Nullable
        public final C7380a getError() {
            return this.error;
        }

        public int hashCode() {
            int iM11299a = AbstractC2394o.m11299a(this.isLoading) * 31;
            C7380a c7380a = this.error;
            return iM11299a + (c7380a == null ? 0 : c7380a.hashCode());
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @NotNull
        public String toString() {
            return "Page(isLoading=" + this.isLoading + ", error=" + this.error + ")";
        }

        public Page(boolean z11, @Nullable C7380a c7380a) {
            this.isLoading = z11;
            this.error = c7380a;
        }

        public /* synthetic */ Page(boolean z11, C7380a c7380a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? true : z11, (i11 & 2) != 0 ? null : c7380a);
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Rating;", "", "value", "", ShareConstants.SHARE_TITLE, "", "<init>", "(FLjava/lang/String;)V", "getValue", "()F", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Rating {

        @Nullable
        private final String title;
        private final float value;

        public Rating(float f11, @Nullable String str) {
            this.value = f11;
            this.title = str;
        }

        public static /* synthetic */ Rating copy$default(Rating rating, float f11, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                f11 = rating.value;
            }
            if ((i11 & 2) != 0) {
                str = rating.title;
            }
            return rating.copy(f11, str);
        }

        /* renamed from: component1, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final Rating copy(float value, @Nullable String title) {
            return new Rating(value, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Float.compare(this.value, rating.value) == 0 && Intrinsics.areEqual(this.title, rating.title);
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public final float getValue() {
            return this.value;
        }

        public int hashCode() {
            int iFloatToIntBits = Float.floatToIntBits(this.value) * 31;
            String str = this.title;
            return iFloatToIntBits + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating(value=" + this.value + ", title=" + this.title + ")";
        }

        public /* synthetic */ Rating(float f11, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(f11, (i11 & 2) != 0 ? null : str);
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$SendButton;", "", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "isEnabled", "", "state", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class SendButton {

        @NotNull
        private final String text;

        public SendButton() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ SendButton copy$default(SendButton sendButton, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = sendButton.text;
            }
            return sendButton.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final SendButton copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new SendButton(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendButton) && Intrinsics.areEqual(this.text, ((SendButton) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public final boolean isEnabled(@NotNull ProductState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return !state.getComment().getCommentLimitExceeded() && state.isAllPhotosUploaded() && state.isEditable();
        }

        @NotNull
        public String toString() {
            return "SendButton(text=" + this.text + ")";
        }

        public SendButton(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public /* synthetic */ SendButton(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str);
        }
    }

    public ProductState() {
        this(null, null, null, null, false, false, false, null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null);
    }

    public static /* synthetic */ ProductState copy$default(ProductState productState, Rating rating, Page page, ConfigResult configResult, Comment comment, boolean z11, boolean z12, boolean z13, LinkedHashMap linkedHashMap, Long l11, Detailization detailization, SendButton sendButton, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            rating = productState.rating;
        }
        if ((i11 & 2) != 0) {
            page = productState.page;
        }
        if ((i11 & 4) != 0) {
            configResult = productState.config;
        }
        if ((i11 & 8) != 0) {
            comment = productState.comment;
        }
        if ((i11 & 16) != 0) {
            z11 = productState.isAnonymously;
        }
        if ((i11 & 32) != 0) {
            z12 = productState.isEditable;
        }
        if ((i11 & 64) != 0) {
            z13 = productState.isAllPhotosUploaded;
        }
        if ((i11 & 128) != 0) {
            linkedHashMap = productState.photos;
        }
        if ((i11 & 256) != 0) {
            l11 = productState.sentReviewId;
        }
        if ((i11 & 512) != 0) {
            detailization = productState.detailization;
        }
        if ((i11 & 1024) != 0) {
            sendButton = productState.sendButton;
        }
        Detailization detailization2 = detailization;
        SendButton sendButton2 = sendButton;
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        Long l12 = l11;
        boolean z14 = z12;
        boolean z15 = z13;
        boolean z16 = z11;
        ConfigResult configResult2 = configResult;
        return productState.copy(rating, page, configResult2, comment, z16, z14, z15, linkedHashMap2, l12, detailization2, sendButton2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final Detailization getDetailization() {
        return this.detailization;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final SendButton getSendButton() {
        return this.sendButton;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Page getPage() {
        return this.page;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final ConfigResult getConfig() {
        return this.config;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Comment getComment() {
        return this.comment;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsAnonymously() {
        return this.isAnonymously;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsAllPhotosUploaded() {
        return this.isAllPhotosUploaded;
    }

    @NotNull
    public final LinkedHashMap<String, Photo> component8() {
        return this.photos;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Long getSentReviewId() {
        return this.sentReviewId;
    }

    @NotNull
    public final ProductState copy(@Nullable Rating rating, @NotNull Page page, @Nullable ConfigResult config, @NotNull Comment comment, boolean isAnonymously, boolean isEditable, boolean isAllPhotosUploaded, @NotNull LinkedHashMap<String, Photo> photos, @Nullable Long sentReviewId, @NotNull Detailization detailization, @NotNull SendButton sendButton) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(detailization, "detailization");
        Intrinsics.checkNotNullParameter(sendButton, "sendButton");
        return new ProductState(rating, page, config, comment, isAnonymously, isEditable, isAllPhotosUploaded, photos, sentReviewId, detailization, sendButton);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductState)) {
            return false;
        }
        ProductState productState = (ProductState) other;
        return Intrinsics.areEqual(this.rating, productState.rating) && Intrinsics.areEqual(this.page, productState.page) && Intrinsics.areEqual(this.config, productState.config) && Intrinsics.areEqual(this.comment, productState.comment) && this.isAnonymously == productState.isAnonymously && this.isEditable == productState.isEditable && this.isAllPhotosUploaded == productState.isAllPhotosUploaded && Intrinsics.areEqual(this.photos, productState.photos) && Intrinsics.areEqual(this.sentReviewId, productState.sentReviewId) && Intrinsics.areEqual(this.detailization, productState.detailization) && Intrinsics.areEqual(this.sendButton, productState.sendButton);
    }

    @NotNull
    public final Comment getComment() {
        return this.comment;
    }

    @Nullable
    public final ConfigResult getConfig() {
        return this.config;
    }

    @NotNull
    public final Detailization getDetailization() {
        return this.detailization;
    }

    public final int getNotErrorPhotoCount() {
        Collection<Photo> collectionValues = this.photos.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Photo> collection = collectionValues;
        int i11 = 0;
        if (collection.isEmpty()) {
            return 0;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!(((Photo) it.next()).getStatus() instanceof Status.Error) && (i11 = i11 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i11;
    }

    @NotNull
    public final Page getPage() {
        return this.page;
    }

    @NotNull
    public final LinkedHashMap<String, Photo> getPhotos() {
        return this.photos;
    }

    @Nullable
    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    public final SendButton getSendButton() {
        return this.sendButton;
    }

    @Nullable
    public final Long getSentReviewId() {
        return this.sentReviewId;
    }

    public int hashCode() {
        Rating rating = this.rating;
        int iHashCode = (((rating == null ? 0 : rating.hashCode()) * 31) + this.page.hashCode()) * 31;
        ConfigResult configResult = this.config;
        int iHashCode2 = (((((((((((iHashCode + (configResult == null ? 0 : configResult.hashCode())) * 31) + this.comment.hashCode()) * 31) + AbstractC2394o.m11299a(this.isAnonymously)) * 31) + AbstractC2394o.m11299a(this.isEditable)) * 31) + AbstractC2394o.m11299a(this.isAllPhotosUploaded)) * 31) + this.photos.hashCode()) * 31;
        Long l11 = this.sentReviewId;
        return ((((iHashCode2 + (l11 != null ? l11.hashCode() : 0)) * 31) + this.detailization.hashCode()) * 31) + this.sendButton.hashCode();
    }

    public final boolean isAllPhotosUploaded() {
        return this.isAllPhotosUploaded;
    }

    public final boolean isAnonymously() {
        return this.isAnonymously;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    @NotNull
    public String toString() {
        return "ProductState(rating=" + this.rating + ", page=" + this.page + ", config=" + this.config + ", comment=" + this.comment + ", isAnonymously=" + this.isAnonymously + ", isEditable=" + this.isEditable + ", isAllPhotosUploaded=" + this.isAllPhotosUploaded + ", photos=" + this.photos + ", sentReviewId=" + this.sentReviewId + ", detailization=" + this.detailization + ", sendButton=" + this.sendButton + ")";
    }

    public ProductState(@Nullable Rating rating, @NotNull Page page, @Nullable ConfigResult configResult, @NotNull Comment comment, boolean z11, boolean z12, boolean z13, @NotNull LinkedHashMap<String, Photo> photos, @Nullable Long l11, @NotNull Detailization detailization, @NotNull SendButton sendButton) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(detailization, "detailization");
        Intrinsics.checkNotNullParameter(sendButton, "sendButton");
        this.rating = rating;
        this.page = page;
        this.config = configResult;
        this.comment = comment;
        this.isAnonymously = z11;
        this.isEditable = z12;
        this.isAllPhotosUploaded = z13;
        this.photos = photos;
        this.sentReviewId = l11;
        this.detailization = detailization;
        this.sendButton = sendButton;
    }

    public /* synthetic */ ProductState(Rating rating, Page page, ConfigResult configResult, Comment comment, boolean z11, boolean z12, boolean z13, LinkedHashMap linkedHashMap, Long l11, Detailization detailization, SendButton sendButton, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        Page page2;
        Comment comment2;
        Detailization detailization2;
        SendButton sendButton2;
        Page.C7380a c7380a = null;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        rating = (i11 & 1) != 0 ? null : rating;
        int i12 = 3;
        if ((i11 & 2) != 0) {
            page2 = new Page(z, c7380a, i12, b18 == true ? 1 : 0);
        } else {
            page2 = page;
        }
        ConfigResult configResult2 = (i11 & 4) != 0 ? null : configResult;
        if ((i11 & 8) != 0) {
            comment2 = new Comment(z, b17 == true ? 1 : 0, i12, b16 == true ? 1 : 0);
        } else {
            comment2 = comment;
        }
        z = (i11 & 16) == 0 ? z11 : false;
        int i13 = 1;
        boolean z14 = (i11 & 32) != 0 ? true : z12;
        boolean z15 = (i11 & 64) != 0 ? true : z13;
        LinkedHashMap linkedHashMap2 = (i11 & 128) != 0 ? new LinkedHashMap() : linkedHashMap;
        Long l12 = (i11 & 256) != 0 ? null : l11;
        if ((i11 & 512) != 0) {
            detailization2 = new Detailization(b15 == true ? 1 : 0, b14 == true ? 1 : 0, i12, b13 == true ? 1 : 0);
        } else {
            detailization2 = detailization;
        }
        if ((i11 & 1024) != 0) {
            sendButton2 = new SendButton(b12 == true ? 1 : 0, i13, b11 == true ? 1 : 0);
        } else {
            sendButton2 = sendButton;
        }
        this(rating, page2, configResult2, comment2, z, z14, z15, linkedHashMap2, l12, detailization2, sendButton2);
    }
}
