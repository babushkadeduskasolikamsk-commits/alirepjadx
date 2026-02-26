package p315j$.util.stream;

import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.k */
/* loaded from: classes2.dex */
public final class C17280k extends AbstractC17258f2 {

    /* renamed from: b */
    public final /* synthetic */ int f50185b = 2;

    /* renamed from: c */
    public boolean f50186c;

    /* renamed from: d */
    public Object f50187d;

    public /* synthetic */ C17280k(InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17280k(C17149J3 c17149j3, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50187d = c17149j3;
        this.f50186c = true;
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        switch (this.f50185b) {
            case 0:
                this.f50186c = false;
                this.f50187d = null;
                this.f50162a.mo56346c(-1L);
                break;
            case 1:
                this.f50162a.mo56346c(-1L);
                break;
            default:
                this.f50162a.mo56346c(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) throws Exception {
        switch (this.f50185b) {
            case 0:
                InterfaceC17278j2 interfaceC17278j2 = this.f50162a;
                if (obj == null) {
                    if (this.f50186c) {
                        return;
                    }
                    this.f50186c = true;
                    this.f50187d = null;
                    interfaceC17278j2.m56376n((InterfaceC17278j2) null);
                    return;
                }
                Object obj2 = this.f50187d;
                if (obj2 == null || !obj.equals(obj2)) {
                    this.f50187d = obj;
                    interfaceC17278j2.m56376n((InterfaceC17278j2) obj);
                    return;
                }
                return;
            case 1:
                Stream stream = (Stream) ((C17086g) ((C17310q) this.f50187d).f50233u).apply((C17086g) obj);
                if (stream != null) {
                    try {
                        boolean z11 = this.f50186c;
                        InterfaceC17278j2 interfaceC17278j22 = this.f50162a;
                        if (!z11) {
                            ((Stream) stream.sequential()).forEach(interfaceC17278j22);
                        } else {
                            Spliterator spliterator = ((Stream) stream.sequential()).spliterator();
                            while (!interfaceC17278j22.mo56350e() && spliterator.tryAdvance(interfaceC17278j22)) {
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            stream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                if (stream != null) {
                    stream.close();
                    return;
                }
                return;
            default:
                if (this.f50186c) {
                    boolean zTest = ((C17149J3) this.f50187d).f49979u.test(obj);
                    this.f50186c = zTest;
                    if (zTest) {
                        this.f50162a.m56376n((InterfaceC17278j2) obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public boolean mo56350e() {
        switch (this.f50185b) {
            case 1:
                this.f50186c = true;
                return this.f50162a.mo56350e();
            case 2:
                return !this.f50186c || this.f50162a.mo56350e();
            default:
                return super.mo56350e();
        }
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    public void end() {
        switch (this.f50185b) {
            case 0:
                this.f50186c = false;
                this.f50187d = null;
                this.f50162a.end();
                break;
            default:
                super.end();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17280k(C17310q c17310q, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50187d = c17310q;
    }
}
