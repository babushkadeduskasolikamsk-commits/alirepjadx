package com.taobao.securityjni.tools;

@Deprecated
/* loaded from: classes5.dex */
public class DataContext {
    public int category;
    public byte[] extData;
    public int index;
    public int type;

    public DataContext() {
        this.index = -1;
        this.extData = null;
        this.category = -1;
        this.type = -1;
    }

    public DataContext(int i11, byte[] bArr) {
        this.index = i11;
        this.extData = bArr;
    }

    public DataContext(int i11, byte[] bArr, int i12, int i13) {
        this.index = i11;
        this.extData = bArr;
        this.category = i12;
        this.type = i13;
    }
}
