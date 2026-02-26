package com.aliexpress.framework.pojo;

import android.graphics.Color;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.framework.pojo.BadgeTag;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0005()*+,B=\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag;", "Ljava/io/Serializable;", "type", "", "viewType", "text", "Lcom/aliexpress/framework/pojo/BadgeTag$TextContainer;", "image", "Lcom/aliexpress/framework/pojo/BadgeTag$ImageContainer;", "style", "Lcom/aliexpress/framework/pojo/BadgeTag$StyleContainer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/framework/pojo/BadgeTag$TextContainer;Lcom/aliexpress/framework/pojo/BadgeTag$ImageContainer;Lcom/aliexpress/framework/pojo/BadgeTag$StyleContainer;)V", "getType", "()Ljava/lang/String;", "getViewType", "getText", "()Lcom/aliexpress/framework/pojo/BadgeTag$TextContainer;", "getImage", "()Lcom/aliexpress/framework/pojo/BadgeTag$ImageContainer;", "getStyle", "()Lcom/aliexpress/framework/pojo/BadgeTag$StyleContainer;", "isValid", "", "()Z", "isImage", "isText", "isImageText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "ViewType", "TextContainer", "ImageContainer", "StyleContainer", "Companion", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BadgeTag implements Serializable {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final ImageContainer image;

    @Nullable
    private final StyleContainer style;

    @Nullable
    private final TextContainer text;

    @NotNull
    private final String type;

    @NotNull
    private final String viewType;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$Companion;", "", "<init>", "()V", "parse", "Lcom/aliexpress/framework/pojo/BadgeTag;", "data", "Lcom/alibaba/fastjson/JSONObject;", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final BadgeTag parse(@Nullable JSONObject data) {
            String string;
            String string2;
            if (data == null || (string = data.getString("type")) == null || (string2 = data.getString("viewType")) == null) {
                return null;
            }
            return new BadgeTag(string, string2, TextContainer.INSTANCE.parse(data.getJSONObject("text")), ImageContainer.INSTANCE.parse(data.getJSONObject("image")), StyleContainer.INSTANCE.parse(data.getJSONObject("style")));
        }

        private Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB!\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$StyleContainer;", "Ljava/io/Serializable;", "backgroundColor", "", "foregroundColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundColor", "()Ljava/lang/String;", "getForegroundColor", "backgroundColorInt", "", "getBackgroundColorInt", "()Ljava/lang/Integer;", "backgroundColorInt$delegate", "Lkotlin/Lazy;", "foregroundColorInt", "getForegroundColorInt", "foregroundColorInt$delegate", "hasColors", "", "getHasColors", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nBadgeTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeTag.kt\ncom/aliexpress/framework/pojo/BadgeTag$StyleContainer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
    public static final /* data */ class StyleContainer implements Serializable {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Nullable
        private final String backgroundColor;

        /* renamed from: backgroundColorInt$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy backgroundColorInt;

        @Nullable
        private final String foregroundColor;

        /* renamed from: foregroundColorInt$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy foregroundColorInt;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$StyleContainer$Companion;", "", "<init>", "()V", "parse", "Lcom/aliexpress/framework/pojo/BadgeTag$StyleContainer;", "data", "Lcom/alibaba/fastjson/JSONObject;", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final StyleContainer parse(@Nullable JSONObject data) {
                if (data != null) {
                    return new StyleContainer(data.getString("backgroundColor"), data.getString("foregroundColor"));
                }
                return null;
            }

            private Companion() {
            }
        }

        @JvmOverloads
        public StyleContainer() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer backgroundColorInt_delegate$lambda$1(StyleContainer styleContainer) {
            Object objM74317constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(Integer.valueOf(Color.parseColor(styleContainer.backgroundColor)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            return (Integer) objM74317constructorimpl;
        }

        public static /* synthetic */ StyleContainer copy$default(StyleContainer styleContainer, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = styleContainer.backgroundColor;
            }
            if ((i11 & 2) != 0) {
                str2 = styleContainer.foregroundColor;
            }
            return styleContainer.copy(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer foregroundColorInt_delegate$lambda$4(StyleContainer styleContainer) {
            Object objM74317constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(Integer.valueOf(Color.parseColor(styleContainer.foregroundColor)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            return (Integer) objM74317constructorimpl;
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getForegroundColor() {
            return this.foregroundColor;
        }

        @NotNull
        public final StyleContainer copy(@Nullable String backgroundColor, @Nullable String foregroundColor) {
            return new StyleContainer(backgroundColor, foregroundColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StyleContainer)) {
                return false;
            }
            StyleContainer styleContainer = (StyleContainer) other;
            return Intrinsics.areEqual(this.backgroundColor, styleContainer.backgroundColor) && Intrinsics.areEqual(this.foregroundColor, styleContainer.foregroundColor);
        }

        @Nullable
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @Nullable
        public final Integer getBackgroundColorInt() {
            return (Integer) this.backgroundColorInt.getValue();
        }

        @Nullable
        public final String getForegroundColor() {
            return this.foregroundColor;
        }

        @Nullable
        public final Integer getForegroundColorInt() {
            return (Integer) this.foregroundColorInt.getValue();
        }

        public final boolean getHasColors() {
            return (getBackgroundColorInt() == null || getForegroundColorInt() == null) ? false : true;
        }

        public int hashCode() {
            String str = this.backgroundColor;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.foregroundColor;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StyleContainer(backgroundColor=" + this.backgroundColor + ", foregroundColor=" + this.foregroundColor + ")";
        }

        @JvmOverloads
        public StyleContainer(@Nullable String str) {
            this(str, null, 2, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public StyleContainer(@Nullable String str, @Nullable String str2) {
            this.backgroundColor = str;
            this.foregroundColor = str2;
            this.backgroundColorInt = LazyKt.lazy(new Function0() { // from class: com.aliexpress.framework.pojo.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BadgeTag.StyleContainer.backgroundColorInt_delegate$lambda$1(this.f24515a);
                }
            });
            this.foregroundColorInt = LazyKt.lazy(new Function0() { // from class: com.aliexpress.framework.pojo.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BadgeTag.StyleContainer.foregroundColorInt_delegate$lambda$4(this.f24516a);
                }
            });
        }

        public /* synthetic */ StyleContainer(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2);
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B!\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\b¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$TextContainer;", "Ljava/io/Serializable;", "textLeft", "", "textRight", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTextLeft", "()Ljava/lang/String;", "getTextRight", "hasText", "", "getHasText", "()Z", "analyticText", "getAnalyticText", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nBadgeTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeTag.kt\ncom/aliexpress/framework/pojo/BadgeTag$TextContainer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
    public static final /* data */ class TextContainer implements Serializable {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Nullable
        private final String analyticText;

        @Nullable
        private final String textLeft;

        @Nullable
        private final String textRight;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$TextContainer$Companion;", "", "<init>", "()V", "parse", "Lcom/aliexpress/framework/pojo/BadgeTag$TextContainer;", "data", "Lcom/alibaba/fastjson/JSONObject;", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final TextContainer parse(@Nullable JSONObject data) {
                if (data != null) {
                    return new TextContainer(data.getString("textLeft"), data.getString("textRight"));
                }
                return null;
            }

            private Companion() {
            }
        }

        @JvmOverloads
        public TextContainer() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ TextContainer copy$default(TextContainer textContainer, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = textContainer.textLeft;
            }
            if ((i11 & 2) != 0) {
                str2 = textContainer.textRight;
            }
            return textContainer.copy(str, str2);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getTextLeft() {
            return this.textLeft;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getTextRight() {
            return this.textRight;
        }

        @NotNull
        public final TextContainer copy(@Nullable String textLeft, @Nullable String textRight) {
            return new TextContainer(textLeft, textRight);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextContainer)) {
                return false;
            }
            TextContainer textContainer = (TextContainer) other;
            return Intrinsics.areEqual(this.textLeft, textContainer.textLeft) && Intrinsics.areEqual(this.textRight, textContainer.textRight);
        }

        @Nullable
        public final String getAnalyticText() {
            return this.analyticText;
        }

        public final boolean getHasText() {
            String str;
            String str2 = this.textLeft;
            return (str2 != null && (StringsKt.isBlank(str2) ^ true)) || ((str = this.textRight) != null && (StringsKt.isBlank(str) ^ true));
        }

        @Nullable
        public final String getTextLeft() {
            return this.textLeft;
        }

        @Nullable
        public final String getTextRight() {
            return this.textRight;
        }

        public int hashCode() {
            String str = this.textLeft;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textRight;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TextContainer(textLeft=" + this.textLeft + ", textRight=" + this.textRight + ")";
        }

        @JvmOverloads
        public TextContainer(@Nullable String str) {
            this(str, null, 2, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public TextContainer(@Nullable String str, @Nullable String str2) {
            this.textLeft = str;
            this.textRight = str2;
            if (str2 != null && (!StringsKt.isBlank(str2)) && str != null && (!StringsKt.isBlank(str))) {
                str = str + " " + str2;
            } else if (str == null || !(!StringsKt.isBlank(str))) {
                str = null;
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    str = str2;
                }
            }
            this.analyticText = str;
        }

        public /* synthetic */ TextContainer(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$ViewType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TEXT", "IMAGE", "IMAGE_TEXT", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ViewType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewType[] $VALUES;

        @NotNull
        private final String value;
        public static final ViewType TEXT = new ViewType("TEXT", 0, "TEXT_ONLY");
        public static final ViewType IMAGE = new ViewType("IMAGE", 1, "IMAGE");
        public static final ViewType IMAGE_TEXT = new ViewType("IMAGE_TEXT", 2, "IMAGE_WITH_TEXT");

        private static final /* synthetic */ ViewType[] $values() {
            return new ViewType[]{TEXT, IMAGE, IMAGE_TEXT};
        }

        static {
            ViewType[] viewTypeArr$values = $values();
            $VALUES = viewTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(viewTypeArr$values);
        }

        private ViewType(String str, int i11, String str2) {
            this.value = str2;
        }

        @NotNull
        public static EnumEntries<ViewType> getEntries() {
            return $ENTRIES;
        }

        public static ViewType valueOf(String str) {
            return (ViewType) Enum.valueOf(ViewType.class, str);
        }

        public static ViewType[] values() {
            return (ViewType[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeTag(@NotNull String type, @NotNull String viewType) {
        this(type, viewType, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
    }

    public static /* synthetic */ BadgeTag copy$default(BadgeTag badgeTag, String str, String str2, TextContainer textContainer, ImageContainer imageContainer, StyleContainer styleContainer, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = badgeTag.type;
        }
        if ((i11 & 2) != 0) {
            str2 = badgeTag.viewType;
        }
        if ((i11 & 4) != 0) {
            textContainer = badgeTag.text;
        }
        if ((i11 & 8) != 0) {
            imageContainer = badgeTag.image;
        }
        if ((i11 & 16) != 0) {
            styleContainer = badgeTag.style;
        }
        StyleContainer styleContainer2 = styleContainer;
        TextContainer textContainer2 = textContainer;
        return badgeTag.copy(str, str2, textContainer2, imageContainer, styleContainer2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final TextContainer getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final ImageContainer getImage() {
        return this.image;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final StyleContainer getStyle() {
        return this.style;
    }

    @NotNull
    public final BadgeTag copy(@NotNull String type, @NotNull String viewType, @Nullable TextContainer text, @Nullable ImageContainer image, @Nullable StyleContainer style) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return new BadgeTag(type, viewType, text, image, style);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeTag)) {
            return false;
        }
        BadgeTag badgeTag = (BadgeTag) other;
        return Intrinsics.areEqual(this.type, badgeTag.type) && Intrinsics.areEqual(this.viewType, badgeTag.viewType) && Intrinsics.areEqual(this.text, badgeTag.text) && Intrinsics.areEqual(this.image, badgeTag.image) && Intrinsics.areEqual(this.style, badgeTag.style);
    }

    @Nullable
    public final ImageContainer getImage() {
        return this.image;
    }

    @Nullable
    public final StyleContainer getStyle() {
        return this.style;
    }

    @Nullable
    public final TextContainer getText() {
        return this.text;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.viewType.hashCode()) * 31;
        TextContainer textContainer = this.text;
        int iHashCode2 = (iHashCode + (textContainer == null ? 0 : textContainer.hashCode())) * 31;
        ImageContainer imageContainer = this.image;
        int iHashCode3 = (iHashCode2 + (imageContainer == null ? 0 : imageContainer.hashCode())) * 31;
        StyleContainer styleContainer = this.style;
        return iHashCode3 + (styleContainer != null ? styleContainer.hashCode() : 0);
    }

    public final boolean isImage() {
        ImageContainer imageContainer;
        return Intrinsics.areEqual(this.viewType, ViewType.IMAGE.getValue()) && (imageContainer = this.image) != null && imageContainer.getHasSize() && this.text == null;
    }

    public final boolean isImageText() {
        TextContainer textContainer;
        ImageContainer imageContainer;
        StyleContainer styleContainer;
        return Intrinsics.areEqual(this.viewType, ViewType.IMAGE_TEXT.getValue()) && (textContainer = this.text) != null && textContainer.getHasText() && (imageContainer = this.image) != null && imageContainer.getHasSize() && (styleContainer = this.style) != null && styleContainer.getHasColors();
    }

    public final boolean isText() {
        TextContainer textContainer;
        StyleContainer styleContainer;
        return Intrinsics.areEqual(this.viewType, ViewType.TEXT.getValue()) && (textContainer = this.text) != null && textContainer.getHasText() && (styleContainer = this.style) != null && styleContainer.getHasColors() && this.image == null;
    }

    public final boolean isValid() {
        return isImage() || isText() || isImageText();
    }

    @NotNull
    public String toString() {
        return "BadgeTag(type=" + this.type + ", viewType=" + this.viewType + ", text=" + this.text + ", image=" + this.image + ", style=" + this.style + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeTag(@NotNull String type, @NotNull String viewType, @Nullable TextContainer textContainer) {
        this(type, viewType, textContainer, null, null, 24, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeTag(@NotNull String type, @NotNull String viewType, @Nullable TextContainer textContainer, @Nullable ImageContainer imageContainer) {
        this(type, viewType, textContainer, imageContainer, null, 16, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
    }

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$ImageContainer;", "Ljava/io/Serializable;", "url", "", "width", "", "height", "<init>", "(Ljava/lang/String;FF)V", "getUrl", "()Ljava/lang/String;", "getWidth", "()F", "getHeight", "hasSize", "", "getHasSize", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ImageContainer implements Serializable {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final float height;

        @NotNull
        private final String url;
        private final float width;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/framework/pojo/BadgeTag$ImageContainer$Companion;", "", "<init>", "()V", "parse", "Lcom/aliexpress/framework/pojo/BadgeTag$ImageContainer;", "data", "Lcom/alibaba/fastjson/JSONObject;", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        @SourceDebugExtension({"SMAP\nBadgeTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeTag.kt\ncom/aliexpress/framework/pojo/BadgeTag$ImageContainer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final ImageContainer parse(@Nullable JSONObject data) {
                String string;
                Object objM74317constructorimpl;
                Object objM74317constructorimpl2;
                if (data == null || (string = data.getString("url")) == null) {
                    return null;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(data.getFloat("width"));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                    objM74317constructorimpl = null;
                }
                Float f11 = (Float) objM74317constructorimpl;
                if (f11 == null) {
                    return null;
                }
                float fFloatValue = f11.floatValue();
                try {
                    objM74317constructorimpl2 = Result.m74317constructorimpl(data.getFloat("height"));
                } catch (Throwable th3) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM74317constructorimpl2 = Result.m74317constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m74323isFailureimpl(objM74317constructorimpl2)) {
                    objM74317constructorimpl2 = null;
                }
                Float f12 = (Float) objM74317constructorimpl2;
                if (f12 != null) {
                    return new ImageContainer(string, fFloatValue, f12.floatValue());
                }
                return null;
            }

            private Companion() {
            }
        }

        public ImageContainer(@NotNull String url, float f11, float f12) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.width = f11;
            this.height = f12;
        }

        public static /* synthetic */ ImageContainer copy$default(ImageContainer imageContainer, String str, float f11, float f12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = imageContainer.url;
            }
            if ((i11 & 2) != 0) {
                f11 = imageContainer.width;
            }
            if ((i11 & 4) != 0) {
                f12 = imageContainer.height;
            }
            return imageContainer.copy(str, f11, f12);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final float getWidth() {
            return this.width;
        }

        /* renamed from: component3, reason: from getter */
        public final float getHeight() {
            return this.height;
        }

        @NotNull
        public final ImageContainer copy(@NotNull String url, float width, float height) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new ImageContainer(url, width, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageContainer)) {
                return false;
            }
            ImageContainer imageContainer = (ImageContainer) other;
            return Intrinsics.areEqual(this.url, imageContainer.url) && Float.compare(this.width, imageContainer.width) == 0 && Float.compare(this.height, imageContainer.height) == 0;
        }

        public final boolean getHasSize() {
            return this.width > 0.0f && this.height > 0.0f;
        }

        public final float getHeight() {
            return this.height;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final float getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.height);
        }

        @NotNull
        public String toString() {
            return "ImageContainer(url=" + this.url + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public /* synthetic */ ImageContainer(String str, float f11, float f12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? 0.0f : f11, (i11 & 4) != 0 ? 0.0f : f12);
        }
    }

    @JvmOverloads
    public BadgeTag(@NotNull String type, @NotNull String viewType, @Nullable TextContainer textContainer, @Nullable ImageContainer imageContainer, @Nullable StyleContainer styleContainer) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.type = type;
        this.viewType = viewType;
        this.text = textContainer;
        this.image = imageContainer;
        this.style = styleContainer;
    }

    public /* synthetic */ BadgeTag(String str, String str2, TextContainer textContainer, ImageContainer imageContainer, StyleContainer styleContainer, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : textContainer, (i11 & 8) != 0 ? null : imageContainer, (i11 & 16) != 0 ? null : styleContainer);
    }
}
