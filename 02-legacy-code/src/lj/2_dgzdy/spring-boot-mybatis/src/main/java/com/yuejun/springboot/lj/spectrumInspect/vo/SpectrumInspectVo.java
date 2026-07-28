package com.yuejun.springboot.lj.spectrumInspect.vo;

import com.yuejun.springboot.lj.spectrumInspect.entity.SpectrumInspect;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/2/19$
 * @see
 */
@Data
public class SpectrumInspectVo {
    private List<SpectrumInspect> inspects;
}
