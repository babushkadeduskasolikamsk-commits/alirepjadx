package com.aliexpress.aer.core.feature.extractor;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AndroidEnableExtractor implements InterfaceC4873c {

    /* renamed from: a */
    public static final AndroidEnableExtractor f17371a = new AndroidEnableExtractor();

    /* renamed from: b */
    public static final Lazy f17372b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.feature.extractor.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AndroidEnableExtractor.m20287d();
        }
    });

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/feature/extractor/AndroidEnableExtractor$AndroidEnableExtractorException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "feature-toggle_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class AndroidEnableExtractorException extends IllegalArgumentException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AndroidEnableExtractorException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/feature/extractor/AndroidEnableExtractor$Value;", "", "", "androidEnable", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "feature-toggle_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Value {

        @SerializedName("android_enabled")
        @NotNull
        private final String androidEnable;

        public Value(@NotNull String androidEnable) {
            Intrinsics.checkNotNullParameter(androidEnable, "androidEnable");
            this.androidEnable = androidEnable;
        }

        /* renamed from: a, reason: from getter */
        public final String getAndroidEnable() {
            return this.androidEnable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Value) && Intrinsics.areEqual(this.androidEnable, ((Value) other).androidEnable);
        }

        public int hashCode() {
            return this.androidEnable.hashCode();
        }

        public String toString() {
            return "Value(androidEnable=" + this.androidEnable + ")";
        }
    }

    /* renamed from: d */
    public static final Gson m20287d() {
        return new Gson();
    }

    /* renamed from: b */
    public final Gson m20288b() {
        return (Gson) f17372b.getValue();
    }

    /* renamed from: c */
    public final Boolean m20289c(String str) {
        return StringsKt.toBooleanStrictOrNull(((Value) m20288b().m44585n(str, Value.class)).getAndroidEnable());
    }

    @Override // com.aliexpress.aer.core.feature.extractor.InterfaceC4874d
    public Boolean get(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return m20289c(value);
        } catch (Throwable th2) {
            String str = "JSON parse failed, value: " + value;
            AndroidEnableExtractorException androidEnableExtractorException = new AndroidEnableExtractorException(str, th2);
            Log.e("AndroidEnable", str, androidEnableExtractorException);
            C21415i.m68740b().m68743e(androidEnableExtractorException);
            return null;
        }
    }
}
