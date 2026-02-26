package com.aliexpress.module.traffic.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.AbstractC8130v;
import com.aliexpress.module.traffic.ReferrerSdk;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import p546r7.AbstractC20679a;

/* loaded from: classes4.dex */
public class ReferrerReceiver extends BroadcastReceiver {
    public static final String TAG = "Traffic.ReferrerReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws UnsupportedEncodingException {
        AbstractC8190i.m30867e(TAG, "ReferrerReceiver onReceive is invoked", new Object[0]);
        if (intent != null) {
            try {
                if (intent.getAction().equals("com.android.vending.INSTALL_REFERRER")) {
                    String stringExtra = intent.getStringExtra(Constants.REFERRER);
                    if (TextUtils.isEmpty(stringExtra)) {
                        try {
                            HashMap map = new HashMap();
                            map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                            TrackUtil.onCommitEvent("referrer_receiver_referrer_is_null", map);
                        } catch (Exception e11) {
                            AbstractC8190i.m30866d(TAG, e11, new Object[0]);
                        }
                    } else {
                        String strDecode = URLDecoder.decode(stringExtra, Constants.ENCODING);
                        AbstractC8190i.m30867e(TAG, "ReferrerReceiver onReceive referrer: " + strDecode, new Object[0]);
                        AbstractC8130v.m30588c(strDecode);
                        ReferrerSdk.m30430e().m30442m(context, strDecode);
                    }
                }
            } catch (Exception e12) {
                AbstractC8190i.m30866d(TAG, e12, new Object[0]);
            }
        }
    }
}
