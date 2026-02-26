package p315j$.time.chrono;

import com.alibaba.wireless.security.SecExceptionCode;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.LocalDate;
import p315j$.time.LocalTime;
import p315j$.time.ZoneId;
import p315j$.time.ZoneOffset;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.ChronoField;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.chrono.B */
/* loaded from: classes2.dex */
public final class C16912B implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* renamed from: a */
    public byte f49421a;

    /* renamed from: b */
    public Object f49422b;

    public C16912B() {
    }

    public C16912B(byte b11, Object obj) {
        this.f49421a = b11;
        this.f49422b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b11 = this.f49421a;
        Object obj = this.f49422b;
        objectOutput.writeByte(b11);
        switch (b11) {
            case 1:
                objectOutput.writeUTF(((AbstractC16918a) obj).getId());
                return;
            case 2:
                C16922e c16922e = (C16922e) obj;
                objectOutput.writeObject(c16922e.f49435a);
                objectOutput.writeObject(c16922e.f49436b);
                return;
            case 3:
                C16926i c16926i = (C16926i) obj;
                objectOutput.writeObject(c16926i.f49444a);
                objectOutput.writeObject(c16926i.f49445b);
                objectOutput.writeObject(c16926i.f49446c);
                return;
            case 4:
                C16938u c16938u = (C16938u) obj;
                c16938u.getClass();
                objectOutput.writeInt(AbstractC17008p.m56234a(c16938u, ChronoField.YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16938u, ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16938u, ChronoField.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((C16939v) obj).f49475a);
                return;
            case 6:
                C16932o c16932o = (C16932o) obj;
                objectOutput.writeObject(c16932o.f49459a);
                objectOutput.writeInt(AbstractC17008p.m56234a(c16932o, ChronoField.YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16932o, ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16932o, ChronoField.DAY_OF_MONTH));
                return;
            case 7:
                C16943z c16943z = (C16943z) obj;
                c16943z.getClass();
                objectOutput.writeInt(AbstractC17008p.m56234a(c16943z, ChronoField.YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16943z, ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16943z, ChronoField.DAY_OF_MONTH));
                return;
            case 8:
                C16916F c16916f = (C16916F) obj;
                c16916f.getClass();
                objectOutput.writeInt(AbstractC17008p.m56234a(c16916f, ChronoField.YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16916f, ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC17008p.m56234a(c16916f, ChronoField.DAY_OF_MONTH));
                return;
            case 9:
                C16923f c16923f = (C16923f) obj;
                objectOutput.writeUTF(c16923f.f49438a.getId());
                objectOutput.writeInt(c16923f.f49439b);
                objectOutput.writeInt(c16923f.f49440c);
                objectOutput.writeInt(c16923f.f49441d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objM55942Y;
        byte b11 = objectInput.readByte();
        this.f49421a = b11;
        switch (b11) {
            case 1:
                ConcurrentHashMap concurrentHashMap = AbstractC16918a.f49431a;
                objM55942Y = AbstractC16906a.m55942Y(objectInput.readUTF());
                break;
            case 2:
                objM55942Y = ((ChronoLocalDate) objectInput.readObject()).mo56007C((LocalTime) objectInput.readObject());
                break;
            case 3:
                objM55942Y = ((ChronoLocalDateTime) objectInput.readObject()).mo56042x((ZoneOffset) objectInput.readObject()).mo56078u((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = C16938u.f49469d;
                int i11 = objectInput.readInt();
                byte b12 = objectInput.readByte();
                byte b13 = objectInput.readByte();
                C16936s.f49467c.getClass();
                objM55942Y = new C16938u(LocalDate.m56006of(i11, b12, b13));
                break;
            case 5:
                C16939v c16939v = C16939v.f49473d;
                objM55942Y = C16939v.m56133l(objectInput.readByte());
                break;
            case 6:
                C16930m c16930m = (C16930m) objectInput.readObject();
                int i12 = objectInput.readInt();
                byte b14 = objectInput.readByte();
                byte b15 = objectInput.readByte();
                c16930m.getClass();
                objM55942Y = new C16932o(c16930m, i12, b14, b15);
                break;
            case 7:
                int i13 = objectInput.readInt();
                byte b16 = objectInput.readByte();
                byte b17 = objectInput.readByte();
                C16941x.f49479c.getClass();
                objM55942Y = new C16943z(LocalDate.m56006of(i13 + SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_SYMBOL_NOT_FOUND, b16, b17));
                break;
            case 8:
                int i14 = objectInput.readInt();
                byte b18 = objectInput.readByte();
                byte b19 = objectInput.readByte();
                C16914D.f49424c.getClass();
                objM55942Y = new C16916F(LocalDate.m56006of(i14 - 543, b18, b19));
                break;
            case 9:
                int i15 = C16923f.f49437e;
                objM55942Y = new C16923f(AbstractC16906a.m55942Y(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f49422b = objM55942Y;
    }

    private Object readResolve() {
        return this.f49422b;
    }
}
