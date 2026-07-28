package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomglljplgl;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

/**
 * @author LJ
 * @date 2023/8/23$
 * @see
 */

@Configuration(value = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl", proxyBeanMethods = false)
public class BeanConfigurationDis {
    @Bean("37fb19b3-1518-4775-9ae3-beb6185d4b1a")
    //此处为通用构件的元数据id
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public QueryDischargeResult getGoodToOrd() {
        return new QueryDischargeResult();
    }

    @Bean("0ee338ad-f0d4-4c33-9645-df062fd346c1")
    //此处为通用构件的元数据id
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public GetDischargeResult getGoodToOrder() {
        return new GetDischargeResult();
    }

    @Bean("4e8a8e13-490e-498d-9528-df8e0a204dca")
    //此处为通用构件的元数据id
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public SyncSettlementDetail syncSettlementDetails() {
        return new SyncSettlementDetail();
    }
}
