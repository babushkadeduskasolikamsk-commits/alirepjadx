package com.aliexpress.aer.search.image.mixer.events;

import androidx.annotation.Keep;
import com.aliexpress.aer.search.image.mixer.events.ErrorResponse;
import com.aliexpress.aer.search.image.mixer.events.UploadImageResponse;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22159q2;

@Keep
@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;", "", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;", "data", "Lcom/aliexpress/aer/search/image/mixer/events/ErrorResponse;", "error", "<init>", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;Lcom/aliexpress/aer/search/image/mixer/events/ErrorResponse;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;Lcom/aliexpress/aer/search/image/mixer/events/ErrorResponse;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_aer_search_image_release", "(Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;", "component2", "()Lcom/aliexpress/aer/search/image/mixer/events/ErrorResponse;", "copy", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;Lcom/aliexpress/aer/search/image/mixer/events/ErrorResponse;)Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;", "getData", "Lcom/aliexpress/aer/search/image/mixer/events/ErrorResponse;", "getError", "Companion", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class BaseResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final UploadImageResponse data;

    @Nullable
    private final ErrorResponse error;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;", "serializer", "()Lqa0/b;", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C7426a.f23154a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BaseResponse() {
        this((UploadImageResponse) null, (ErrorResponse) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ BaseResponse copy$default(BaseResponse baseResponse, UploadImageResponse uploadImageResponse, ErrorResponse errorResponse, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uploadImageResponse = baseResponse.data;
        }
        if ((i11 & 2) != 0) {
            errorResponse = baseResponse.error;
        }
        return baseResponse.copy(uploadImageResponse, errorResponse);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_aer_search_image_release(BaseResponse self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.data != null) {
            output.mo60156D(serialDesc, 0, UploadImageResponse.C7429a.f23157a, self.data);
        }
        if (!output.mo60133u(serialDesc, 1) && self.error == null) {
            return;
        }
        output.mo60156D(serialDesc, 1, ErrorResponse.C7427a.f23155a, self.error);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final UploadImageResponse getData() {
        return this.data;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final ErrorResponse getError() {
        return this.error;
    }

    @NotNull
    public final BaseResponse copy(@Nullable UploadImageResponse data, @Nullable ErrorResponse error) {
        return new BaseResponse(data, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseResponse)) {
            return false;
        }
        BaseResponse baseResponse = (BaseResponse) other;
        return Intrinsics.areEqual(this.data, baseResponse.data) && Intrinsics.areEqual(this.error, baseResponse.error);
    }

    @Nullable
    public final UploadImageResponse getData() {
        return this.data;
    }

    @Nullable
    public final ErrorResponse getError() {
        return this.error;
    }

    public int hashCode() {
        UploadImageResponse uploadImageResponse = this.data;
        int iHashCode = (uploadImageResponse == null ? 0 : uploadImageResponse.hashCode()) * 31;
        ErrorResponse errorResponse = this.error;
        return iHashCode + (errorResponse != null ? errorResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaseResponse(data=" + this.data + ", error=" + this.error + ")";
    }

    public /* synthetic */ BaseResponse(int i11, UploadImageResponse uploadImageResponse, ErrorResponse errorResponse, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.data = null;
        } else {
            this.data = uploadImageResponse;
        }
        if ((i11 & 2) == 0) {
            this.error = null;
        } else {
            this.error = errorResponse;
        }
    }

    public BaseResponse(@Nullable UploadImageResponse uploadImageResponse, @Nullable ErrorResponse errorResponse) {
        this.data = uploadImageResponse;
        this.error = errorResponse;
    }

    public /* synthetic */ BaseResponse(UploadImageResponse uploadImageResponse, ErrorResponse errorResponse, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : uploadImageResponse, (i11 & 2) != 0 ? null : errorResponse);
    }
}
