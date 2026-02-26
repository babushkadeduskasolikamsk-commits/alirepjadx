package ru.aliexpress.aer.performance.network;

import id0.AbstractC15378d;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import ld0.AbstractC18915a;
import org.jetbrains.annotations.NotNull;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.C21009q;
import ru.aliexpress.mobile.performance.InterfaceC20987c0;

/* loaded from: classes6.dex */
public final class PerformanceMetricsRequestError {

    /* renamed from: a */
    public static final PerformanceMetricsRequestError f61858a = new PerformanceMetricsRequestError();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/aer/performance/network/PerformanceMetricsRequestError$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "HTTP", "DESERIALIZATION", "MIXER", "UNEXPECTED", "module-aer-performance_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ErrorType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ErrorType[] $VALUES;
        public static final ErrorType HTTP = new ErrorType("HTTP", 0);
        public static final ErrorType DESERIALIZATION = new ErrorType("DESERIALIZATION", 1);
        public static final ErrorType MIXER = new ErrorType("MIXER", 2);
        public static final ErrorType UNEXPECTED = new ErrorType("UNEXPECTED", 3);

        private static final /* synthetic */ ErrorType[] $values() {
            return new ErrorType[]{HTTP, DESERIALIZATION, MIXER, UNEXPECTED};
        }

        static {
            ErrorType[] errorTypeArr$values = $values();
            $VALUES = errorTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr$values);
        }

        private ErrorType(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }

        public static ErrorType valueOf(String str) {
            return (ErrorType) Enum.valueOf(ErrorType.class, str);
        }

        public static ErrorType[] values() {
            return (ErrorType[]) $VALUES.clone();
        }
    }

    /* renamed from: a */
    public final void m66818a(String url, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        String strM60816b = AbstractC18915a.m60816b(AbstractC15378d.m53419b(url), 0, 1, null);
        InterfaceC20987c0 interfaceC20987c0M67327a = AbstractC21011s.m67327a();
        C21009q c21009q = new C21009q("url", strM60816b);
        String lowerCase = errorType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        InterfaceC20987c0.a.m67295a(interfaceC20987c0M67327a, "request_error", "network_service", CollectionsKt.listOf((Object[]) new C21009q[]{c21009q, new C21009q("error_type", lowerCase)}), 0, 8, null);
    }
}
