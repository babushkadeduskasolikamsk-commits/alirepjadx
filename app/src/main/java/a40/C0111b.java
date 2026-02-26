package a40;

/* renamed from: a40.b */
/* loaded from: classes.dex */
public class C0111b implements InterfaceC0113d {

    /* renamed from: a */
    public final int f213a;

    public C0111b(int i11) {
        this.f213a = i11;
    }

    @Override // a40.InterfaceC0113d
    /* renamed from: a */
    public StackTraceElement[] mo383a(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i11 = this.f213a;
        if (length <= i11) {
            return stackTraceElementArr;
        }
        int i12 = i11 / 2;
        int i13 = i11 - i12;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i11];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i13);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i12, stackTraceElementArr2, i13, i12);
        return stackTraceElementArr2;
    }
}
