package a40;

/* renamed from: a40.a */
/* loaded from: classes.dex */
public class C0110a implements InterfaceC0113d {

    /* renamed from: a */
    public final int f210a;

    /* renamed from: b */
    public final InterfaceC0113d[] f211b;

    /* renamed from: c */
    public final C0111b f212c;

    public C0110a(int i11, InterfaceC0113d... interfaceC0113dArr) {
        this.f210a = i11;
        this.f211b = interfaceC0113dArr;
        this.f212c = new C0111b(i11);
    }

    @Override // a40.InterfaceC0113d
    /* renamed from: a */
    public StackTraceElement[] mo383a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f210a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrMo383a = stackTraceElementArr;
        for (InterfaceC0113d interfaceC0113d : this.f211b) {
            if (stackTraceElementArrMo383a.length <= this.f210a) {
                break;
            }
            stackTraceElementArrMo383a = interfaceC0113d.mo383a(stackTraceElementArr);
        }
        return stackTraceElementArrMo383a.length > this.f210a ? this.f212c.mo383a(stackTraceElementArrMo383a) : stackTraceElementArrMo383a;
    }
}
