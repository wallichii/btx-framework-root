package top.cheesetree.btx.framework.security.constants;

import top.cheesetree.btx.framework.core.constants.BtxConsts;

/**
 * @Author: van
 * @Date: 2021/8/27 11:31
 * @Description: TODO
 */
public interface BtxSecurityConst extends BtxConsts {
    String AUTHORIZATION_KEY = "Authorization";

    String COOKIE_NAME = "BtxCookie";

    /**
     * @deprecated 拼写错误，请使用 {@link #COOKIE_NAME}
     */
    @Deprecated
    String COOIKE_NAME = COOKIE_NAME;

}
