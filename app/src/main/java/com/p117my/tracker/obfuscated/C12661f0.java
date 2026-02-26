package com.p117my.tracker.obfuscated;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: com.my.tracker.obfuscated.f0 */
/* loaded from: classes5.dex */
public final class C12661f0 {

    /* renamed from: a */
    private int f37984a = -1;

    /* renamed from: b */
    private int f37985b = -1;

    /* renamed from: c */
    private String f37986c;

    /* renamed from: a */
    public void m46045a(Context context) {
        this.f37984a = -1;
        this.f37985b = -1;
        this.f37986c = null;
        if (C12676i0.m46057a("android.permission.ACCESS_NETWORK_STATE", context)) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                if (activeNetworkInfo != null) {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        this.f37984a = 2;
                    } else if (type != 1) {
                        this.f37984a = 1;
                    } else {
                        this.f37984a = 3;
                    }
                    this.f37986c = activeNetworkInfo.getType() == 0 ? activeNetworkInfo.getSubtypeName() : activeNetworkInfo.getTypeName();
                }
            } catch (SecurityException unused) {
                C12728v0.m46439a("No permissions for access to network state");
            }
        }
        if (C12676i0.m46056a() || !C12676i0.m46057a("android.permission.BLUETOOTH", context)) {
            return;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null) {
                this.f37985b = defaultAdapter.isEnabled() ? 1 : 0;
            }
        } catch (SecurityException unused2) {
            C12728v0.m46439a("Permission android.permission.BLUETOOTH check was positive, but still got security exception on the bluetooth provider");
        }
    }

    /* renamed from: b */
    public void m46047b(Context context) {
    }

    /* renamed from: a */
    public void m46046a(C12696n0 c12696n0, Context context) {
        c12696n0.m46256a(this.f37984a, this.f37986c);
        int i11 = this.f37985b;
        if (i11 != -1) {
            c12696n0.m46302g(i11);
        }
    }
}
