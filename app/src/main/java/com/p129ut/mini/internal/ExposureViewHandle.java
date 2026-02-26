package com.p129ut.mini.internal;

import android.view.View;
import java.util.Map;

/* loaded from: classes5.dex */
public interface ExposureViewHandle {
    Map<String, String> getExposureViewProperties(String str, View view);

    ExposureViewTag getExposureViewTag(String str, View view);

    boolean isExposureView(String str, View view);
}
