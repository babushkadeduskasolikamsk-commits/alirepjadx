package okio;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.j0 */
/* loaded from: classes3.dex */
public final class C19800j0 extends C19777c {

    /* renamed from: o */
    public final Socket f58515o;

    public C19800j0(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.f58515o = socket;
    }

    @Override // okio.C19777c
    /* renamed from: B */
    public void mo61397B() throws IOException {
        try {
            this.f58515o.close();
        } catch (AssertionError e11) {
            if (!AbstractC19818x.m64010e(e11)) {
                throw e11;
            }
            AbstractC19819y.f58552a.log(Level.WARNING, "Failed to close timed out socket " + this.f58515o, (Throwable) e11);
        } catch (Exception e12) {
            AbstractC19819y.f58552a.log(Level.WARNING, "Failed to close timed out socket " + this.f58515o, (Throwable) e12);
        }
    }

    @Override // okio.C19777c
    /* renamed from: x */
    public IOException mo61399x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(MtopJSBridge.MtopJSParam.TIMEOUT);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
