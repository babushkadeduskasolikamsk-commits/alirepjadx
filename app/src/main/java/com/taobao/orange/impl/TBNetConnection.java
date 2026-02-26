package com.taobao.orange.impl;

import android.os.RemoteException;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.aidl.InterfaceC3065a;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.inner.INetConnection;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p010a6.C0124e;
import p010a6.C0125f;
import p616t5.InterfaceC21766l;
import p805z5.C23334a;

/* loaded from: classes.dex */
public class TBNetConnection implements INetConnection {
    private InterfaceC3065a connection;
    private C23334a network;
    private Map<String, String> params;
    private InterfaceC21766l request;

    @Override // com.taobao.orange.inner.INetConnection
    public void addHeader(String str, String str2) {
        InterfaceC21766l interfaceC21766l = this.request;
        if (interfaceC21766l != null) {
            interfaceC21766l.addHeader(str, str2);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void connect() throws IOException {
        this.connection = this.network.m71385c(this.request, null);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void disconnect() {
        try {
            InterfaceC3065a interfaceC3065a = this.connection;
            if (interfaceC3065a != null) {
                interfaceC3065a.cancel();
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public Map<String, List<String>> getHeadFields() {
        InterfaceC3065a interfaceC3065a = this.connection;
        if (interfaceC3065a == null) {
            return null;
        }
        try {
            return interfaceC3065a.mo14413k();
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.taobao.orange.inner.INetConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getResponse() throws java.lang.Throwable {
        /*
            r6 = this;
            anetwork.channel.aidl.a r0 = r6.connection
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            anetwork.channel.aidl.d r0 = r0.mo14410M1()     // Catch: java.lang.Throwable -> L3f android.os.RemoteException -> L44
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L35 android.os.RemoteException -> L3a
            r2.<init>()     // Catch: java.lang.Throwable -> L35 android.os.RemoteException -> L3a
            r1 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
        L13:
            int r3 = r0.read(r1)     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            r4 = -1
            if (r3 == r4) goto L23
            r4 = 0
            r2.write(r1, r4, r3)     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            goto L13
        L1f:
            r1 = move-exception
            goto L4e
        L21:
            r1 = move-exception
            goto L48
        L23:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            byte[] r3 = r2.toByteArray()     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            java.lang.String r4 = "utf-8"
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            r0.close()     // Catch: android.os.RemoteException -> L31
        L31:
            com.taobao.orange.util.OrangeUtils.close(r2)
            return r1
        L35:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L4e
        L3a:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L48
        L3f:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto L4e
        L44:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
        L48:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L1f
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L1f
            throw r3     // Catch: java.lang.Throwable -> L1f
        L4e:
            if (r0 == 0) goto L53
            r0.close()     // Catch: android.os.RemoteException -> L53
        L53:
            com.taobao.orange.util.OrangeUtils.close(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.orange.impl.TBNetConnection.getResponse():java.lang.String");
    }

    @Override // com.taobao.orange.inner.INetConnection
    public int getResponseCode() throws IOException {
        InterfaceC3065a interfaceC3065a = this.connection;
        if (interfaceC3065a == null) {
            return 0;
        }
        try {
            return interfaceC3065a.getStatusCode();
        } catch (RemoteException e11) {
            throw new IOException(e11);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void openConnection(String str) throws IOException {
        this.network = new C23334a(GlobalOrange.context);
        C0124e c0124e = new C0124e(str);
        this.request = c0124e;
        c0124e.mo425e(OConstant.UTF_8);
        this.request.mo423c(5000);
        this.request.mo438r(5000);
        Map<String, String> map = this.params;
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : this.params.entrySet()) {
            arrayList.add(new C0125f(entry.getKey(), entry.getValue()));
        }
        this.request.mo431k(arrayList);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setBody(byte[] bArr) throws IOException {
        InterfaceC21766l interfaceC21766l = this.request;
        if (interfaceC21766l != null) {
            interfaceC21766l.mo435o(new ByteArrayEntry(bArr));
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setMethod(String str) throws ProtocolException {
        InterfaceC21766l interfaceC21766l = this.request;
        if (interfaceC21766l != null) {
            interfaceC21766l.setMethod(str);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setParams(Map<String, String> map) {
        this.params = map;
    }
}
