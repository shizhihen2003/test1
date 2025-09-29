package cn.leancloud.ops;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class NumericOperation extends BaseOperation {
    public NumericOperation(String str, String str2, Object obj) {
        super(str, str2, obj, false);
        if (!(getValue() instanceof Number)) {
            throw new IllegalArgumentException("Value is not number!");
        }
    }

    public static Number addNumbers(Number number, Number number2) {
        return ((number instanceof Double) || (number2 instanceof Double)) ? Double.valueOf(number.doubleValue() + number2.doubleValue()) : ((number instanceof Float) || (number2 instanceof Float)) ? Float.valueOf(number.floatValue() + number2.floatValue()) : ((number instanceof Long) || (number2 instanceof Long)) ? Long.valueOf(number.longValue() + number2.longValue()) : Integer.valueOf(number.intValue() + number2.intValue());
    }

    public static Long calculateLongs(Number number, Number number2, char c) {
        Long lValueOf = Long.valueOf(number.longValue());
        Long lValueOf2 = Long.valueOf(number2.longValue());
        if (c == 'A') {
            return Long.valueOf(lValueOf2.longValue() & lValueOf.longValue());
        }
        if (c == 'O') {
            return Long.valueOf(lValueOf2.longValue() | lValueOf.longValue());
        }
        if (c != 'X') {
            return 0L;
        }
        return Long.valueOf(lValueOf2.longValue() ^ lValueOf.longValue());
    }

    public static Number subNumbers(Number number, Number number2) {
        return ((number instanceof Double) || (number2 instanceof Double)) ? Double.valueOf(number.doubleValue() - number2.doubleValue()) : ((number instanceof Float) || (number2 instanceof Float)) ? Float.valueOf(number.floatValue() - number2.floatValue()) : ((number instanceof Long) || (number2 instanceof Long)) ? Long.valueOf(number.longValue() - number2.longValue()) : Integer.valueOf(number.intValue() - number2.intValue());
    }

    @Override // cn.leancloud.ops.BaseOperation, cn.leancloud.ops.ObjectFieldOperation
    public Object apply(Object obj) {
        Number number;
        if (obj == null) {
            number = 0;
        } else {
            if (!(obj instanceof Number)) {
                BaseOperation.LOGGER.w("cannot apply AddOperation on non number attribute. targetValueType=" + obj.getClass().getSimpleName());
                return obj;
            }
            number = (Number) obj;
        }
        if (this instanceof DecrementOperation) {
            return subNumbers(number, (Number) this.value);
        }
        if (this instanceof IncrementOperation) {
            return addNumbers(number, (Number) this.value);
        }
        if (this instanceof BitXOROperation) {
            return calculateLongs(number, (Number) this.value, 'X');
        }
        if (this instanceof BitAndOperation) {
            return calculateLongs(number, (Number) this.value, 'A');
        }
        if (this instanceof BitOrOperation) {
            return calculateLongs(number, (Number) this.value, 'O');
        }
        return 0;
    }

    @Override // cn.leancloud.ops.BaseOperation, cn.leancloud.ops.ObjectFieldOperation
    public Map<String, Object> encode() {
        HashMap map = new HashMap();
        map.put("__op", getOperation());
        if ((this instanceof IncrementOperation) || (this instanceof DecrementOperation)) {
            map.put("amount", getValue());
        } else {
            map.put("value", getValue());
        }
        HashMap map2 = new HashMap();
        map2.put(getField(), map);
        return map2;
    }

    @Override // cn.leancloud.ops.BaseOperation
    public ObjectFieldOperation mergeWithPrevious(ObjectFieldOperation objectFieldOperation) {
        if ((objectFieldOperation instanceof SetOperation) || (objectFieldOperation instanceof DeleteOperation)) {
            return objectFieldOperation;
        }
        if (objectFieldOperation instanceof NumericOperation) {
            return new CompoundOperation(this.field, objectFieldOperation, this);
        }
        if (objectFieldOperation instanceof CompoundOperation) {
            return ((CompoundOperation) objectFieldOperation).mergeWithPrevious(this);
        }
        reportIllegalOperations(this, objectFieldOperation);
        return NullOperation.gInstance;
    }
}
