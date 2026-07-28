package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.AssemblyPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.AssemblyPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AutomaticWelding.AutomaticWeldingFgmService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AutomaticWelding.AutomaticWeldingFgmServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom.BomService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom.BomServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccountsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccountsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.ExtensionPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.ExtensionPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan103.ExtensionPlanService103;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan103.ExtensionPlanServiceImpl103;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.FixedWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.FixedWeldingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding2.FixedWelding2Service;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding2.FixedWelding2ServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.GxGsPz.GxGsPzService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.GxGsPz.GxGsPzServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.OrderFgm.OrderFgmService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.OrderFgm.OrderFgmServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106.PLGlService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106.PLGlServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.PartSchedulingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.PartSchedulingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan.RollingPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan.RollingPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo.SteelInfoService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo.SteelInfoServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan.StockPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan.StockPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ThirdParty.ThirdPartyService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ThirdParty.ThirdPartyServiceImp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApproveService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApproveServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo.UserInfoService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo.UserInfoServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WallThickness.WallThicknessService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WallThickness.WallThicknessServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.WeldingTaskWTService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.WeldingTaskWTServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice.SyncDataService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.webservice.SyncDataServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.sap.SapService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.sap.SapServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import io.iec.edp.caf.runtime.function.spi.manager.FuncFilterHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.ArrayList;
import java.util.List;

@Configuration(proxyBeanMethods = false)
public class FgmAutoConfiguration {
    private static final Logger log = LoggerFactory.getLogger(FgmAutoConfiguration.class);

    @Bean
    public RESTEndpoint myFgmDgMomApiRestEndPoint() {

        OrderFgmService testService = new OrderFgmServiceImpl();
        ThirdPartyService thirdPartyService = new ThirdPartyServiceImp();
        DispatchOrderSettleAccountsService dispatchOrderSettleAccountsService = new DispatchOrderSettleAccountsServiceImpl();
        LayoutApproveService layoutApproveService = new LayoutApproveServiceImpl();
        FixedWeldingService fixedWeldingService = new FixedWeldingServiceImpl();
        AssemblyPlanService assemblyPlanService = new AssemblyPlanServiceImpl();
        ExtensionPlanService extensionPlanService = new ExtensionPlanServiceImpl();
        PartSchedulingService partSchedulingService = new PartSchedulingServiceImpl();
        AutomaticWeldingFgmService automaticWeldingFgmService = new AutomaticWeldingFgmServiceImpl();
        StockPlanService stockPlanService = new StockPlanServiceImpl();
        RollingPlanService rollingPlanService = new RollingPlanServiceImpl();
        FixedWelding2Service fixedWelding2Service = new FixedWelding2ServiceImpl();
        SapService sapService = new SapServiceImpl();
        ExtensionPlanService103 extensionplanservice103  = new ExtensionPlanServiceImpl103();
        WallThicknessService wallthicknessservice = new WallThicknessServiceImpl();
        BomService bomservice = new BomServiceImpl();
        PLGlService pLGlService = new PLGlServiceImpl();
        GxGsPzService gxGsPzService = new GxGsPzServiceImpl();
        UserInfoService userInfoService = new UserInfoServiceImpl();
        SteelInfoService steelInfoService = new SteelInfoServiceImpl();
        SyncDataService syncDataService = new SyncDataServiceImpl();

        WeldingTaskWTService weldingTaskWTService  = new WeldingTaskWTServiceImpl();


        //=====================================================================


        List<Object> services = new ArrayList<>();
        services.add(testService);
        services.add(thirdPartyService);
        services.add(dispatchOrderSettleAccountsService);
        services.add(layoutApproveService);
        services.add(fixedWeldingService);
        services.add(assemblyPlanService);
        services.add(extensionPlanService);
        services.add(partSchedulingService);
        services.add(automaticWeldingFgmService);
        services.add(stockPlanService);
        services.add(rollingPlanService);
        services.add(fixedWelding2Service);
        services.add(sapService);
        services.add(extensionplanservice103);
        services.add(wallthicknessservice);
        services.add(bomservice);
        services.add(pLGlService);
        services.add(gxGsPzService);
        services.add(userInfoService);
        services.add(steelInfoService);
        services.add(syncDataService);
        services.add(weldingTaskWTService);


        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/mom", services.toArray());
    }

    @Bean()
    public FuncFilterHolder yourFilterHolder(){
        return new YourFilterHolder();
    }


}
