package p648ui;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: ui.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22248a implements InterfaceC0180a {

    /* renamed from: a */
    public final String f65968a;

    /* renamed from: b */
    public final String f65969b;

    /* renamed from: c */
    public final int f65970c;

    /* renamed from: d */
    public final Map f65971d;

    /* renamed from: e */
    public InterfaceC14221a f65972e;

    public AbstractC22248a(String pathPrefix, String logicalPath) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(logicalPath, "logicalPath");
        this.f65968a = pathPrefix + logicalPath;
        this.f65969b = logicalPath;
        this.f65971d = MapsKt.emptyMap();
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f65970c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f65972e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f65971d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f65969b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f65968a;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f65972e = interfaceC14221a;
    }
}
