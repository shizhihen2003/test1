package com.facebook.react.common.mapbuffer;

import defpackage.jt0;
import defpackage.jz0;
import defpackage.k90;
import defpackage.l90;
import java.util.List;

/* loaded from: classes.dex */
public interface MapBuffer extends Iterable<Entry>, jz0 {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final jt0 KEY_RANGE = new jt0(0, 65535);

        private Companion() {
        }

        public final jt0 getKEY_RANGE$ReactAndroid_release() {
            return KEY_RANGE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataType {
        private static final /* synthetic */ k90 $ENTRIES;
        private static final /* synthetic */ DataType[] $VALUES;
        public static final DataType BOOL = new DataType("BOOL", 0);
        public static final DataType INT = new DataType("INT", 1);
        public static final DataType DOUBLE = new DataType("DOUBLE", 2);
        public static final DataType STRING = new DataType("STRING", 3);
        public static final DataType MAP = new DataType("MAP", 4);

        private static final /* synthetic */ DataType[] $values() {
            return new DataType[]{BOOL, INT, DOUBLE, STRING, MAP};
        }

        static {
            DataType[] dataTypeArr$values = $values();
            $VALUES = dataTypeArr$values;
            $ENTRIES = l90.a(dataTypeArr$values);
        }

        private DataType(String str, int i) {
        }

        public static k90 getEntries() {
            return $ENTRIES;
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }
    }

    public interface Entry {
        boolean getBooleanValue();

        double getDoubleValue();

        int getIntValue();

        int getKey();

        MapBuffer getMapBufferValue();

        String getStringValue();

        DataType getType();
    }

    boolean contains(int i);

    Entry entryAt(int i);

    boolean getBoolean(int i);

    int getCount();

    double getDouble(int i);

    int getInt(int i);

    int getKeyOffset(int i);

    MapBuffer getMapBuffer(int i);

    List<MapBuffer> getMapBufferList(int i);

    String getString(int i);

    DataType getType(int i);
}
