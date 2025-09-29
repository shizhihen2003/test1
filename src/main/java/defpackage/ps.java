package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.sql.Clob;
import java.sql.SQLException;

/* loaded from: classes.dex */
public class ps implements zf1 {
    public static final ps a = new ps();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws SQLException, IOException {
        try {
            if (obj == null) {
                ev0Var.z();
                return;
            }
            Reader characterStream = ((Clob) obj).getCharacterStream();
            StringBuilder sb = new StringBuilder();
            try {
                char[] cArr = new char[2048];
                while (true) {
                    int i2 = characterStream.read(cArr, 0, 2048);
                    if (i2 < 0) {
                        String string = sb.toString();
                        characterStream.close();
                        ev0Var.y(string);
                        return;
                    }
                    sb.append(cArr, 0, i2);
                }
            } catch (Exception e) {
                throw new ou0("read string from reader error", e);
            }
        } catch (SQLException e2) {
            throw new IOException("write clob error", e2);
        }
    }
}
