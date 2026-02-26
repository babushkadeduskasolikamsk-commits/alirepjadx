package com.aliexpress.aer.affiliate.tracker.repository.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.google.gson.annotations.SerializedName;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class NewPageViewRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f16813d;

    /* renamed from: e */
    public final Class f16814e = Unit.class;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/NewPageViewRequest$RequestBody;", "", "itemId", "", "sourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getSourceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @SerializedName("item_id")
        @Nullable
        private final String itemId;

        @SerializedName("source_id")
        @Nullable
        private final String sourceId;

        public RequestBody(@Nullable String str, @Nullable String str2) {
            this.itemId = str;
            this.sourceId = str2;
        }

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = requestBody.itemId;
            }
            if ((i11 & 2) != 0) {
                str2 = requestBody.sourceId;
            }
            return requestBody.copy(str, str2);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final RequestBody copy(@Nullable String itemId, @Nullable String sourceId) {
            return new RequestBody(itemId, sourceId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.itemId, requestBody.itemId) && Intrinsics.areEqual(this.sourceId, requestBody.sourceId);
        }

        @Nullable
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        public final String getSourceId() {
            return this.sourceId;
        }

        public int hashCode() {
            String str = this.itemId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sourceId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RequestBody(itemId=" + this.itemId + ", sourceId=" + this.sourceId + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.request.NewPageViewRequest$a */
    public static final class C4620a implements Function1 {

        /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.request.NewPageViewRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "affiliate/tracking/v1/page-view";
            }
        }

        /* renamed from: a */
        public final void m19344a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19344a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public NewPageViewRequest(String str, String str2) {
        this.f16813d = AbstractC20196j.m64681f(this, new RequestBody(str, str2));
        m52098a(new C4620a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f16813d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f16814e;
    }
}
