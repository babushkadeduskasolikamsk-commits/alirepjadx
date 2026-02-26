package iq;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: iq.b */
/* loaded from: classes4.dex */
public final class C16860b {

    /* renamed from: a */
    public static final C16860b f49263a = new C16860b();

    /* renamed from: a */
    public final Map m55802a(String url, InterfaceC16859a interfaceC16859a) {
        Intrinsics.checkNotNullParameter(url, "url");
        HashMap map = new HashMap(4);
        map.put("videoUrl", url);
        return map;
    }

    /* renamed from: b */
    public final void m55803b(String str, InterfaceC16859a interfaceC16859a) {
        if (str == null) {
            str = "Unknown Url";
        }
        Map mapM55802a = m55802a(str, interfaceC16859a);
        if (interfaceC16859a != null) {
            interfaceC16859a.m55801a("Video_Start", mapM55802a);
        }
    }

    /* renamed from: c */
    public final void m55804c(String str, InterfaceC16859a interfaceC16859a, int i11, int i12) {
        if (str == null) {
            str = "Unknown Url";
        }
        Map mapM55802a = m55802a(str, interfaceC16859a);
        mapM55802a.put("playError", String.valueOf(i11));
        mapM55802a.put("PlayErrExt", String.valueOf(i12));
        if (interfaceC16859a != null) {
            interfaceC16859a.m55801a("Video_Error", mapM55802a);
        }
    }

    /* renamed from: d */
    public final void m55805d(String str, InterfaceC16859a interfaceC16859a, long j11, long j12) {
        if (str == null) {
            str = "Unknown Url";
        }
        Map mapM55802a = m55802a(str, interfaceC16859a);
        mapM55802a.put("video_max_pos", String.valueOf(j11));
        mapM55802a.put("video_duration", String.valueOf(j12));
        if (interfaceC16859a != null) {
            interfaceC16859a.m55801a("Video_Max_Played", mapM55802a);
        }
    }

    /* renamed from: e */
    public final void m55806e(String str, InterfaceC16859a interfaceC16859a, int i11) {
        if (str == null) {
            str = "Unknown Url";
        }
        Map mapM55802a = m55802a(str, interfaceC16859a);
        mapM55802a.put("playMode", String.valueOf(i11));
        if (interfaceC16859a != null) {
            interfaceC16859a.m55801a("Video_Mode_Change", mapM55802a);
        }
    }
}
