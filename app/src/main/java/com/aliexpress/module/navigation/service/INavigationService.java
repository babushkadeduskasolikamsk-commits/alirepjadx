package com.aliexpress.module.navigation.service;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import java.util.Map;
import p317j0.InterfaceC17370c;
import p548r9.AbstractC20694c;

/* loaded from: classes.dex */
public abstract class INavigationService extends AbstractC20694c {
    public abstract boolean dispatch(Activity activity, Fragment fragment, InterfaceC17370c interfaceC17370c, String str);

    public abstract void getConvertUrlConfig();

    public abstract boolean isValidQRCode(String str);

    public abstract boolean needStayInAeFromTraffic(Uri uri);

    public abstract boolean needStayInAeFromTraffic(String str);

    public abstract void putAll(Map<String, String> map);
}
