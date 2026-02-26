package p050c4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: c4.e */
/* loaded from: classes.dex */
public interface InterfaceC3595e extends Closeable {

    /* renamed from: c4.e$a */
    public static abstract class a {

        /* renamed from: b */
        public static final C23529a f12356b = new C23529a(null);

        /* renamed from: a */
        public final int f12357a;

        /* renamed from: c4.e$a$a, reason: collision with other inner class name */
        public static final class C23529a {
            public /* synthetic */ C23529a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C23529a() {
            }
        }

        public a(int i11) {
            this.f12357a = i11;
        }

        /* renamed from: a */
        public final void m15687a(String str) {
            if (StringsKt.equals(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i11 = 0;
            boolean z11 = false;
            while (i11 <= length) {
                boolean z12 = Intrinsics.compare((int) str.charAt(!z11 ? i11 : length), 32) <= 0;
                if (z11) {
                    if (!z12) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z12) {
                    i11++;
                } else {
                    z11 = true;
                }
            }
            if (str.subSequence(i11, length + 1).toString().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }

        /* renamed from: b */
        public void mo12860b(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* renamed from: c */
        public void m15688c(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
            if (!db2.isOpen()) {
                String path = db2.getPath();
                if (path != null) {
                    m15687a(path);
                    return;
                }
                return;
            }
            List listMo12968y = null;
            try {
                try {
                    listMo12968y = db2.mo12968y();
                } finally {
                    if (listMo12968y != null) {
                        Iterator it = listMo12968y.iterator();
                        while (it.hasNext()) {
                            Object second = ((Pair) it.next()).second;
                            Intrinsics.checkNotNullExpressionValue(second, "second");
                            m15687a((String) second);
                        }
                    } else {
                        String path2 = db2.getPath();
                        if (path2 != null) {
                            m15687a(path2);
                        }
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                db2.close();
            } catch (IOException unused2) {
            }
            if (listMo12968y != null) {
                return;
            }
        }

        /* renamed from: d */
        public abstract void mo12861d(InterfaceC3594d interfaceC3594d);

        /* renamed from: e */
        public abstract void mo12862e(InterfaceC3594d interfaceC3594d, int i11, int i12);

        /* renamed from: f */
        public void mo12863f(InterfaceC3594d db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* renamed from: g */
        public abstract void mo12864g(InterfaceC3594d interfaceC3594d, int i11, int i12);
    }

    /* renamed from: c4.e$b */
    public static final class b {

        /* renamed from: f */
        public static final C23530b f12358f = new C23530b(null);

        /* renamed from: a */
        public final Context f12359a;

        /* renamed from: b */
        public final String f12360b;

        /* renamed from: c */
        public final a f12361c;

        /* renamed from: d */
        public final boolean f12362d;

        /* renamed from: e */
        public final boolean f12363e;

        /* renamed from: c4.e$b$a */
        public static class a {

            /* renamed from: a */
            public final Context f12364a;

            /* renamed from: b */
            public String f12365b;

            /* renamed from: c */
            public a f12366c;

            /* renamed from: d */
            public boolean f12367d;

            /* renamed from: e */
            public boolean f12368e;

            public a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.f12364a = context;
            }

            /* renamed from: a */
            public a m15690a(boolean z11) {
                this.f12368e = z11;
                return this;
            }

            /* renamed from: b */
            public b m15691b() {
                String str;
                a aVar = this.f12366c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f12367d && ((str = this.f12365b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f12364a, this.f12365b, aVar, this.f12367d, this.f12368e);
            }

            /* renamed from: c */
            public a m15692c(a callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.f12366c = callback;
                return this;
            }

            /* renamed from: d */
            public a m15693d(String str) {
                this.f12365b = str;
                return this;
            }

            /* renamed from: e */
            public a m15694e(boolean z11) {
                this.f12367d = z11;
                return this;
            }
        }

        /* renamed from: c4.e$b$b, reason: collision with other inner class name */
        public static final class C23530b {
            public /* synthetic */ C23530b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m15695a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new a(context);
            }

            public C23530b() {
            }
        }

        public b(Context context, String str, a callback, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f12359a = context;
            this.f12360b = str;
            this.f12361c = callback;
            this.f12362d = z11;
            this.f12363e = z12;
        }

        /* renamed from: a */
        public static final a m15689a(Context context) {
            return f12358f.m15695a(context);
        }
    }

    /* renamed from: c4.e$c */
    public interface c {
        /* renamed from: a */
        InterfaceC3595e mo12983a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    /* renamed from: o1 */
    InterfaceC3594d mo12932o1();

    void setWriteAheadLoggingEnabled(boolean z11);
}
