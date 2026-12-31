package top.cheesetree.btx.framework.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @Author: van
 * @Date: 2022/1/6 16:01
 * @Description: TODO
 */
@ConfigurationProperties("btx.web")
@Data
public class BtxWebProperties {
    private String dateformat = "yyyy-MM-dd HH:mm:ss";
    private boolean writedateusedateformat = true;
    /**
     * 是否设置 fastjson2 全局驼峰命名策略（进程级副作用）。默认 true 以保持历史行为；
     * 置 false 可避免对全局 JSONFactory 的修改。
     */
    private boolean globalCamelCaseNaming = true;
}
