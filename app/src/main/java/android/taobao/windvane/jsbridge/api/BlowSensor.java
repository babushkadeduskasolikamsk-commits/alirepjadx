package android.taobao.windvane.jsbridge.api;

import android.media.AudioRecord;
import android.os.Handler;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class BlowSensor {
    public static final int BLOW_HANDLER_BLOWING = 4101;
    public static final int BLOW_HANDLER_FAIL = 4102;

    /* renamed from: ar */
    private AudioRecord f975ar;

    /* renamed from: bs */
    private int f976bs;
    private byte[] buffer;
    private Handler mHandler;
    private Timer mTimer;
    private int SAMPLE_RATE_IN_HZ = 8000;
    private int number = 1;
    private long time = 1;
    private int BLOW_ACTIVI = SecExceptionCode.SEC_ERROR_ORANGE;

    /* renamed from: android.taobao.windvane.jsbridge.api.BlowSensor$a */
    public class C0360a extends TimerTask {
        public C0360a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws IllegalStateException, InterruptedException {
            BlowSensor.this.recordBlow();
        }
    }

    public BlowSensor(Handler handler) {
        this.f976bs = 100;
        this.mHandler = handler;
        this.f976bs = AudioRecord.getMinBufferSize(8000, 16, 2);
        this.f975ar = new AudioRecord(1, this.SAMPLE_RATE_IN_HZ, 16, 2, this.f976bs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordBlow() throws IllegalStateException, InterruptedException {
        try {
            this.number++;
            Thread.sleep(8L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i11 = 0;
            int i12 = this.f975ar.read(this.buffer, 0, this.f976bs) + 1;
            int i13 = 0;
            while (true) {
                byte[] bArr = this.buffer;
                if (i11 >= bArr.length) {
                    break;
                }
                byte b11 = bArr[i11];
                i13 += b11 * b11;
                i11++;
            }
            int i14 = i13 / i12;
            long jCurrentTimeMillis2 = this.time + (System.currentTimeMillis() - jCurrentTimeMillis);
            this.time = jCurrentTimeMillis2;
            if ((jCurrentTimeMillis2 >= 500 || this.number > 5) && i14 > this.BLOW_ACTIVI) {
                this.mHandler.sendEmptyMessage(BLOW_HANDLER_BLOWING);
                this.number = 1;
                this.time = 1L;
            }
        } catch (Exception unused) {
            this.mHandler.sendEmptyMessage(BLOW_HANDLER_FAIL);
            stop();
        }
    }

    public void start() throws IllegalStateException {
        try {
            this.f975ar.startRecording();
            this.buffer = new byte[this.f976bs];
            Timer timer = new Timer("WVBlowTimer");
            this.mTimer = timer;
            timer.scheduleAtFixedRate(new C0360a(), 0L, 100L);
        } catch (Exception unused) {
            stop();
        }
    }

    public void stop() throws IllegalStateException {
        try {
            AudioRecord audioRecord = this.f975ar;
            if (audioRecord != null) {
                audioRecord.stop();
                this.f975ar.release();
                this.f976bs = 100;
            }
        } catch (Exception unused) {
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
    }
}
