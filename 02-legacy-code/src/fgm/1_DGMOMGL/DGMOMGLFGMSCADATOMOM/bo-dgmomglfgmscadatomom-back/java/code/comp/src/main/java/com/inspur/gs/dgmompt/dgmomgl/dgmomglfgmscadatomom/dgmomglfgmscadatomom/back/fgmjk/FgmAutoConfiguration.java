package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccountsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccountsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.OrderFgm.OrderFgmService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.OrderFgm.OrderFgmServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.ThirdParty.ThirdPartyService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.ThirdParty.ThirdPartyServiceImp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.layoutApprove.LayoutApproveService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.layoutApprove.LayoutApproveServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class FgmAutoConfiguration {
    @Bean
    public RESTEndpoint myFgmDgMomApiRestEndPoint() {
        OrderFgmService testService = new OrderFgmServiceImpl();
        ThirdPartyService thirdPartyService = new ThirdPartyServiceImp();
        DispatchOrderSettleAccountsService dispatchOrderSettleAccountsService = new DispatchOrderSettleAccountsServiceImpl();
        LayoutApproveService layoutApproveService = new LayoutApproveServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/mom", testService,thirdPartyService,dispatchOrderSettleAccountsService,layoutApproveService);
    }


}
