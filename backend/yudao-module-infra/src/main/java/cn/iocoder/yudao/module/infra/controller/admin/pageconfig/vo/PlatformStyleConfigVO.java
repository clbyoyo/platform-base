package cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 平台样式配置
 */
@Data
@Schema(description = "管理后台 - 平台样式配置")
public class PlatformStyleConfigVO {

    @Schema(description = "平台标题", example = "YT数据决策系统")
    private String title;

    @Schema(description = "平台 Logo 地址")
    private String logoUrl;

    @Schema(description = "配色方案：light 浅色 / dark 深色 / custom 自定义", example = "dark")
    private String colorScheme;

    @Schema(description = "自定义主色", example = "#409eff")
    private String primaryColor;
}
