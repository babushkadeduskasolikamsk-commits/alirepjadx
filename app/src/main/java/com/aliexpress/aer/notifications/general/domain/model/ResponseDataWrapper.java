package com.aliexpress.aer.notifications.general.domain.model;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper;", "", "Success", "OptInCompleted", "RequestFailed", "Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper$OptInCompleted;", "Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper$RequestFailed;", "Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper$Success;", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public interface ResponseDataWrapper {

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper$OptInCompleted;", "Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper;", "<init>", "()V", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class OptInCompleted implements ResponseDataWrapper {

        @NotNull
        public static final OptInCompleted INSTANCE = new OptInCompleted();

        private OptInCompleted() {
        }
    }

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper$RequestFailed;", "Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper;", UCCore.EVENT_EXCEPTION, "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestFailed implements ResponseDataWrapper {

        @Nullable
        private final Exception exception;

        public RequestFailed() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ RequestFailed copy$default(RequestFailed requestFailed, Exception exc, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                exc = requestFailed.exception;
            }
            return requestFailed.copy(exc);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @NotNull
        public final RequestFailed copy(@Nullable Exception exception) {
            return new RequestFailed(exception);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestFailed) && Intrinsics.areEqual(this.exception, ((RequestFailed) other).exception);
        }

        @Nullable
        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            Exception exc = this.exception;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestFailed(exception=" + this.exception + ")";
        }

        public RequestFailed(@Nullable Exception exc) {
            this.exception = exc;
        }

        public /* synthetic */ RequestFailed(Exception exc, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : exc);
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper$Success;", "Lcom/aliexpress/aer/notifications/general/domain/model/ResponseDataWrapper;", "info", "Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "<init>", "(Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;)V", "getInfo", "()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Success implements ResponseDataWrapper {

        @Nullable
        private final BaseNotificationsInfo info;

        public Success(@Nullable BaseNotificationsInfo baseNotificationsInfo) {
            this.info = baseNotificationsInfo;
        }

        public static /* synthetic */ Success copy$default(Success success, BaseNotificationsInfo baseNotificationsInfo, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                baseNotificationsInfo = success.info;
            }
            return success.copy(baseNotificationsInfo);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final BaseNotificationsInfo getInfo() {
            return this.info;
        }

        @NotNull
        public final Success copy(@Nullable BaseNotificationsInfo info) {
            return new Success(info);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.info, ((Success) other).info);
        }

        @Nullable
        public final BaseNotificationsInfo getInfo() {
            return this.info;
        }

        public int hashCode() {
            BaseNotificationsInfo baseNotificationsInfo = this.info;
            if (baseNotificationsInfo == null) {
                return 0;
            }
            return baseNotificationsInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(info=" + this.info + ")";
        }
    }
}
