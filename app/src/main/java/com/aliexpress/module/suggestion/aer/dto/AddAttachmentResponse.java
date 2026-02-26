package com.aliexpress.module.suggestion.aer.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/module/suggestion/aer/dto/AddAttachmentResponse;", "", "data", "Lcom/aliexpress/module/suggestion/aer/dto/AddAttachmentResponseData;", "<init>", "(Lcom/aliexpress/module/suggestion/aer/dto/AddAttachmentResponseData;)V", "getData", "()Lcom/aliexpress/module/suggestion/aer/dto/AddAttachmentResponseData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-suggestion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AddAttachmentResponse {

    @SerializedName("data")
    @NotNull
    private final AddAttachmentResponseData data;

    public AddAttachmentResponse(@NotNull AddAttachmentResponseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public static /* synthetic */ AddAttachmentResponse copy$default(AddAttachmentResponse addAttachmentResponse, AddAttachmentResponseData addAttachmentResponseData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            addAttachmentResponseData = addAttachmentResponse.data;
        }
        return addAttachmentResponse.copy(addAttachmentResponseData);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AddAttachmentResponseData getData() {
        return this.data;
    }

    @NotNull
    public final AddAttachmentResponse copy(@NotNull AddAttachmentResponseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new AddAttachmentResponse(data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AddAttachmentResponse) && Intrinsics.areEqual(this.data, ((AddAttachmentResponse) other).data);
    }

    @NotNull
    public final AddAttachmentResponseData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "AddAttachmentResponse(data=" + this.data + ")";
    }
}
