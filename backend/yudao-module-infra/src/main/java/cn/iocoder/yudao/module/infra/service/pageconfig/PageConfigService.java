package cn.iocoder.yudao.module.infra.service.pageconfig;

import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.LoginPageConfigVO;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.PageConfigRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.PlatformStyleConfigVO;

/**
 * 页面配置 Service
 *
 * 配置数据以 JSON 形式存放在 infra_config 参数表中（租户忽略），
 * 复用系统自带的参数配置能力，无需新建业务表。
 */
public interface PageConfigService {

    /**
     * 获取全部页面配置（登录页 + 平台样式）
     */
    PageConfigRespVO getPageConfig();

    /**
     * 只获取登录页配置（匿名可读）
     */
    LoginPageConfigVO getLoginConfig();

    /**
     * 只获取平台样式配置（匿名可读）
     */
    PlatformStyleConfigVO getPlatformConfig();

    /**
     * 保存登录页配置
     */
    void saveLoginConfig(LoginPageConfigVO config);

    /**
     * 保存平台样式配置
     */
    void savePlatformConfig(PlatformStyleConfigVO config);
}
