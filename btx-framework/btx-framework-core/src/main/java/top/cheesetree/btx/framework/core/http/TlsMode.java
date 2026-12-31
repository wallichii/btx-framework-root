package top.cheesetree.btx.framework.core.http;

/**
 * TLS 证书信任模式，用于在“可信 TLS（标准证书校验）”与“不可信 TLS（自签名/内部 CA，跳过校验）”之间逐请求选择。
 *
 * @author van
 */
public enum TlsMode {
    /**
     * 校验服务端证书（默认，用于可信/公网证书）。
     */
    VERIFY,
    /**
     * 跳过服务端证书校验（信任所有证书，用于自签名/内部不可信证书）。
     */
    INSECURE
}