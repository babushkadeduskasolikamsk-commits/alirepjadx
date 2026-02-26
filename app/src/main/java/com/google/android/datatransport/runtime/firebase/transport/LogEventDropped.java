package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.InterfaceC12090b;

/* loaded from: classes.dex */
public final class LogEventDropped {

    /* renamed from: c */
    public static final LogEventDropped f27717c = new C8880a().m33601a();

    /* renamed from: a */
    public final long f27718a;

    /* renamed from: b */
    public final Reason f27719b;

    /* loaded from: classes3.dex */
    public enum Reason implements InterfaceC12090b {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i11) {
            this.number_ = i11;
        }

        @Override // com.google.firebase.encoders.proto.InterfaceC12090b
        public int getNumber() {
            return this.number_;
        }
    }

    /* renamed from: com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$a */
    /* loaded from: classes3.dex */
    public static final class C8880a {

        /* renamed from: a */
        public long f27720a = 0;

        /* renamed from: b */
        public Reason f27721b = Reason.REASON_UNKNOWN;

        /* renamed from: a */
        public LogEventDropped m33601a() {
            return new LogEventDropped(this.f27720a, this.f27721b);
        }

        /* renamed from: b */
        public C8880a m33602b(long j11) {
            this.f27720a = j11;
            return this;
        }

        /* renamed from: c */
        public C8880a m33603c(Reason reason) {
            this.f27721b = reason;
            return this;
        }
    }

    public LogEventDropped(long j11, Reason reason) {
        this.f27718a = j11;
        this.f27719b = reason;
    }

    /* renamed from: c */
    public static C8880a m33598c() {
        return new C8880a();
    }

    /* renamed from: a */
    public long m33599a() {
        return this.f27718a;
    }

    /* renamed from: b */
    public Reason m33600b() {
        return this.f27719b;
    }
}
