package com.p130vk.sdk.api.newsfeed.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollQuestion;", "", "text", "", "nextButtonText", "answers", "", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollQuestionAnswer;", "entries", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedItemFeedbackPollQuestionEntry;", "buttonText", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getAnswers", "()Ljava/util/List;", "getButtonText", "()Ljava/lang/String;", "getEntries", "getNextButtonText", "getText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NewsfeedItemFeedbackPollQuestion {

    @SerializedName("answers")
    @NotNull
    private final List<NewsfeedItemFeedbackPollQuestionAnswer> answers;

    @SerializedName("button_text")
    @Nullable
    private final String buttonText;

    @SerializedName("entries")
    @NotNull
    private final List<NewsfeedItemFeedbackPollQuestionEntry> entries;

    @SerializedName("next_button_text")
    @NotNull
    private final String nextButtonText;

    @SerializedName("text")
    @NotNull
    private final String text;

    public NewsfeedItemFeedbackPollQuestion(@NotNull String text, @NotNull String nextButtonText, @NotNull List<NewsfeedItemFeedbackPollQuestionAnswer> answers, @NotNull List<NewsfeedItemFeedbackPollQuestionEntry> entries, @Nullable String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nextButtonText, "nextButtonText");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.text = text;
        this.nextButtonText = nextButtonText;
        this.answers = answers;
        this.entries = entries;
        this.buttonText = str;
    }

    public static /* synthetic */ NewsfeedItemFeedbackPollQuestion copy$default(NewsfeedItemFeedbackPollQuestion newsfeedItemFeedbackPollQuestion, String str, String str2, List list, List list2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = newsfeedItemFeedbackPollQuestion.text;
        }
        if ((i11 & 2) != 0) {
            str2 = newsfeedItemFeedbackPollQuestion.nextButtonText;
        }
        if ((i11 & 4) != 0) {
            list = newsfeedItemFeedbackPollQuestion.answers;
        }
        if ((i11 & 8) != 0) {
            list2 = newsfeedItemFeedbackPollQuestion.entries;
        }
        if ((i11 & 16) != 0) {
            str3 = newsfeedItemFeedbackPollQuestion.buttonText;
        }
        String str4 = str3;
        List list3 = list;
        return newsfeedItemFeedbackPollQuestion.copy(str, str2, list3, list2, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    @NotNull
    public final List<NewsfeedItemFeedbackPollQuestionAnswer> component3() {
        return this.answers;
    }

    @NotNull
    public final List<NewsfeedItemFeedbackPollQuestionEntry> component4() {
        return this.entries;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final NewsfeedItemFeedbackPollQuestion copy(@NotNull String text, @NotNull String nextButtonText, @NotNull List<NewsfeedItemFeedbackPollQuestionAnswer> answers, @NotNull List<NewsfeedItemFeedbackPollQuestionEntry> entries, @Nullable String buttonText) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nextButtonText, "nextButtonText");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new NewsfeedItemFeedbackPollQuestion(text, nextButtonText, answers, entries, buttonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedItemFeedbackPollQuestion)) {
            return false;
        }
        NewsfeedItemFeedbackPollQuestion newsfeedItemFeedbackPollQuestion = (NewsfeedItemFeedbackPollQuestion) other;
        return Intrinsics.areEqual(this.text, newsfeedItemFeedbackPollQuestion.text) && Intrinsics.areEqual(this.nextButtonText, newsfeedItemFeedbackPollQuestion.nextButtonText) && Intrinsics.areEqual(this.answers, newsfeedItemFeedbackPollQuestion.answers) && Intrinsics.areEqual(this.entries, newsfeedItemFeedbackPollQuestion.entries) && Intrinsics.areEqual(this.buttonText, newsfeedItemFeedbackPollQuestion.buttonText);
    }

    @NotNull
    public final List<NewsfeedItemFeedbackPollQuestionAnswer> getAnswers() {
        return this.answers;
    }

    @Nullable
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final List<NewsfeedItemFeedbackPollQuestionEntry> getEntries() {
        return this.entries;
    }

    @NotNull
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((((((this.text.hashCode() * 31) + this.nextButtonText.hashCode()) * 31) + this.answers.hashCode()) * 31) + this.entries.hashCode()) * 31;
        String str = this.buttonText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "NewsfeedItemFeedbackPollQuestion(text=" + this.text + ", nextButtonText=" + this.nextButtonText + ", answers=" + this.answers + ", entries=" + this.entries + ", buttonText=" + this.buttonText + ")";
    }

    public /* synthetic */ NewsfeedItemFeedbackPollQuestion(String str, String str2, List list, List list2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, list2, (i11 & 16) != 0 ? null : str3);
    }
}
