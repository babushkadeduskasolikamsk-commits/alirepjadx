package org.android.netutil;

import androidx.annotation.Keep;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Keep
/* loaded from: classes6.dex */
public class PingTask {
    private static int PING_DEFAULT_TIME = 5;
    private int interval;
    private int maxtime;
    private int payload;
    private String pingIPStr;
    private int ttl;

    @Keep
    public class PingFuture extends AsyncTask implements Future<PingResponse> {
        private PingResponse _inner_response;
        private long native_ptr;

        /* JADX INFO: Access modifiers changed from: private */
        public PingFuture start(String str, int i11, int i12, int i13, int i14, PingTaskWatcher pingTaskWatcher) {
            PingResponse pingResponse = new PingResponse(i12);
            this._inner_response = pingResponse;
            pingResponse.registerWatcher(pingTaskWatcher);
            this.native_ptr = PingTask.createPingTask(this, str, i11, i12, i13, i14);
            return this;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            return false;
        }

        public void finalize() throws Throwable {
            super.finalize();
            long j11 = this.native_ptr;
            if (j11 != 0) {
                PingTask.releasePingTask(j11);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.done;
        }

        public void onPingEntry(int i11, int i12, double d11) {
            this._inner_response.appendEntry(i11, i12, d11);
        }

        public void onTaskFinish(String str, int i11) {
            this._inner_response.setLocalIPStr(str);
            this._inner_response.setEndWithErrcode(i11);
        }

        public void onTimxceed(String str) {
            this._inner_response.setLastHopIPStr(str);
        }

        private PingFuture() {
            this.native_ptr = 0L;
            this._inner_response = null;
        }

        @Override // java.util.concurrent.Future
        public PingResponse get() throws ExecutionException, InterruptedException {
            try {
                return get(0L, TimeUnit.SECONDS);
            } catch (TimeoutException e11) {
                e11.printStackTrace();
                return null;
            }
        }

        @Override // java.util.concurrent.Future
        public PingResponse get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            synchronized (this) {
                try {
                    if (!this.done) {
                        long j12 = this.native_ptr;
                        if (j12 == 0) {
                            return null;
                        }
                        if (PingTask.waitPingTask(j12, timeUnit.toSeconds(j11))) {
                            PingTask.releasePingTask(this.native_ptr);
                            this.native_ptr = 0L;
                        } else {
                            throw new TimeoutException();
                        }
                    }
                    return this._inner_response;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public PingTask(String str, int i11, int i12, int i13, int i14) {
        this.pingIPStr = str;
        this.interval = i11;
        this.maxtime = i12 == 0 ? PING_DEFAULT_TIME : i12;
        this.payload = i13;
        this.ttl = i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long createPingTask(PingFuture pingFuture, String str, int i11, int i12, int i13, int i14);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void releasePingTask(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean waitPingTask(long j11, long j12);

    public Future<PingResponse> launch() {
        return launchWith(null);
    }

    public Future<PingResponse> launchWith(PingTaskWatcher pingTaskWatcher) {
        return new PingFuture().start(this.pingIPStr, this.interval, this.maxtime, this.payload, this.ttl, pingTaskWatcher);
    }

    public PingTask(String str) {
        this(str, 0, 0, 0, 0);
    }
}
