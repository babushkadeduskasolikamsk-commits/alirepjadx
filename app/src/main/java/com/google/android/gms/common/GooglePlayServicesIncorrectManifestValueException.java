package com.google.android.gms.common;

import a00.C0015e;
import com.google.android.gms.common.annotation.KeepName;

@KeepName
/* loaded from: classes5.dex */
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int i11) {
        int i12 = C0015e.f20a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 104 + String.valueOf(i11).length() + 194);
        sb2.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
        sb2.append(i12);
        sb2.append(" but found ");
        sb2.append(i11);
        sb2.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
        super(i11, sb2.toString());
    }
}
