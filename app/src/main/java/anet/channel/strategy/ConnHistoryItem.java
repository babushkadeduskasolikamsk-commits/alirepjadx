package anet.channel.strategy;

import java.io.Serializable;
import kotlin.UByte;
import p764y.C23082f;

/* loaded from: classes3.dex */
class ConnHistoryItem implements Serializable {
    private static final int BAN_THRESHOLD = 3;
    private static final int BAN_TIME = 300000;
    private static final long UPDATE_INTERVAL = 10000;
    private static final long VALID_PERIOD = 86400000;
    private static final long serialVersionUID = 5245740801355223771L;
    byte history = 0;
    long lastSuccess = 0;
    long lastFail = 0;

    public int countFail() {
        int i11 = 0;
        for (int i12 = this.history & UByte.MAX_VALUE; i12 > 0; i12 >>= 1) {
            i11 += i12 & 1;
        }
        return i11;
    }

    public boolean isExpire() {
        long j11 = this.lastSuccess;
        long j12 = this.lastFail;
        if (j11 <= j12) {
            j11 = j12;
        }
        return j11 != 0 && System.currentTimeMillis() - j11 > 86400000;
    }

    public boolean latestFail() {
        return (this.history & 1) == 1;
    }

    public boolean shouldBan() {
        return countFail() >= 3 && System.currentTimeMillis() - this.lastFail <= C23082f.UPDATE_MAX_AGE;
    }

    public void update(boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - (z11 ? this.lastSuccess : this.lastFail) > UPDATE_INTERVAL) {
            this.history = (byte) ((this.history << 1) | (!z11 ? 1 : 0));
            if (z11) {
                this.lastSuccess = jCurrentTimeMillis;
            } else {
                this.lastFail = jCurrentTimeMillis;
            }
        }
    }
}
