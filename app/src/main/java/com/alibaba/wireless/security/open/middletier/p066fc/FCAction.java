package com.alibaba.wireless.security.open.middletier.p066fc;

/* loaded from: classes4.dex */
public class FCAction {

    /* loaded from: classes.dex */
    public enum FCMainAction {
        SUCCESS,
        FAIL,
        CANCEL,
        RETRY,
        TIMEOUT
    }

    public enum FCSubAction {
        WUA(1),
        NC(2),
        FL(4),
        LOGIN(8),
        DENY(16);


        /* renamed from: a */
        private long f16530a;

        FCSubAction(long j11) {
            this.f16530a = j11;
        }

        public long getValue() {
            return this.f16530a;
        }
    }
}
