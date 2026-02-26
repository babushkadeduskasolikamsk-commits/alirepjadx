package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.okio.InterfaceC1771b;
import androidx.datastore.preferences.AbstractC1789b;
import androidx.datastore.preferences.C1798d;
import androidx.datastore.preferences.C1799e;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.AbstractC1794c;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;

/* renamed from: androidx.datastore.preferences.core.f */
/* loaded from: classes.dex */
public final class C1797f implements InterfaceC1771b {

    /* renamed from: a */
    public static final C1797f f6627a = new C1797f();

    /* renamed from: androidx.datastore.preferences.core.f$a */
    /* loaded from: classes3.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6628a;

        static {
            int[] iArr = new int[PreferencesProto$Value.ValueCase.values().length];
            try {
                iArr[PreferencesProto$Value.ValueCase.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f6628a = iArr;
        }
    }

    @Override // androidx.datastore.core.okio.InterfaceC1771b
    /* renamed from: a */
    public Object mo8028a(InterfaceC19785g interfaceC19785g, Continuation continuation) throws CorruptionException {
        C1798d c1798dM8089a = AbstractC1789b.f6619a.m8089a(interfaceC19785g.mo63812c2());
        MutablePreferences mutablePreferencesM8111b = AbstractC1795d.m8111b(new AbstractC1794c.b[0]);
        Map mapM8129R = c1798dM8089a.m8129R();
        Intrinsics.checkNotNullExpressionValue(mapM8129R, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapM8129R.entrySet()) {
            String name = (String) entry.getKey();
            PreferencesProto$Value value = (PreferencesProto$Value) entry.getValue();
            C1797f c1797f = f6627a;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            c1797f.m8120c(name, value, mutablePreferencesM8111b);
        }
        return mutablePreferencesM8111b.m8108d();
    }

    /* renamed from: c */
    public final void m8120c(String str, PreferencesProto$Value preferencesProto$Value, MutablePreferences mutablePreferences) throws CorruptionException {
        PreferencesProto$Value.ValueCase valueCaseM8070g0 = preferencesProto$Value.m8070g0();
        switch (valueCaseM8070g0 == null ? -1 : a.f6628a[valueCaseM8070g0.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.m8097j(AbstractC1796e.m8112a(str), Boolean.valueOf(preferencesProto$Value.m8062X()));
                return;
            case 2:
                mutablePreferences.m8097j(AbstractC1796e.m8115d(str), Float.valueOf(preferencesProto$Value.m8065b0()));
                return;
            case 3:
                mutablePreferences.m8097j(AbstractC1796e.m8114c(str), Double.valueOf(preferencesProto$Value.m8064a0()));
                return;
            case 4:
                mutablePreferences.m8097j(AbstractC1796e.m8116e(str), Integer.valueOf(preferencesProto$Value.m8066c0()));
                return;
            case 5:
                mutablePreferences.m8097j(AbstractC1796e.m8117f(str), Long.valueOf(preferencesProto$Value.m8067d0()));
                return;
            case 6:
                AbstractC1794c.a aVarM8118g = AbstractC1796e.m8118g(str);
                String strM8068e0 = preferencesProto$Value.m8068e0();
                Intrinsics.checkNotNullExpressionValue(strM8068e0, "value.string");
                mutablePreferences.m8097j(aVarM8118g, strM8068e0);
                return;
            case 7:
                AbstractC1794c.a aVarM8119h = AbstractC1796e.m8119h(str);
                List listM8139T = preferencesProto$Value.m8069f0().m8139T();
                Intrinsics.checkNotNullExpressionValue(listM8139T, "value.stringSet.stringsList");
                mutablePreferences.m8097j(aVarM8119h, CollectionsKt.toSet(listM8139T));
                return;
            case 8:
                AbstractC1794c.a aVarM8113b = AbstractC1796e.m8113b(str);
                byte[] byteArray = preferencesProto$Value.m8063Y().toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "value.bytes.toByteArray()");
                mutablePreferences.m8097j(aVarM8113b, byteArray);
                return;
            case 9:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    @Override // androidx.datastore.core.okio.InterfaceC1771b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC1794c getDefaultValue() {
        return AbstractC1795d.m8110a();
    }

    /* renamed from: e */
    public final PreferencesProto$Value m8122e(Object obj) {
        if (obj instanceof Boolean) {
            GeneratedMessageLite generatedMessageLiteM8304l = PreferencesProto$Value.m8061h0().m8084w(((Boolean) obj).booleanValue()).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l, "newBuilder().setBoolean(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l;
        }
        if (obj instanceof Float) {
            GeneratedMessageLite generatedMessageLiteM8304l2 = PreferencesProto$Value.m8061h0().m8087z(((Number) obj).floatValue()).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l2, "newBuilder().setFloat(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l2;
        }
        if (obj instanceof Double) {
            GeneratedMessageLite generatedMessageLiteM8304l3 = PreferencesProto$Value.m8061h0().m8086y(((Number) obj).doubleValue()).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l3, "newBuilder().setDouble(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l3;
        }
        if (obj instanceof Integer) {
            GeneratedMessageLite generatedMessageLiteM8304l4 = PreferencesProto$Value.m8061h0().m8080A(((Number) obj).intValue()).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l4, "newBuilder().setInteger(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l4;
        }
        if (obj instanceof Long) {
            GeneratedMessageLite generatedMessageLiteM8304l5 = PreferencesProto$Value.m8061h0().m8081B(((Number) obj).longValue()).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l5, "newBuilder().setLong(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l5;
        }
        if (obj instanceof String) {
            GeneratedMessageLite generatedMessageLiteM8304l6 = PreferencesProto$Value.m8061h0().m8082C((String) obj).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l6, "newBuilder().setString(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l6;
        }
        if (obj instanceof Set) {
            PreferencesProto$Value.C1787a c1787aM8061h0 = PreferencesProto$Value.m8061h0();
            C1799e.a aVarM8136U = C1799e.m8136U();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            GeneratedMessageLite generatedMessageLiteM8304l7 = c1787aM8061h0.m8083D(aVarM8136U.m8140w((Set) obj)).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l7, "newBuilder().setStringSe…                ).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l7;
        }
        if (obj instanceof byte[]) {
            GeneratedMessageLite generatedMessageLiteM8304l8 = PreferencesProto$Value.m8061h0().m8085x(ByteString.copyFrom((byte[]) obj)).m8304l();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM8304l8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (PreferencesProto$Value) generatedMessageLiteM8304l8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // androidx.datastore.core.okio.InterfaceC1771b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Object mo8029b(AbstractC1794c abstractC1794c, InterfaceC19783f interfaceC19783f, Continuation continuation) {
        Map mapMo8090a = abstractC1794c.mo8090a();
        C1798d.a aVarM8126U = C1798d.m8126U();
        for (Map.Entry entry : mapMo8090a.entrySet()) {
            aVarM8126U.m8132w(((AbstractC1794c.a) entry.getKey()).m8109a(), m8122e(entry.getValue()));
        }
        ((C1798d) aVarM8126U.m8304l()).m8433g(interfaceC19783f.mo63805Z1());
        return Unit.INSTANCE;
    }
}
