package pc0;

import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: pc0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC20141e {
    /* renamed from: b */
    public static final int m64564b(LogRecord logRecord) {
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }
}
