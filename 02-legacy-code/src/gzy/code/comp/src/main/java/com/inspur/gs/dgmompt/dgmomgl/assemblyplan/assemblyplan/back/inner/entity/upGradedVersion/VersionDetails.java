package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import lombok.Data;

/**
 * 版本详情
 *
 * @author guozy
 * @date 2025年04月02日 15:44
 */
@Data
public class VersionDetails {
    /**
     * 零件id
     */
    private String componentId;
    /**
     * 版本
     */
    private String version;
    /**
     * 所属部件guid
     */
    private String ssbjguid;
}
