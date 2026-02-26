package ru.mail.libverify.p584q0;

import android.os.Message;
import hh0.AbstractC15131a;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* renamed from: ru.mail.libverify.q0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC21235e {

    /* renamed from: a */
    public static final EnumC21234a[] f63056a = EnumC21234a.values();

    /* renamed from: ru.mail.libverify.q0.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63057a;

        static {
            int[] iArr = new int[b.values().length];
            f63057a = iArr;
            try {
                iArr[b.EXTENDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63057a[b.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63057a[b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.q0.e$b */
    public enum b {
        EXTENDED,
        NORMAL,
        NONE
    }

    /* renamed from: a */
    public static Message m68295a(EnumC21234a enumC21234a, Object obj) {
        int iOrdinal = enumC21234a.ordinal();
        Message messageObtain = Message.obtain();
        messageObtain.what = iOrdinal;
        messageObtain.obj = obj;
        return messageObtain;
    }

    /* renamed from: b */
    public static Message m68296b(EnumC21234a enumC21234a, Object... objArr) {
        int iOrdinal = enumC21234a.ordinal();
        Message messageObtain = Message.obtain();
        messageObtain.what = iOrdinal;
        messageObtain.obj = objArr;
        return messageObtain;
    }

    /* renamed from: c */
    public static Object m68297c(Message message) {
        Object obj = message.obj;
        if (obj != null) {
            return obj;
        }
        Locale locale = Locale.US;
        AbstractC15131a.m52857f("MessageBusUtils", "Argument must be non null (" + f63056a[message.what] + ")");
        throw new IllegalArgumentException("Argument must not be null");
    }

    /* renamed from: d */
    public static Object m68298d(Message message, int i11) {
        Object obj = message.obj;
        if (obj != null && (obj instanceof Object[])) {
            return ((Object[]) obj)[i11];
        }
        Locale locale = Locale.US;
        AbstractC15131a.m52857f("MessageBusUtils", "Argument arrays must be non null (" + f63056a[message.what] + ")");
        throw new IllegalArgumentException("Argument arrays must be non null");
    }

    /* renamed from: e */
    public static EnumC21234a m68299e(Message message, String str, b bVar) {
        int i11 = message.what;
        EnumC21234a[] enumC21234aArr = f63056a;
        if (i11 >= enumC21234aArr.length || i11 < 0) {
            throw new IllegalArgumentException("msg.what must be a member of BusMessageType");
        }
        EnumC21234a enumC21234a = enumC21234aArr[i11];
        int i12 = a.f63057a[bVar.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                return enumC21234a;
            }
            AbstractC15131a.m52863l(str, "handle msg %s (data = %s)", enumC21234a, message.obj);
            return enumC21234a;
        }
        Object obj = message.obj;
        if (obj == null || !obj.getClass().isArray()) {
            AbstractC15131a.m52863l(str, "handle msg %s (data = %s)", enumC21234a, message.obj);
            return enumC21234a;
        }
        AbstractC15131a.m52863l(str, "handle msg %s (data = %s)", enumC21234a, Arrays.toString((Object[]) message.obj));
        return enumC21234a;
    }

    /* renamed from: f */
    public static Map m68300f(Message message) {
        Object obj = message.obj;
        if (obj != null) {
            return (Map) obj;
        }
        Locale locale = Locale.US;
        AbstractC15131a.m52857f("MessageBusUtils", "Argument map must be non null (" + f63056a[message.what] + ")");
        throw new IllegalArgumentException("Argument map must be non null");
    }

    /* renamed from: g */
    public static Object[] m68301g(Message message, int i11) {
        Object obj = message.obj;
        if (obj != null && (obj instanceof Object[])) {
            return (Object[]) ((Object[]) obj)[i11];
        }
        Locale locale = Locale.US;
        AbstractC15131a.m52857f("MessageBusUtils", "Arguments array must be non null (" + f63056a[message.what] + ")");
        throw new IllegalArgumentException("Arguments array must be non null");
    }
}
