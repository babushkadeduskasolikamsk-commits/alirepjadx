package p315j$.util.stream;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* renamed from: j$.util.stream.l */
/* loaded from: classes2.dex */
public final class C17285l extends AbstractC17258f2 {

    /* renamed from: b */
    public final /* synthetic */ int f50194b;

    /* renamed from: c */
    public Object f50195c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17285l(AbstractC17229a abstractC17229a, InterfaceC17278j2 interfaceC17278j2, int i11) {
        super(interfaceC17278j2);
        this.f50194b = i11;
        this.f50195c = abstractC17229a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17285l(InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50194b = 0;
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    public void end() {
        switch (this.f50194b) {
            case 0:
                this.f50195c = null;
                this.f50162a.end();
                break;
            default:
                super.end();
                break;
        }
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        switch (this.f50194b) {
            case 0:
                this.f50195c = new HashSet();
                this.f50162a.mo56346c(-1L);
                break;
            case 1:
            default:
                super.mo56346c(j11);
                break;
            case 2:
                this.f50162a.mo56346c(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f50194b) {
            case 0:
                if (!((Set) this.f50195c).contains(obj)) {
                    ((Set) this.f50195c).add(obj);
                    this.f50162a.accept((InterfaceC17278j2) obj);
                    break;
                }
                break;
            case 1:
                ((Consumer) ((C17310q) this.f50195c).f50233u).accept(obj);
                this.f50162a.accept((InterfaceC17278j2) obj);
                break;
            case 2:
                if (((Predicate) ((C17310q) this.f50195c).f50233u).test(obj)) {
                    this.f50162a.accept((InterfaceC17278j2) obj);
                    break;
                }
                break;
            case 3:
                this.f50162a.accept((InterfaceC17278j2) ((Function) ((C17310q) this.f50195c).f50233u).apply(obj));
                break;
            case 4:
                this.f50162a.accept(((ToIntFunction) ((C17194T) this.f50195c).f50043u).applyAsInt(obj));
                break;
            case 5:
                this.f50162a.accept(((ToLongFunction) ((C17251e0) this.f50195c).f50159u).applyAsLong(obj));
                break;
            default:
                this.f50162a.accept(((ToDoubleFunction) ((C17335v) this.f50195c).f50273u).applyAsDouble(obj));
                break;
        }
    }
}
