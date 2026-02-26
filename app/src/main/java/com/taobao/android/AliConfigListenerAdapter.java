package com.taobao.android;

import com.taobao.orange.OConfigListener;
import java.util.Map;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public class AliConfigListenerAdapter implements OConfigListener {
    private static final String TAG = "AliConfigListenerAdapterImpl";
    private final AliConfigListener mAliConfigListener;

    public AliConfigListenerAdapter(AliConfigListener aliConfigListener) {
        this.mAliConfigListener = aliConfigListener;
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map<String, String> map) {
        Objects.toString(map);
        this.mAliConfigListener.onConfigUpdate(str, map);
    }
}
