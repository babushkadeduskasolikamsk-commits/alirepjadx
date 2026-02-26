package ru.aliexpress.aer.performance.webview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public interface PerformanceAnalyticsWebPage {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lru/aliexpress/aer/performance/webview/PerformanceAnalyticsWebPage$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "CRASH", "HTTP", "CONNECTION", "JS", "SSL", "CONSOLE", "module-aer-performance_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ErrorType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ErrorType[] $VALUES;
        public static final ErrorType CRASH = new ErrorType("CRASH", 0);
        public static final ErrorType HTTP = new ErrorType("HTTP", 1);
        public static final ErrorType CONNECTION = new ErrorType("CONNECTION", 2);

        /* renamed from: JS */
        public static final ErrorType f61859JS = new ErrorType("JS", 3);
        public static final ErrorType SSL = new ErrorType("SSL", 4);
        public static final ErrorType CONSOLE = new ErrorType("CONSOLE", 5);

        private static final /* synthetic */ ErrorType[] $values() {
            return new ErrorType[]{CRASH, HTTP, CONNECTION, f61859JS, SSL, CONSOLE};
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
    void mo66819a(String str, boolean z11);

    /* renamed from: b */
    void mo66820b(String str, ErrorType errorType);

    /* renamed from: c */
    void mo66821c(String str, boolean z11);
}
