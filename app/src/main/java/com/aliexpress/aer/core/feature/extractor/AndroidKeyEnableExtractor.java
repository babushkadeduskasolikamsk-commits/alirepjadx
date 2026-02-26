package com.aliexpress.aer.core.feature.extractor;

import android.util.Log;
import com.aliexpress.aer.core.feature.extractor.AndroidEnableExtractor;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AndroidKeyEnableExtractor implements InterfaceC4873c {

    /* renamed from: b */
    public static final C4869a f17373b = new C4869a(null);

    /* renamed from: c */
    public static final Lazy f17374c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.feature.extractor.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AndroidKeyEnableExtractor.m20294d();
        }
    });

    /* renamed from: d */
    public static final Type f17375d = new TypeToken<Map<String, ? extends AndroidEnableExtractor.Value>>() { // from class: com.aliexpress.aer.core.feature.extractor.AndroidKeyEnableExtractor$Companion$type$1
    }.m44864e();

    /* renamed from: a */
    public final String f17376a;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/feature/extractor/AndroidKeyEnableExtractor$AndroidSubKeyEnableExtractorException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "feature-toggle_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class AndroidSubKeyEnableExtractorException extends IllegalArgumentException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AndroidSubKeyEnableExtractorException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* renamed from: com.aliexpress.aer.core.feature.extractor.AndroidKeyEnableExtractor$a */
    public static final class C4869a {
        public /* synthetic */ C4869a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final Gson m20296b() {
            return (Gson) AndroidKeyEnableExtractor.f17374c.getValue();
        }

        public C4869a() {
        }
    }

    public AndroidKeyEnableExtractor(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f17376a = key;
    }

    /* renamed from: c */
    private final Boolean m20293c(String str) {
        String androidEnable;
        Object objM44586o = f17373b.m20296b().m44586o(str, f17375d);
        Intrinsics.checkNotNullExpressionValue(objM44586o, "fromJson(...)");
        AndroidEnableExtractor.Value value = (AndroidEnableExtractor.Value) ((Map) objM44586o).get(this.f17376a);
        if (value == null || (androidEnable = value.getAndroidEnable()) == null) {
            return null;
        }
        return StringsKt.toBooleanStrictOrNull(androidEnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final Gson m20294d() {
        return new Gson();
    }

    @Override // com.aliexpress.aer.core.feature.extractor.InterfaceC4874d
    public Boolean get(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return m20293c(value);
        } catch (Throwable th2) {
            String str = "JSON parse failed, value: " + value;
            AndroidSubKeyEnableExtractorException androidSubKeyEnableExtractorException = new AndroidSubKeyEnableExtractorException(str, th2);
            Log.e("AndroidSubKeyEnable", str, androidSubKeyEnableExtractorException);
            C21415i.m68740b().m68743e(androidSubKeyEnableExtractorException);
            return null;
        }
    }
}
