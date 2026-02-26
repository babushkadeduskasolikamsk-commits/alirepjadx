package p041bp;

import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s30.C21415i;

/* renamed from: bp.d */
/* loaded from: classes.dex */
public final class C3441d extends Thread {

    /* renamed from: b */
    public static final a f12037b = new a(null);

    /* renamed from: a */
    public b f12038a;

    /* renamed from: bp.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: bp.d$b */
    public interface b {
        /* renamed from: a */
        void mo15319a(String str);
    }

    /* renamed from: a */
    public final void m15320a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            b bVar = this.f12038a;
            if (bVar != null) {
                bVar.mo15319a(line);
            }
        }
    }

    /* renamed from: b */
    public final C3441d m15321b(b logcatListener) {
        Intrinsics.checkNotNullParameter(logcatListener, "logcatListener");
        this.f12038a = logcatListener;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process processStart = null;
        try {
            processStart = new ProcessBuilder("logcat").start();
            InputStream inputStream = processStart.getInputStream();
            if (inputStream != null) {
                m15320a(inputStream);
            }
            processStart.destroy();
        } catch (Throwable th2) {
            try {
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                C21415i.m68740b().m68743e(th2);
                Log.e("LogcatWatchDog", message);
                b bVar = this.f12038a;
                if (bVar != null) {
                    bVar.mo15319a(message);
                }
                if (processStart != null) {
                    processStart.destroy();
                }
            } catch (Throwable th3) {
                if (processStart != null) {
                    processStart.destroy();
                }
                throw th3;
            }
        }
    }
}
