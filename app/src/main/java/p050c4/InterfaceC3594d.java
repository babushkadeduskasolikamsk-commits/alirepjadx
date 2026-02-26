package p050c4;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* renamed from: c4.d */
/* loaded from: classes.dex */
public interface InterfaceC3594d extends Closeable {
    /* renamed from: B */
    void mo12945B(String str);

    /* renamed from: C1 */
    Cursor mo12946C1(InterfaceC3597g interfaceC3597g);

    /* renamed from: D */
    boolean mo12947D();

    /* renamed from: H1 */
    boolean mo12948H1();

    /* renamed from: R0 */
    void mo12949R0(int i11);

    /* renamed from: R1 */
    boolean mo12950R1();

    /* renamed from: U1 */
    void mo12951U1(long j11);

    /* renamed from: V */
    long mo12952V();

    /* renamed from: X0 */
    InterfaceC3598h mo12953X0(String str);

    /* renamed from: Y */
    void mo12954Y();

    /* renamed from: Z */
    void mo12955Z(String str, Object[] objArr);

    /* renamed from: a0 */
    void mo12956a0();

    /* renamed from: b1 */
    void mo12957b1();

    /* renamed from: d1 */
    boolean mo12958d1();

    String getPath();

    int getVersion();

    /* renamed from: i1 */
    long mo12959i1();

    boolean isOpen();

    /* renamed from: j0 */
    boolean mo12960j0();

    /* renamed from: j1 */
    int mo12961j1(String str, int i11, ContentValues contentValues, String str2, Object[] objArr);

    /* renamed from: k0 */
    void mo12962k0();

    /* renamed from: p1 */
    boolean mo12964p1();

    /* renamed from: s1 */
    Cursor mo12965s1(String str);

    /* renamed from: v */
    void mo12966v();

    /* renamed from: x */
    Cursor mo12967x(InterfaceC3597g interfaceC3597g, CancellationSignal cancellationSignal);

    /* renamed from: y */
    List mo12968y();
}
