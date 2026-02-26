package ua0;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.uuid.Uuid;
import kotlinx.serialization.Polymorphic;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.NamedCompanion;
import qa0.C20420e;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;

/* renamed from: ua0.z1 */
/* loaded from: classes3.dex */
public abstract class AbstractC22195z1 {
    /* renamed from: a */
    public static final Object m70697a(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static final InterfaceC20417b m70698b(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return m70700d(kClass, new InterfaceC20417b[0]);
    }

    /* renamed from: c */
    public static final InterfaceC20417b m70699c(Class cls, InterfaceC20417b... args) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        if (cls.isEnum() && m70709m(cls)) {
            return m70701e(cls);
        }
        InterfaceC20417b interfaceC20417bM70707k = m70707k(cls, (InterfaceC20417b[]) Arrays.copyOf(args, args.length));
        if (interfaceC20417bM70707k != null) {
            return interfaceC20417bM70707k;
        }
        InterfaceC20417b interfaceC20417bM70704h = m70704h(cls);
        if (interfaceC20417bM70704h != null) {
            return interfaceC20417bM70704h;
        }
        InterfaceC20417b interfaceC20417bM70702f = m70702f(cls, (InterfaceC20417b[]) Arrays.copyOf(args, args.length));
        if (interfaceC20417bM70702f != null) {
            return interfaceC20417bM70702f;
        }
        if (m70710n(cls)) {
            return new C20420e(JvmClassMappingKt.getKotlinClass(cls));
        }
        return null;
    }

    /* renamed from: d */
    public static final InterfaceC20417b m70700d(KClass kClass, InterfaceC20417b... args) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        return m70699c(JvmClassMappingKt.getJavaClass(kClass), (InterfaceC20417b[]) Arrays.copyOf(args, args.length));
    }

    /* renamed from: e */
    public static final InterfaceC20417b m70701e(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
        Intrinsics.checkNotNull(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new C22112h0(canonicalName, (Enum[]) enumConstants);
    }

    /* renamed from: f */
    public static final InterfaceC20417b m70702f(Class cls, InterfaceC20417b... interfaceC20417bArr) {
        Field field;
        InterfaceC20417b interfaceC20417bM70706j;
        Object objM70703g = m70703g(cls);
        if (objM70703g != null && (interfaceC20417bM70706j = m70706j(objM70703g, (InterfaceC20417b[]) Arrays.copyOf(interfaceC20417bArr, interfaceC20417bArr.length))) != null) {
            return interfaceC20417bM70706j;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i11 = 0;
            Class<?> cls2 = null;
            boolean z11 = false;
            while (true) {
                if (i11 < length) {
                    Class<?> cls3 = declaredClasses[i11];
                    if (Intrinsics.areEqual(cls3.getSimpleName(), "$serializer")) {
                        if (z11) {
                            break;
                        }
                        z11 = true;
                        cls2 = cls3;
                    }
                    i11++;
                } else if (!z11) {
                }
            }
            cls2 = null;
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof InterfaceC20417b) {
                return (InterfaceC20417b) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    /* renamed from: g */
    public static final Object m70703g(Class cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i11];
            if (cls2.getAnnotation(NamedCompanion.class) != null) {
                break;
            }
            i11++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return m70697a(cls, simpleName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        r5 = null;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final qa0.InterfaceC20417b m70704h(java.lang.Class r11) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.String r0 = r11.getCanonicalName()
            r1 = 0
            if (r0 == 0) goto Lae
            java.lang.String r2 = "java."
            r3 = 0
            r4 = 2
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r0, r2, r3, r4, r1)
            if (r2 != 0) goto Lae
            java.lang.String r2 = "kotlin."
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r2, r3, r4, r1)
            if (r0 == 0) goto L1b
            goto Lae
        L1b:
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r2 = "getDeclaredFields(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            int r2 = r0.length
            r6 = r1
            r4 = 0
            r5 = 0
        L28:
            r7 = 1
            if (r4 >= r2) goto L56
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto L53
            java.lang.Class r9 = r8.getType()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r11)
            if (r9 == 0) goto L53
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L53
            if (r5 == 0) goto L51
        L4f:
            r6 = r1
            goto L59
        L51:
            r6 = r8
            r5 = 1
        L53:
            int r4 = r4 + 1
            goto L28
        L56:
            if (r5 != 0) goto L59
            goto L4f
        L59:
            if (r6 != 0) goto L5c
            return r1
        L5c:
            java.lang.Object r0 = r6.get(r1)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            java.lang.String r2 = "getMethods(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            int r2 = r11.length
            r5 = r1
            r4 = 0
        L6c:
            if (r3 >= r2) goto L9d
            r6 = r11[r3]
            java.lang.String r8 = r6.getName()
            java.lang.String r9 = "serializer"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto L9a
            java.lang.Class[] r8 = r6.getParameterTypes()
            java.lang.String r9 = "getParameterTypes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            int r8 = r8.length
            if (r8 != 0) goto L9a
            java.lang.Class r8 = r6.getReturnType()
            java.lang.Class<qa0.b> r9 = qa0.InterfaceC20417b.class
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto L9a
            if (r4 == 0) goto L98
        L96:
            r5 = r1
            goto La0
        L98:
            r5 = r6
            r4 = 1
        L9a:
            int r3 = r3 + 1
            goto L6c
        L9d:
            if (r4 != 0) goto La0
            goto L96
        La0:
            if (r5 != 0) goto La3
            return r1
        La3:
            java.lang.Object r11 = r5.invoke(r0, r1)
            boolean r0 = r11 instanceof qa0.InterfaceC20417b
            if (r0 == 0) goto Lae
            qa0.b r11 = (qa0.InterfaceC20417b) r11
            return r11
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ua0.AbstractC22195z1.m70704h(java.lang.Class):qa0.b");
    }

    /* renamed from: i */
    public static final Map m70705i() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(String.class), AbstractC20722a.m66287I(StringCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Character.TYPE), AbstractC20722a.m66281C(CharCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(char[].class), AbstractC20722a.m66293d());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Double.TYPE), AbstractC20722a.m66282D(DoubleCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(double[].class), AbstractC20722a.m66294e());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Float.TYPE), AbstractC20722a.m66283E(FloatCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(float[].class), AbstractC20722a.m66295f());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Long.TYPE), AbstractC20722a.m66285G(LongCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(long[].class), AbstractC20722a.m66298i());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(ULong.class), AbstractC20722a.m66313x(ULong.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Integer.TYPE), AbstractC20722a.m66284F(IntCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(int[].class), AbstractC20722a.m66296g());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UInt.class), AbstractC20722a.m66312w(UInt.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Short.TYPE), AbstractC20722a.m66286H(ShortCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(short[].class), AbstractC20722a.m66304o());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UShort.class), AbstractC20722a.m66314y(UShort.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Byte.TYPE), AbstractC20722a.m66280B(ByteCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(byte[].class), AbstractC20722a.m66292c());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UByte.class), AbstractC20722a.m66311v(UByte.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Boolean.TYPE), AbstractC20722a.m66279A(BooleanCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(boolean[].class), AbstractC20722a.m66291b());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Unit.class), AbstractC20722a.m66315z(Unit.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Void.class), AbstractC20722a.m66301l());
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Duration.class), AbstractC20722a.m66288J(Duration.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(ULongArray.class), AbstractC20722a.m66308s());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UIntArray.class), AbstractC20722a.m66307r());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UShortArray.class), AbstractC20722a.m66309t());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UByteArray.class), AbstractC20722a.m66306q());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Uuid.class), AbstractC20722a.m66289K(Uuid.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* renamed from: j */
    public static final InterfaceC20417b m70706j(Object obj, InterfaceC20417b... interfaceC20417bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (interfaceC20417bArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC20417bArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i11 = 0; i11 < length; i11++) {
                    clsArr2[i11] = InterfaceC20417b.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC20417bArr, interfaceC20417bArr.length));
            if (objInvoke instanceof InterfaceC20417b) {
                return (InterfaceC20417b) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                throw e11;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e11.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* renamed from: k */
    public static final InterfaceC20417b m70707k(Class cls, InterfaceC20417b... interfaceC20417bArr) {
        Object objM70697a = m70697a(cls, "Companion");
        if (objM70697a == null) {
            return null;
        }
        return m70706j(objM70697a, (InterfaceC20417b[]) Arrays.copyOf(interfaceC20417bArr, interfaceC20417bArr.length));
    }

    /* renamed from: l */
    public static final boolean m70708l(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return JvmClassMappingKt.getJavaClass(kClass).isInterface();
    }

    /* renamed from: m */
    public static final boolean m70709m(Class cls) {
        return cls.getAnnotation(Serializable.class) == null && cls.getAnnotation(Polymorphic.class) == null;
    }

    /* renamed from: n */
    public static final boolean m70710n(Class cls) {
        if (cls.getAnnotation(Polymorphic.class) != null) {
            return true;
        }
        Serializable serializable = (Serializable) cls.getAnnotation(Serializable.class);
        return serializable != null && Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(serializable.with()), Reflection.getOrCreateKotlinClass(C20420e.class));
    }

    /* renamed from: o */
    public static final boolean m70711o(KClass rootClass) {
        Intrinsics.checkNotNullParameter(rootClass, "rootClass");
        return JvmClassMappingKt.getJavaClass(rootClass).isArray();
    }

    /* renamed from: p */
    public static final Void m70712p(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        AbstractC22079a2.m70434f(kClass);
        throw new KotlinNothingValueException();
    }

    /* renamed from: q */
    public static final Object[] m70713q(ArrayList arrayList, KClass eClass) throws NegativeArraySizeException {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) JvmClassMappingKt.getJavaClass(eClass), arrayList.size());
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        return array;
    }
}
