package com.taobao.statistic.core;

import android.content.Context;
import com.p129ut.device.UTDevice;
import p326j9.AbstractC17467q;

/* loaded from: classes5.dex */
public class DeviceInfo {
    private static Device s_device;

    @Deprecated
    public static Device getDevice(Context context) {
        Device device = s_device;
        if (device != null) {
            return device;
        }
        Device device2 = new Device();
        device2.setImei(AbstractC17467q.m57077b(context));
        device2.setImsi(AbstractC17467q.m57079d(context));
        device2.setUdid(UTDevice.getUtdid(context));
        s_device = device2;
        return device2;
    }
}
