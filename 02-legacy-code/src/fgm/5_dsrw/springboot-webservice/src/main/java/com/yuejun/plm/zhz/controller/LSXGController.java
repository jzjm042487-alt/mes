package com.yuejun.plm.zhz.controller;

import com.alibaba.fastjson2.JSONObject;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgyPlus;
import com.yuejun.plm.zhz.domain.dto.GYLGDto;
import com.yuejun.plm.zhz.domain.dto.LJQDLsxgDto;
import com.yuejun.plm.zhz.service.IGYLXlsxgService;
import com.yuejun.plm.zhz.service.ILjqdLsxgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @date:2025/11/25
 * @author:zhz
 */

@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class LSXGController {

    @Autowired
    private ILjqdLsxgService clqdLsxgService;

    @Autowired
    private IGYLXlsxgService gylxLsxgService;

    /**
     * 接收零件清单临改表数据
     */
    @PostMapping(value = "/receiveLjqdLsxgData")
    public JSONObject receiveLjqdData(@RequestBody LJQDLsxgDto LJQDLsxgdto) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "数据接收成功");
        jsonobject.put("code", 200);
        try {
            if (LJQDLsxgdto == null || LJQDLsxgdto.getData() == null) {
                throw new RuntimeException("请求参数为空");
            }
            clqdLsxgService.receiveLjqdLsxgData(LJQDLsxgdto);
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }

    /**
     * 接收工艺路线临时修改数据
     */
    @PostMapping(value = "/receiveGyLGData")
    public JSONObject receiveGyData(@RequestBody GYLGDto gylgdto) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "数据接收成功");
        jsonobject.put("code", 200);
        try {
            if (gylgdto == null || gylgdto.getData() == null) {
                throw new RuntimeException("请求参数为空");
            }
            gylxLsxgService.receiveGyLGData(gylgdto);
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }

}
