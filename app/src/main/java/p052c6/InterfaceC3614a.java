package p052c6;

import anetwork.channel.aidl.DefaultFinishEvent;
import java.util.Map;
import p033b5.C3288a;

/* renamed from: c6.a */
/* loaded from: classes.dex */
public interface InterfaceC3614a {
    void onDataReceiveSize(int i11, int i12, C3288a c3288a);

    void onFinish(DefaultFinishEvent defaultFinishEvent);

    void onResponseCode(int i11, Map map);
}
