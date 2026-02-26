package ru.mail.libverify.p575j0;

import ag0.C0231o;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.j0.a */
/* loaded from: classes6.dex */
public final class C21144a implements Gsonable {

    /* renamed from: a */
    public transient C0231o f62842a;
    public int actionTimeout;
    public int attemptCount;
    public final long createdTimestamp;
    public long lastAttemptTimestamp;
    private final String requestJson;

    @Nullable
    public final a type;

    /* renamed from: ru.mail.libverify.j0.a$a */
    public enum a {
        UPDATE_SETTINGS(0),
        PUSH_STATUS(1),
        ATTEMPT(2),
        INSTANCE(3),
        EVENTS(4),
        CONTENT(5),
        CALLBACK(6),
        NOTIFY_PUSH_STATUS(7),
        NOTIFY_INAPP_UPDATE(8);

        private final int value;

        a(int i11) {
            this.value = i11;
        }
    }

    public C21144a(@Nullable a aVar, @NonNull C0231o c0231o, long j11) {
        this.actionTimeout = 0;
        this.lastAttemptTimestamp = 0L;
        this.attemptCount = 0;
        this.type = aVar;
        this.requestJson = c0231o.f583a;
        this.f62842a = c0231o;
        this.createdTimestamp = j11;
    }

    /* renamed from: a */
    public final C0231o m67991a() {
        if (this.f62842a == null) {
            this.f62842a = new C0231o(this.requestJson);
        }
        return this.f62842a;
    }

    private C21144a() {
        this.actionTimeout = 0;
        this.lastAttemptTimestamp = 0L;
        this.attemptCount = 0;
        this.type = null;
        this.requestJson = null;
        this.createdTimestamp = 0L;
    }
}
