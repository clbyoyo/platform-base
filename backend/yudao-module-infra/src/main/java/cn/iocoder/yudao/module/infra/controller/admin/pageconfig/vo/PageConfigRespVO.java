package cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 页面配置聚合响应
 */
@Data
@Schema(description = "管理后台 - 页面配置聚合响应")
public class PageConfigRespVO {

    @Schema(description = "登录页面配置")
    private LoginPageConfigVO login;

    @Schema(description = "平台样式配置")
    private PlatformStyleConfigVO platform;
}
