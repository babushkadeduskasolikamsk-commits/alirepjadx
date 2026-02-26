package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.m */
/* loaded from: classes4.dex */
public class C8325m extends AbstractC8314b {
    public C8325m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC8314b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo31364a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8314b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo31365b(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public Class getDataClass() {
        return InputStream.class;
    }
}
