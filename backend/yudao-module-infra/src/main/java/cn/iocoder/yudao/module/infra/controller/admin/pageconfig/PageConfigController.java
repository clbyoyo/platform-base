package cn.iocoder.yudao.module.infra.controller.admin.pageconfig;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.LoginPageConfigVO;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.PageConfigRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.PlatformStyleConfigVO;
import cn.iocoder.yudao.module.infra.service.pageconfig.PageConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 页面配置（登录页 / 平台样式）")
@RestController
@RequestMapping("/infra/page-config")
@Validated
public class PageConfigController {

    @Resource
    private PageConfigService pageConfigService;

    // ========== 管理端：需登录 + 权限 ==========

    @GetMapping("/get")
    @Operation(summary = "获取全部页面配置")
    @PreAuthorize("@ss.hasPermission('infra:page-config:query')")
    public CommonResult<PageConfigRespVO> getPageConfig() {
        return success(pageConfigService.getPageConfig());
    }

    @PutMapping("/login")
    @Operation(summary = "保存登录页配置")
    @PreAuthorize("@ss.hasPermission('infra:page-config:update')")
    public CommonResult<Boolean> saveLoginConfig(@Valid @RequestBody LoginPageConfigVO config) {
        pageConfigService.saveLoginConfig(config);
        return success(true);
    }

    @PutMapping("/platform")
    @Operation(summary = "保存平台样式配置")
    @PreAuthorize("@ss.hasPermission('infra:page-config:update')")
    public CommonResult<Boolean> savePlatformConfig(@Valid @RequestBody PlatformStyleConfigVO config) {
        pageConfigService.savePlatformConfig(config);
        return success(true);
    }

    // ========== 公开端：登录页未登录时读取，故放行 ==========

    @GetMapping("/public/login")
    @Operation(summary = "获取登录页配置（公开）")
    @PermitAll
    @TenantIgnore
    public CommonResult<LoginPageConfigVO> getPublicLoginConfig() {
        return success(pageConfigService.getLoginConfig());
    }

    @GetMapping("/public/platform")
    @Operation(summary = "获取平台样式配置（公开）")
    @PermitAll
    @TenantIgnore
    public CommonResult<PlatformStyleConfigVO> getPublicPlatformConfig() {
        return success(pageConfigService.getPlatformConfig());
    }
}
