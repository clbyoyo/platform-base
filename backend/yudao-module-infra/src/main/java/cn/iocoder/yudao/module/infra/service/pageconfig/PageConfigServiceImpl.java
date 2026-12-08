package cn.iocoder.yudao.module.infra.service.pageconfig;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.LoginPageConfigVO;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.PageConfigRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.pageconfig.vo.PlatformStyleConfigVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.config.ConfigDO;
import cn.iocoder.yudao.module.infra.dal.mysql.config.ConfigMapper;
import cn.iocoder.yudao.module.infra.enums.config.ConfigTypeEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * 页面配置 Service 实现类
 *
 * 配置数据以 JSON 形式存放在 infra_config 参数表中（该表已标注 @TenantIgnore，天然忽略租户），
 * 复用系统自带的参数配置能力，无需新建业务表。
 * 由于配置 JSON（含图片 URL）可能超过参数配置 VO 的 500 字符校验，这里直接通过 Mapper 读写 DO。
 */
@Service
@Slf4j
@Validated
public class PageConfigServiceImpl implements PageConfigService {

    /** 登录页配置键 */
    public static final String KEY_LOGIN = "page.login.config";
    /** 平台样式配置键 */
    public static final String KEY_PLATFORM = "page.platform.config";

    @Resource
    private ConfigMapper configMapper;

    @Override
    public PageConfigRespVO getPageConfig() {
        PageConfigRespVO resp = new PageConfigRespVO();
        resp.setLogin(getLoginConfig());
        resp.setPlatform(getPlatformConfig());
        return resp;
    }

    @Override
    public LoginPageConfigVO getLoginConfig() {
        String value = getConfigValue(KEY_LOGIN);
        LoginPageConfigVO config = StrUtil.isEmpty(value)
                ? null : JsonUtils.parseObject(value, LoginPageConfigVO.class);
        return config != null ? config : defaultLoginConfig();
    }

    @Override
    public PlatformStyleConfigVO getPlatformConfig() {
        String value = getConfigValue(KEY_PLATFORM);
        PlatformStyleConfigVO config = StrUtil.isEmpty(value)
                ? null : JsonUtils.parseObject(value, PlatformStyleConfigVO.class);
        return config != null ? config : defaultPlatformConfig();
    }

    @Override
    public void saveLoginConfig(LoginPageConfigVO config) {
        saveConfig(KEY_LOGIN, "登录页面配置", JsonUtils.toJsonString(config));
    }

    @Override
    public void savePlatformConfig(PlatformStyleConfigVO config) {
        saveConfig(KEY_PLATFORM, "平台样式配置", JsonUtils.toJsonString(config));
    }

    // ==================== 内部方法 ====================

    private String getConfigValue(String key) {
        ConfigDO config = configMapper.selectByKey(key);
        return config != null ? config.getValue() : null;
    }

    private void saveConfig(String key, String name, String value) {
        ConfigDO exist = configMapper.selectByKey(key);
        if (exist == null) {
            ConfigDO config = new ConfigDO();
            config.setCategory("page");
            config.setName(name);
            config.setConfigKey(key);
            config.setValue(value);
            config.setType(ConfigTypeEnum.SYSTEM.getType());
            config.setVisible(true);
            config.setRemark("页面配置管理自动生成");
            configMapper.insert(config);
        } else {
            ConfigDO config = new ConfigDO();
            config.setId(exist.getId());
            config.setValue(value);
            configMapper.updateById(config);
        }
    }

    private LoginPageConfigVO defaultLoginConfig() {
        LoginPageConfigVO config = new LoginPageConfigVO();
        config.setLoginMode("plugin");
        config.setTitle("芋道管理系统");
        config.setShowBrand(false);
        config.setShowIcp(false);
        config.setStyle("default");
        config.setThemeColor("#1e88e5");
        return config;
    }

    private PlatformStyleConfigVO defaultPlatformConfig() {
        PlatformStyleConfigVO config = new PlatformStyleConfigVO();
        config.setTitle("芋道管理系统");
        config.setColorScheme("light");
        config.setPrimaryColor("#409eff");
        return config;
    }
}
