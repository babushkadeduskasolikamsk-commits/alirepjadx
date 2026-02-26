package androidx.room.util;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p032b4.InterfaceC3283b;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3597g;

/* renamed from: androidx.room.util.b */
/* loaded from: classes.dex */
public abstract class AbstractC2744b {
    /* renamed from: a */
    public static final void m13018a(InterfaceC3283b interfaceC3283b) {
        AbstractC2745c.m13026a(interfaceC3283b);
    }

    /* renamed from: b */
    public static final void m13019b(InterfaceC3594d interfaceC3594d) {
        DBUtil__DBUtil_androidKt.m13002a(interfaceC3594d);
    }

    /* renamed from: c */
    public static final Object m13020c(RoomDatabase roomDatabase, boolean z11, Continuation continuation) {
        return DBUtil__DBUtil_androidKt.m13003b(roomDatabase, z11, continuation);
    }

    /* renamed from: d */
    public static final Object m13021d(RoomDatabase roomDatabase, boolean z11, boolean z12, Function1 function1) {
        return DBUtil__DBUtil_androidKt.m13004c(roomDatabase, z11, z12, function1);
    }

    /* renamed from: e */
    public static final Object m13022e(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        return DBUtil__DBUtil_androidKt.m13005d(roomDatabase, function1, continuation);
    }

    /* renamed from: f */
    public static final Object m13023f(RoomDatabase roomDatabase, boolean z11, boolean z12, Function1 function1, Continuation continuation) {
        return DBUtil__DBUtil_androidKt.m13006e(roomDatabase, z11, z12, function1, continuation);
    }

    /* renamed from: g */
    public static final Cursor m13024g(RoomDatabase roomDatabase, InterfaceC3597g interfaceC3597g, boolean z11, CancellationSignal cancellationSignal) {
        return DBUtil__DBUtil_androidKt.m13007f(roomDatabase, interfaceC3597g, z11, cancellationSignal);
    }

    /* renamed from: h */
    public static final int m13025h(File file) {
        return DBUtil__DBUtil_androidKt.m13008g(file);
    }
}
