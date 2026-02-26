package com.aliexpress.aer.core.feature.extractor;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes.dex */
public final class StringKeyExtractor implements InterfaceC4874d {

    /* renamed from: b */
    public static final C4870a f17377b = new C4870a(null);

    /* renamed from: c */
    public static final String f17378c = StringKeyExtractor.class.getSimpleName();

    /* renamed from: d */
    public static final Lazy f17379d = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.feature.extractor.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StringKeyExtractor.m20299e();
        }
    });

    /* renamed from: e */
    public static final Type f17380e = new TypeToken<Map<String, ? extends Object>>() { // from class: com.aliexpress.aer.core.feature.extractor.StringKeyExtractor$Companion$type$1
    }.m44864e();

    /* renamed from: a */
    public final String f17381a;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/feature/extractor/StringKeyExtractor$StringKeyExtractorException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "feature-toggle_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class StringKeyExtractorException extends IllegalArgumentException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringKeyExtractorException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* renamed from: com.aliexpress.aer.core.feature.extractor.StringKeyExtractor$a */
    public static final class C4870a {
        public /* synthetic */ C4870a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final Gson m20303b() {
            return (Gson) StringKeyExtractor.f17379d.getValue();
        }

        public C4870a() {
        }
    }

    public StringKeyExtractor(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f17381a = key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final Gson m20299e() {
        return new Gson();
    }

    @Override // com.aliexpress.aer.core.feature.extractor.InterfaceC4874d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return m20301d(value);
        } catch (Throwable th2) {
            String str = "JSON parse failed, value: " + value;
            StringKeyExtractorException stringKeyExtractorException = new StringKeyExtractorException(str, th2);
            Log.e(f17378c, str, stringKeyExtractorException);
            C21415i.m68740b().m68743e(stringKeyExtractorException);
            return null;
        }
    }

    /* renamed from: d */
    public final String m20301d(String str) {
        Object objM44586o = f17377b.m20303b().m44586o(str, f17380e);
        Intrinsics.checkNotNullExpressionValue(objM44586o, "fromJson(...)");
        Object obj = ((Map) objM44586o).get(this.f17381a);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
