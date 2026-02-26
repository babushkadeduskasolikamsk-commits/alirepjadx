package org.android.spdy;

/* loaded from: classes6.dex */
public class NetTimeGaurd {
    static final int CREATE = 0;
    static final int ERROR = 2;
    static final int PING = 1;
    static final int STREAM = 3;
    private static final long calltime = 10;
    private static final long total = 50;
    private static long[] totaltime = new long[4];

    public static long begin() {
        if (SpdyAgent.enableTimeGaurd) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static void end(String str, int i11, long j11) {
        if (SpdyAgent.enableTimeGaurd) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j11;
            long[] jArr = totaltime;
            jArr[i11] = jArr[i11] + jCurrentTimeMillis;
            long j12 = totaltime[i11];
            if (jCurrentTimeMillis <= calltime) {
                return;
            }
            throw new SpdyErrorException("CallBack:" + str + " timeconsuming:" + jCurrentTimeMillis + "  mustlessthan:" + calltime, -1);
        }
    }

    public static void finish(int i11) {
        if (SpdyAgent.enableTimeGaurd) {
            long j11 = totaltime[i11];
            if (totaltime[i11] <= 50) {
                return;
            }
            throw new SpdyErrorException("CallBack totaltimeconsuming:" + totaltime[i11] + "  mustlessthan:50", -1);
        }
    }

    public static void start(int i11) {
        if (SpdyAgent.enableTimeGaurd) {
            totaltime[i11] = 0;
        }
    }
}
