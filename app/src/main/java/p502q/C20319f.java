package p502q;

/* renamed from: q.f */
/* loaded from: classes.dex */
public class C20319f implements InterfaceC20318e {
    @Override // p502q.InterfaceC20318e
    public void commitParamParseError(String str, String str2, String str3, String str4) {
        C20314a.commitParamParseError(str, str2, str3, str4);
    }

    @Override // p502q.InterfaceC20318e
    public void onJsBridgeReturn(String str, String str2, String str3, String str4, String str5) {
        C20314a.commitJsBridgeReturn(str, str3, str4, str5);
    }

    @Override // p502q.InterfaceC20318e
    public void didCallAtURL(String str, String str2, String str3) {
    }

    @Override // p502q.InterfaceC20318e
    public void didCallBackAtURL(String str, String str2, String str3, String str4) {
    }

    @Override // p502q.InterfaceC20318e
    public void didOccurError(String str, String str2, String str3, String str4) {
    }
}
