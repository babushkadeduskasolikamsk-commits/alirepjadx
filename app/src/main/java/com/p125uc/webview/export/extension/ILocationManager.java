package com.p125uc.webview.export.extension;

import android.location.LocationListener;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public interface ILocationManager {
    void removeUpdates(LocationListener locationListener);

    void requestLocationUpdates(String str, long j11, float f11, LocationListener locationListener);

    void requestLocationUpdatesWithUrl(String str, long j11, float f11, LocationListener locationListener, String str2);
}
