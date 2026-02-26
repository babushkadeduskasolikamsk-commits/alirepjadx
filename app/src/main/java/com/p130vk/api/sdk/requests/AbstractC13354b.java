package com.p130vk.api.sdk.requests;

import com.p130vk.api.sdk.C13333o;
import com.p130vk.api.sdk.InterfaceC13328j;
import com.p130vk.api.sdk.VKApiConfig;
import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.internal.AbstractC13325a;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.requests.b */
/* loaded from: classes5.dex */
public abstract class AbstractC13354b extends AbstractC13325a implements InterfaceC13328j {

    /* renamed from: f */
    public static final a f39765f = new a(null);

    /* renamed from: a */
    public String f39766a;

    /* renamed from: b */
    public final String f39767b;

    /* renamed from: c */
    public volatile boolean f39768c;

    /* renamed from: d */
    public volatile boolean f39769d;

    /* renamed from: e */
    public final LinkedHashMap f39770e;

    /* renamed from: com.vk.api.sdk.requests.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC13354b(String method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f39766a = method;
        this.f39767b = str;
        this.f39770e = new LinkedHashMap();
    }

    @Override // com.p130vk.api.sdk.internal.AbstractC13325a
    /* renamed from: c */
    public Object mo18923c(VKApiManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        VKApiConfig vKApiConfigM47500f = manager.m47500f();
        String strM47488u = this.f39767b;
        if (strM47488u == null) {
            strM47488u = vKApiConfigM47500f.m47488u();
        }
        this.f39770e.put("lang", vKApiConfigM47500f.m47478k());
        this.f39770e.put("device_id", vKApiConfigM47500f.m47475h().getValue());
        String str = (String) vKApiConfigM47500f.m47476i().getValue();
        if (str != null) {
            m47684e().put("external_device_id", str);
        }
        this.f39770e.put(MtopJSBridge.MtopJSParam.f38572V, strM47488u);
        return manager.m47498d(m47683d(vKApiConfigM47500f).m47585c(this.f39770e).m47597o(this.f39766a).m47600r(strM47488u).m47599q(this.f39769d).m47583a(this.f39768c).m47586d(), this);
    }

    /* renamed from: d */
    public C13333o.a m47683d(VKApiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new C13333o.a();
    }

    /* renamed from: e */
    public final LinkedHashMap m47684e() {
        return this.f39770e;
    }

    public /* synthetic */ AbstractC13354b(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2);
    }
}
