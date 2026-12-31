package top.cheesetree.btx.framework.cache.redis;

import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.lang.Nullable;
import top.cheesetree.btx.framework.core.constants.BtxConsts;

/**
 * @Author: van
 * @Date: 2021/9/22 10:37
 * @Description: TODO
 */
public class BtxKeyStringRedisSerializer implements RedisSerializer<String> {
    private String keyprefix;

    public BtxKeyStringRedisSerializer(String keyprefix) {
        this.keyprefix = keyprefix;
    }

    /*
     * (non-Javadoc)
     * @see org.springframework.data.redis.serializer.RedisSerializer#deserialize(byte[])
     */
    @Override
    public String deserialize(@Nullable byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        String key = new String(bytes, BtxConsts.DEF_ENCODE);
        // 仅去除起始处的字面量前缀，避免把前缀当正则且误删中间子串
        if (keyprefix != null && !keyprefix.isEmpty() && key.startsWith(keyprefix)) {
            return key.substring(keyprefix.length());
        }
        return key;
    }

    /*
     * (non-Javadoc)
     * @see org.springframework.data.redis.serializer.RedisSerializer#serialize(java.lang.Object)
     */
    @Override
    public byte[] serialize(@Nullable String string) {
        return (string == null ? null :
                (keyprefix + string).getBytes(BtxConsts.DEF_ENCODE));
    }
}
