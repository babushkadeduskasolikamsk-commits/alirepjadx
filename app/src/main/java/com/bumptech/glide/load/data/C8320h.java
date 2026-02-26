package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.h */
/* loaded from: classes4.dex */
public class C8320h extends AbstractC8314b {
    public C8320h(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC8314b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo31364a(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8314b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo31365b(AssetManager assetManager, String str) {
        return assetManager.openFd(str);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public Class getDataClass() {
        return AssetFileDescriptor.class;
    }
}
