package com.google.firebase.logger;

import com.alibaba.analytics.core.model.Log;
import kotlin.Metadata;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m57991d2 = {"com/google/firebase/logger/Logger$Level", "", "Lcom/google/firebase/logger/Logger$Level;", "", Log.FIELD_NAME_PRIORITY, "<init>", "(Ljava/lang/String;II)V", "I", "getPriority$com_google_firebase_firebase_common", "()I", "VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "com.google.firebase-firebase-common"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public enum Logger$Level {
    VERBOSE(2),
    DEBUG(3),
    INFO(4),
    WARN(5),
    ERROR(6);

    private final int priority;

    Logger$Level(int i11) {
        this.priority = i11;
    }

    /* renamed from: getPriority$com_google_firebase_firebase_common, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }
}
