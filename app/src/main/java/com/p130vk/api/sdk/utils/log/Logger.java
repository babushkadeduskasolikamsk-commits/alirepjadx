package com.p130vk.api.sdk.utils.log;

import kotlin.Lazy;
import kotlin.Metadata;

/* loaded from: classes3.dex */
public interface Logger {

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/vk/api/sdk/utils/log/Logger$LogLevel;", "", "level", "", "(Ljava/lang/String;II)V", "getLevel", "()I", "VERBOSE", "DEBUG", "WARNING", "ERROR", "NONE", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    /* loaded from: classes5.dex */
    public enum LogLevel {
        VERBOSE(4),
        DEBUG(3),
        WARNING(2),
        ERROR(1),
        NONE(0);

        private final int level;

        LogLevel(int i11) {
            this.level = i11;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    /* renamed from: com.vk.api.sdk.utils.log.Logger$a */
    /* loaded from: classes5.dex */
    public static final class C13374a {
        /* renamed from: a */
        public static /* synthetic */ void m47796a(Logger logger, LogLevel logLevel, String str, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i11 & 2) != 0) {
                str = null;
            }
            if ((i11 & 4) != 0) {
                th2 = null;
            }
            logger.mo47795a(logLevel, str, th2);
        }
    }

    /* renamed from: a */
    void mo47795a(LogLevel logLevel, String str, Throwable th2);

    Lazy getLogLevel();
}
