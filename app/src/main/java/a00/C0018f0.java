package a00;

import java.util.concurrent.Callable;

/* renamed from: a00.f0 */
/* loaded from: classes5.dex */
public final class C0018f0 extends C0020g0 {

    /* renamed from: f */
    public final Callable f26f;

    public /* synthetic */ C0018f0(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f26f = callable;
    }

    @Override // a00.C0020g0
    /* renamed from: a */
    public final String mo45a() {
        try {
            return (String) this.f26f.call();
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
