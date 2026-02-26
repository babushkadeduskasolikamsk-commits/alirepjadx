package com.p130vk.sdk.api.leadForms.dto;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, m57991d2 = {"Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItem;", "", ExperimentGroupDO.COLUMN_KEY, "", "type", "Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItem$Type;", Constants.ScionAnalytics.PARAM_LABEL, "options", "", "Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItemOption;", "(Ljava/lang/String;Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItem$Type;Ljava/lang/String;Ljava/util/List;)V", "getKey", "()Ljava/lang/String;", "getLabel", "getOptions", "()Ljava/util/List;", "getType", "()Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItem$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeadFormsQuestionItem {

    @SerializedName(ExperimentGroupDO.COLUMN_KEY)
    @NotNull
    private final String key;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    @Nullable
    private final String label;

    @SerializedName("options")
    @Nullable
    private final List<LeadFormsQuestionItemOption> options;

    @SerializedName("type")
    @NotNull
    private final Type type;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItem$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "INPUT", "TEXTAREA", "RADIO", "CHECKBOX", "SELECT", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Type {
        INPUT("input"),
        TEXTAREA("textarea"),
        RADIO("radio"),
        CHECKBOX("checkbox"),
        SELECT("select");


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

    public LeadFormsQuestionItem(@NotNull String key, @NotNull Type type, @Nullable String str, @Nullable List<LeadFormsQuestionItemOption> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        this.key = key;
        this.type = type;
        this.label = str;
        this.options = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeadFormsQuestionItem copy$default(LeadFormsQuestionItem leadFormsQuestionItem, String str, Type type, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = leadFormsQuestionItem.key;
        }
        if ((i11 & 2) != 0) {
            type = leadFormsQuestionItem.type;
        }
        if ((i11 & 4) != 0) {
            str2 = leadFormsQuestionItem.label;
        }
        if ((i11 & 8) != 0) {
            list = leadFormsQuestionItem.options;
        }
        return leadFormsQuestionItem.copy(str, type, str2, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final List<LeadFormsQuestionItemOption> component4() {
        return this.options;
    }

    @NotNull
    public final LeadFormsQuestionItem copy(@NotNull String key, @NotNull Type type, @Nullable String label, @Nullable List<LeadFormsQuestionItemOption> options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        return new LeadFormsQuestionItem(key, type, label, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeadFormsQuestionItem)) {
            return false;
        }
        LeadFormsQuestionItem leadFormsQuestionItem = (LeadFormsQuestionItem) other;
        return Intrinsics.areEqual(this.key, leadFormsQuestionItem.key) && this.type == leadFormsQuestionItem.type && Intrinsics.areEqual(this.label, leadFormsQuestionItem.label) && Intrinsics.areEqual(this.options, leadFormsQuestionItem.options);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final List<LeadFormsQuestionItemOption> getOptions() {
        return this.options;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.key.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<LeadFormsQuestionItemOption> list = this.options;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LeadFormsQuestionItem(key=" + this.key + ", type=" + this.type + ", label=" + this.label + ", options=" + this.options + ")";
    }

    public /* synthetic */ LeadFormsQuestionItem(String str, Type type, String str2, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, type, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : list);
    }
}
