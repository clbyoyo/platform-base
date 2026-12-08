package cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登录页面配置
 */
@Data
@Schema(description = "管理后台 - 登录页面配置")
public class LoginPageConfigVO {

    @Schema(description = "登录方式：plugin 插件 / web 自定义网页", example = "plugin")
    private String loginMode;

    @Schema(description = "自定义登录网页地址")
    private String loginUrl;

    @Schema(description = "登录标题", example = "YT数据决策系统")
    private String title;

    @Schema(description = "是否显示品牌信息")
    private Boolean showBrand;

    @Schema(description = "是否显示备案信息")
    private Boolean showIcp;

    @Schema(description = "登录风格：default / blue", example = "blue")
    private String style;

    @Schema(description = "登录 Logo 地址")
    private String logoUrl;

    @Schema(description = "登录主题色", example = "#1e88e5")
    private String themeColor;

    @Schema(description = "登录背景图片地址")
    private String backgroundUrl;
}
