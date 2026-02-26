package com.taobao.accs.data;

import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p119ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p009a5.AbstractC0115a;

/* loaded from: classes5.dex */
public class AssembleMessage {
    private static final int DEFAULT_ASSEMBLE_TIMEOUT = 30000;
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int SPLITTED_DATA_INDEX = 17;
    public static final int SPLITTED_DATA_MD5 = 18;
    public static final int SPLITTED_DATA_NUMS = 16;
    public static final int SPLITTED_TIME_OUT = 15;
    private static final int STATUS_COMPLETE = 2;
    private static final int STATUS_FAIL = 3;
    private static final int STATUS_TIMEOUT = 1;
    private static final int STATUS_VALID = 0;
    private static final String TAG = "AssembleMessage";
    private String dataId;
    private String dataMd5;
    private int dataNums;
    private long firstDataBurstTime;
    private ScheduledFuture<?> timeoutFuture;
    private volatile int status = 0;
    private Map<Integer, byte[]> burstMessages = new TreeMap(new Comparator<Integer>() { // from class: com.taobao.accs.data.AssembleMessage.1
        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return num.intValue() - num2.intValue();
        }
    });

    public AssembleMessage(String str, int i11, String str2) {
        this.dataId = str;
        this.dataNums = i11;
        this.dataMd5 = str2;
    }

    private static char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = DIGITS_LOWER;
            cArr[i11] = cArr2[(b11 & 240) >>> 4];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return cArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] putBurst(int r19, int r20, byte[] r21) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.data.AssembleMessage.putBurst(int, int, byte[]):byte[]");
    }

    public void setTimeOut(long j11) {
        if (j11 <= 0) {
            j11 = 30000;
        }
        this.timeoutFuture = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.data.AssembleMessage.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AssembleMessage.this) {
                    try {
                        if (AssembleMessage.this.status == 0) {
                            ALog.m46595e(AssembleMessage.TAG, MtopJSBridge.MtopJSParam.TIMEOUT, Constants.KEY_DATA_ID, AssembleMessage.this.dataId);
                            AssembleMessage.this.status = 1;
                            AssembleMessage.this.burstMessages.clear();
                            AbstractC0115a.m388b().mo392c(new AssembleMonitor(AssembleMessage.this.dataId, String.valueOf(AssembleMessage.this.status)));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }, j11, TimeUnit.MILLISECONDS);
    }
}
