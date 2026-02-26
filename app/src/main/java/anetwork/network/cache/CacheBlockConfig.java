package anetwork.network.cache;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class CacheBlockConfig implements Serializable {
    private static final long serialVersionUID = -2567271693706129850L;
    public String blockName;
    public long blockSize;
    public boolean isCompress;
    public boolean isEncrypt;
    public boolean isRemovable;

    public CacheBlockConfig(String str, long j11, boolean z11, boolean z12, boolean z13) {
        this.blockName = str;
        this.blockSize = j11;
        this.isCompress = z11;
        this.isEncrypt = z12;
        this.isRemovable = z13;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("CacheBlockConfig [blockName=");
        sb2.append(this.blockName);
        sb2.append(", blockSize=");
        sb2.append(this.blockSize);
        sb2.append(", isCompress=");
        sb2.append(this.isCompress);
        sb2.append(", isEncrypt=");
        sb2.append(this.isEncrypt);
        sb2.append(", isRemovable=");
        sb2.append(this.isRemovable);
        sb2.append("]");
        return sb2.toString();
    }

    public CacheBlockConfig() {
    }
}
