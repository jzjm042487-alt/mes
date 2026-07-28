package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomLjhpgzwhMapper;
import com.yuejun.domain.mapper.MomHongbeiRuleMapper;
import com.yuejun.domain.mapper.MomHongbeiRuleTempMapper;
import com.yuejun.domain.service.MomHongbeiRuleDataService;
import com.yuejun.domain.service.MomHongbeiRuleService;
import com.yuejun.domain.service.MomHongbeiRuleTempService;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 李江
 * @date 2023-6-16
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomHongbeiRuleServiceImpl extends ServiceImpl<DgMomLjhpgzwhMapper, DgMomtejkglljhpgzwh> implements MomHongbeiRuleService {

}
