package com.p125uc.sandboxExport;

import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.p125uc.sandboxExport.IChildProcessSetup;
import com.p125uc.sandboxExport.helper.C13073c;

/* renamed from: com.uc.sandboxExport.i */
/* loaded from: classes5.dex */
final class BinderC13077i extends IChildProcessSetup.Stub {

    /* renamed from: a */
    final /* synthetic */ SandboxedProcessService f38788a;

    public BinderC13077i(SandboxedProcessService sandboxedProcessService) {
        this.f38788a = sandboxedProcessService;
    }

    @Override // com.p125uc.sandboxExport.IChildProcessSetup
    public final IBinder preSetupConnection(Bundle bundle) {
        ParcelFileDescriptor[] parcelFileDescriptorArr;
        if (this.f38788a.f38759l.getExtras() == null) {
            C13073c.m46833a(4, this.f38788a.f38750c, "preSetupConnection, mLastIntent has not extras", null);
            this.f38788a.f38759l.putExtras(bundle);
            this.f38788a.m46820a();
        }
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("dex.fd");
        Parcelable[] parcelableArray = bundle.getParcelableArray("lib.fd");
        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) bundle.getParcelable("crash.fd");
        C13073c.m46836a(this.f38788a.f38750c, "preSetupConnection, dex fd: %s", parcelFileDescriptor);
        if (parcelableArray != null) {
            parcelFileDescriptorArr = new ParcelFileDescriptor[parcelableArray.length];
            System.arraycopy(parcelableArray, 0, parcelFileDescriptorArr, 0, parcelableArray.length);
        } else {
            parcelFileDescriptorArr = null;
        }
        try {
            this.f38788a.init(parcelFileDescriptor, parcelFileDescriptorArr, parcelFileDescriptor2);
            C13073c.m46833a(4, this.f38788a.f38750c, "preSetupConnection done.", null);
            return this.f38788a.f38757j;
        } catch (Throwable th2) {
            C13073c.m46835a(this.f38788a.f38750c, "preSetupConnection.init exception", th2);
            throw th2;
        }
    }
}
