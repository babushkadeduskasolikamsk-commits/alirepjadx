package com.p130vk.sdk.api.leadForms.dto;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItemOption;", "", Constants.ScionAnalytics.PARAM_LABEL, "", ExperimentGroupDO.COLUMN_KEY, "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getLabel", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeadFormsQuestionItemOption {

    @SerializedName(ExperimentGroupDO.COLUMN_KEY)
    @Nullable
    private final String key;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    @NotNull
    private final String label;

    public LeadFormsQuestionItemOption(@NotNull String label, @Nullable String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.key = str;
    }

    public static /* synthetic */ LeadFormsQuestionItemOption copy$default(LeadFormsQuestionItemOption leadFormsQuestionItemOption, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = leadFormsQuestionItemOption.label;
        }
        if ((i11 & 2) != 0) {
            str2 = leadFormsQuestionItemOption.key;
        }
        return leadFormsQuestionItemOption.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final LeadFormsQuestionItemOption copy(@NotNull String label, @Nullable String key) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new LeadFormsQuestionItemOption(label, key);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeadFormsQuestionItemOption)) {
            return false;
        }
        LeadFormsQuestionItemOption leadFormsQuestionItemOption = (LeadFormsQuestionItemOption) other;
        return Intrinsics.areEqual(this.label, leadFormsQuestionItemOption.label) && Intrinsics.areEqual(this.key, leadFormsQuestionItemOption.key);
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.key;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "LeadFormsQuestionItemOption(label=" + this.label + ", key=" + this.key + ")";
    }

    public /* synthetic */ LeadFormsQuestionItemOption(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2);
    }
}
