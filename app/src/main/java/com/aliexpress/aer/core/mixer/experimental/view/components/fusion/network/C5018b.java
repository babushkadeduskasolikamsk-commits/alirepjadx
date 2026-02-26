package com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network;

import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.fusion.network.FusionNetworkRequest;
import gh.AbstractC14848a;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import ph.InterfaceC20194h;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.b */
/* loaded from: classes.dex */
public final class C5018b extends AbstractC14848a {

    /* renamed from: b */
    public final FusionNetworkRequest.AbstractC8803c f17728b;

    /* renamed from: c */
    public final CachePolicy f17729c;

    /* renamed from: d */
    public final Configuration f17730d;

    /* renamed from: e */
    public final Protocol f17731e;

    /* renamed from: f */
    public final Class f17732f;

    /* renamed from: g */
    public final Task f17733g;

    /* renamed from: h */
    public final long f17734h;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C5018b(com.fusion.network.FusionNetworkRequest.AbstractC8803c r2, com.aliexpress.aer.core.network.model.request.parts.CachePolicy r3, com.aliexpress.aer.core.network.model.request.Configuration r4, com.aliexpress.aer.core.network.model.request.parts.Protocol r5, java.lang.Long r6) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.C5018b.<init>(com.fusion.network.FusionNetworkRequest$c, com.aliexpress.aer.core.network.model.request.parts.CachePolicy, com.aliexpress.aer.core.network.model.request.Configuration, com.aliexpress.aer.core.network.model.request.parts.Protocol, java.lang.Long):void");
    }

    /* renamed from: d */
    public final DataType m20835d(InterfaceC20194h interfaceC20194h) {
        FusionNetworkRequest.AbstractC8803c abstractC8803c = this.f17728b;
        if (abstractC8803c instanceof FusionNetworkRequest.AbstractC8803c.c) {
            return null;
        }
        if (!(abstractC8803c instanceof FusionNetworkRequest.AbstractC8803c.d)) {
            throw new NoWhenBranchMatchedException();
        }
        FusionNetworkRequest.AbstractC8803c.b bVarM33095d = ((FusionNetworkRequest.AbstractC8803c.d) abstractC8803c).m33095d();
        if (bVarM33095d instanceof FusionNetworkRequest.AbstractC8803c.b.C23688b) {
            return new DataType.File(new File(((FusionNetworkRequest.AbstractC8803c.b.C23688b) bVarM33095d).m33089b()));
        }
        if (bVarM33095d instanceof FusionNetworkRequest.AbstractC8803c.b.c) {
            return new DataType.Form(((FusionNetworkRequest.AbstractC8803c.b.c) bVarM33095d).m33090b());
        }
        if (bVarM33095d instanceof FusionNetworkRequest.AbstractC8803c.b.d) {
            return new DataType.RequestBody(AbstractC19771z.Companion.m63684b(((FusionNetworkRequest.AbstractC8803c.b.d) bVarM33095d).m33091b(), C19767v.f58299g.m63552a(MimeType.JSON)));
        }
        if (bVarM33095d instanceof FusionNetworkRequest.AbstractC8803c.b.e) {
            return new DataType.MultipartForm(new File(((FusionNetworkRequest.AbstractC8803c.b.e) bVarM33095d).m33092b()));
        }
        if (bVarM33095d instanceof FusionNetworkRequest.AbstractC8803c.b.f) {
            return new DataType.Plain(((FusionNetworkRequest.AbstractC8803c.b.f) bVarM33095d).m33093b());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public CachePolicy getCachePolicy() {
        return this.f17729c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Configuration getConfiguration() {
        return this.f17730d;
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public Protocol getProtocol() {
        return this.f17731e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f17732f;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Task getTask() {
        return this.f17733g;
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public long getTimeout() {
        return this.f17734h;
    }
}
