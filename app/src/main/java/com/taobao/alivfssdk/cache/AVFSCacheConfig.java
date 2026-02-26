package com.taobao.alivfssdk.cache;

import com.taobao.alivfssdk.utils.AVFSCacheLog;

/* loaded from: classes5.dex */
public class AVFSCacheConfig {
    public long fileMemMaxSize;
    public Long limitSize;
    public long sqliteMemMaxSize;

    public static final class Builder {
        private long fileMemMaxSize;
        private long limitSize;
        private long sqliteMemMaxSize;

        public AVFSCacheConfig build() {
            return new AVFSCacheConfig(this);
        }

        public Builder fileMemMaxSize(long j11) {
            this.fileMemMaxSize = j11;
            return this;
        }

        public Builder limitSize(long j11) {
            this.limitSize = j11;
            return this;
        }

        public Builder sqliteMemMaxSize(long j11) {
            this.sqliteMemMaxSize = j11;
            return this;
        }

        private Builder() {
            this.limitSize = -1L;
            this.fileMemMaxSize = -1L;
            this.sqliteMemMaxSize = -1L;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static AVFSCacheConfig newDefaultConfig() {
        AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
        aVFSCacheConfig.limitSize = 10485760L;
        aVFSCacheConfig.fileMemMaxSize = 0L;
        aVFSCacheConfig.sqliteMemMaxSize = 0L;
        return aVFSCacheConfig;
    }

    public void setConfig(AVFSCacheConfig aVFSCacheConfig) {
        if (aVFSCacheConfig.limitSize.longValue() >= 0) {
            this.limitSize = aVFSCacheConfig.limitSize;
        }
        long j11 = aVFSCacheConfig.fileMemMaxSize;
        if (j11 >= 0) {
            this.fileMemMaxSize = j11;
        }
        long j12 = aVFSCacheConfig.sqliteMemMaxSize;
        if (j12 >= 0) {
            this.sqliteMemMaxSize = j12;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("AVFSCacheConfig{");
        stringBuffer.append("limitSize=");
        stringBuffer.append(AVFSCacheLog.bytesIntoHumanReadable(this.limitSize.longValue()));
        stringBuffer.append(", fileMemMaxSize=");
        stringBuffer.append(AVFSCacheLog.bytesIntoHumanReadable(this.fileMemMaxSize));
        stringBuffer.append(", sqliteMemMaxSize=");
        stringBuffer.append(AVFSCacheLog.bytesIntoHumanReadable(this.sqliteMemMaxSize));
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public AVFSCacheConfig() {
        this.limitSize = -1L;
        this.fileMemMaxSize = -1L;
        this.sqliteMemMaxSize = -1L;
    }

    private AVFSCacheConfig(Builder builder) {
        this.limitSize = -1L;
        this.fileMemMaxSize = -1L;
        this.sqliteMemMaxSize = -1L;
        this.limitSize = Long.valueOf(builder.limitSize);
        this.fileMemMaxSize = builder.fileMemMaxSize;
        this.sqliteMemMaxSize = builder.sqliteMemMaxSize;
    }
}
