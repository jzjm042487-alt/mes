package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRoute;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-19 10:47
 */
public interface DgMomFgmProcessRouteService extends IService<DgMomFgmProcessRoute> {


    void toGenerateProcessRoute(String cj,String drawing);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers(String drawing111);

    void addFileNumberToProcessRoute(String id, String filenames);

    void addFileNumberToProcessRoute111(String id, String filenames);
    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers1(String drawing111);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers2();

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers3(String drawing111);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers4();

    void toGenerateProcessRouteMX(String ssbjguid,String drawing);

    List<DgMomFgmProcessRoute> findProcessRouteInfo(String sql);

    void updateFileNumbers(DgMomFgmProcessRoute dgMomFgmProcessRoute);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers5(String ssbjguid);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers103(DgMomFgmComponent momFgmComponent);

    List<DgMomFgmProcessRoute> findZdyGyLck(String ssbjguid, String drawing);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers222(String sql);

    void toGenerateProcessRouteMX103(String ssbjguid,String drawing);

    void clGs1(String cj,String drawing);

    void clGs2(String cj,String drawing);

    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers37(String drawing111);

    void clLsGs(String cj, String o);

    void updateMomqualitypoint();
}
