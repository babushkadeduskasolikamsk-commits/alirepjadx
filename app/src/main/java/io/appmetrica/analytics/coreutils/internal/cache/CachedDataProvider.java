package io.appmetrica.analytics.coreutils.internal.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes5.dex */
public interface CachedDataProvider {

    public static class CachedData<T> {

        /* renamed from: a */
        private final String f45721a;

        /* renamed from: b */
        private volatile long f45722b;

        /* renamed from: c */
        private volatile long f45723c;

        /* renamed from: d */
        private long f45724d = 0;

        /* renamed from: e */
        private Object f45725e = null;

        public CachedData(long j11, long j12, @NonNull String str) {
            this.f45721a = String.format("[CachedData-%s]", str);
            this.f45722b = j11;
            this.f45723c = j12;
        }

        @Nullable
        public T getData() {
            return (T) this.f45725e;
        }

        @VisibleForTesting
        public long getExpiryTime() {
            return this.f45723c;
        }

        @VisibleForTesting
        public long getRefreshTime() {
            return this.f45722b;
        }

        public final boolean isEmpty() {
            return this.f45725e == null;
        }

        public void setData(@Nullable T t11) {
            this.f45725e = t11;
            this.f45724d = System.currentTimeMillis();
        }

        public void setExpirationPolicy(long j11, long j12) {
            this.f45722b = j11;
            this.f45723c = j12;
        }

        public final boolean shouldClearData() {
            if (this.f45724d == 0) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f45724d;
            return jCurrentTimeMillis > this.f45723c || jCurrentTimeMillis < 0;
        }

        public final boolean shouldUpdateData() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f45724d;
            return jCurrentTimeMillis > this.f45722b || jCurrentTimeMillis < 0;
        }

        @NonNull
        public String toString() {
            return "CachedData{tag='" + this.f45721a + "', refreshTime=" + this.f45722b + ", expiryTime=" + this.f45723c + ", mCachedTime=" + this.f45724d + ", mCachedData=" + this.f45725e + '}';
        }
    }
}
