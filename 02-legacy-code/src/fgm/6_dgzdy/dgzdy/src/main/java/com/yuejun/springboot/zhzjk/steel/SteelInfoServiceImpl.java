package com.yuejun.springboot.zhzjk.steel;

import cn.hutool.core.lang.UUID;
import cn.hutool.json.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.zhzjk.domain.dto.*;
import com.yuejun.springboot.zhzjk.domain.po.ApiResponse;
import com.yuejun.springboot.zhzjk.domain.po.Steelplate;
import com.yuejun.springboot.zhzjk.domain.vo.SpeGroupVo;
import com.yuejun.springboot.zhzjk.domain.vo.SteelplateDeatilVo;
import com.yuejun.springboot.zhzjk.domain.vo.SteelplateVo;
import com.yuejun.springboot.zhzjk.util.Result;
import com.yuejun.springboot.zhzjk.util.httpClientUtil;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SteelInfoServiceImpl {

    List<Steelplate> Steels = new ArrayList<>();
    /**
     * 获取钢件信息
     */
    public AjaxResult getSteelInfo(QuerySteelDto dto) {
        //构建请求参数
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", UUID.randomUUID().toString());
        //时间戳
        Long timestamp = System.currentTimeMillis();
        jsonObject.put("timestamp", timestamp);
        jsonObject.put("data", dto);
        //查看请求参数
        System.out.println("获取钢件信息请求参数:" + jsonObject);
        //调用第三方接口获取数据
        //获取现库存
        String result = httpClientUtil.postJson("http://10.81.201.80:9292/com.dec.mfg.asw.wms_106.Stock", jsonObject.toString());
        try {
            ApiResponse response = JSON.parseObject(result, ApiResponse.class);
            //构建返回数据
            List<SteelplateVo> steelplateVos = new ArrayList<>();
            if (response != null) {
                System.out.println("获取钢件信息成功！！");
                if (response.getRows() != null) {
                    Steels = response.getRows();
                    int id = 1;
                    for (Steelplate steel : Steels) {
                        steel.setId(id++); //自定义钢板的id
                        SteelplateVo steelplateVo = new SteelplateVo();
                        steelplateVo.setId(steel.getId());
                        //钢板总数
                        steelplateVo.setTotal(steel.getPlateNum());
                        //钢板数据
                        steelplateVo.setPlate_no(steel.getPlateNo());//钢板编号（只有取样钢板才有值）
                        steelplateVo.setPlate_length(steel.getPlateLength()); //钢板长度
                        steelplateVo.setPlate_width(steel.getPlateWidth());//钢板宽度
                        steelplateVo.setPlate_thickness(steel.getPlateThickness());//钢板厚度
                        steelplateVo.setPlate_texture(steel.getPlateTexture());//钢板材质
                        steelplateVo.setPlate_location(steel.getPlateLocation());//钢板备注
                        //占用数量
                        steelplateVo.setOccNumber(Integer.valueOf(steel.getPlateLayer()));
                        //可用数量
                        steelplateVo.setUseNumber(steelplateVo.getTotal() - steelplateVo.getOccNumber());
                        steelplateVos.add(steelplateVo);
                    }
                    return AjaxResult.success(steelplateVos);
                }else {
                    return AjaxResult.success(null,"没有查询到该钢板信息");
                }
            } else {
                System.out.println("获取钢件信息失败！！" );
                return AjaxResult.error("获取钢件信息失败！！");
            }
        } catch (Exception e) {
            System.out.println("JSON 解析失败: " + e.getMessage());
            return AjaxResult.error("JSON 解析失败");
        }
    }

    /**
     * 获取钢件明细
     */
    public AjaxResult getSteelInfoDetails(QuerySteelDetailDto dto) {
        Integer UseNumber = dto.getUseNumber(); //可用数量
        Steelplate steelplate = Steels.get(dto.getId() - 1);
        //构建返回参数
        SteelplateDeatilVo steelplateDeatilVo = new SteelplateDeatilVo();
        //钢板数据
        steelplateDeatilVo.setZdyID(steelplate.getId());
        steelplateDeatilVo.setPlate_no(steelplate.getPlateNo());
        steelplateDeatilVo.setPlate_length(steelplate.getPlateLength());
        steelplateDeatilVo.setPlate_width(steelplate.getPlateWidth());
        steelplateDeatilVo.setPlate_thickness(steelplate.getPlateThickness());
        steelplateDeatilVo.setPlate_texture(steelplate.getPlateTexture());
        //采样数据1
        steelplateDeatilVo.setSampling_gap1(steelplate.getSamplingGap1());
        steelplateDeatilVo.setSampling_length1(steelplate.getSamplingLength1());
        steelplateDeatilVo.setSampling_width1(steelplate.getSamplingWidth1());
        steelplateDeatilVo.setSampling_position1(steelplate.getSamplingPosition1());
        //采样数据2
        steelplateDeatilVo.setSampling_gap2(steelplate.getSamplingGap2());
        steelplateDeatilVo.setSampling_length2(steelplate.getSamplingLength2());
        steelplateDeatilVo.setSampling_width2(steelplate.getSamplingWidth2());
        steelplateDeatilVo.setSampling_position2(steelplate.getSamplingPosition2());
        //file_cad文件
        steelplateDeatilVo.setFile_cad(steelplate.getFileCad());
        //可用数量和占用数量
        steelplateDeatilVo.setUseNumber(UseNumber);
        steelplateDeatilVo.setOccNumber(Integer.valueOf(steelplate.getPlateLayer()));

        return AjaxResult.success(steelplateDeatilVo);
    }

    /**
     * 占用/释放库存
     */
    public AjaxResult StockUing(UpSteelNumDto dto)  {

        //先查询库存数据，找到总量、可用数量和占用数量
        Integer UseNumber = 0;
        Integer Total = 0;
        Integer OccNumber = 0;
        //从钢板库存中获取唯一数据
        Steelplate steelplate = Steels.get(dto.getZdyID()-1);
        OccNumber = Integer.valueOf(steelplate.getPlateLayer());
        Total = steelplate.getPlateNum();
        UseNumber = Total - OccNumber;
        System.out.println("可用数量：" + UseNumber+",占用数量：" + OccNumber+",总量：" + Total);
                //判断占用还是释放
                if (dto.getPlate_Num() > 0) {//占用
                    //判断占用数量是否大于可用数量
                    if (dto.getPlate_Num() > UseNumber) {
                        return AjaxResult.error("占用数量大于可用数量");
                    }else {
                        //设置请求参数的单号，以当前请求的时间戳为单号
                        dto.setTask_no(String.valueOf(System.currentTimeMillis()));
                        String url = "http://10.81.201.80:9292/com.dec.mfg.asw.wms_106.StockUing";
                        return HttpClientPost(url, dto);
                    }
                }else {//释放
                    if ( -dto.getPlate_Num() > OccNumber) {
                        return AjaxResult.error("释放数量大于占用数量");
                    }else {
                        //设置请求参数的单号，以当前请求的时间戳为单号
                        dto.setTask_no(String.valueOf(System.currentTimeMillis()));
                        String url = "http://10.81.201.80:9292/com.dec.mfg.asw.wms_106.StockUing";
                        return HttpClientPost(url, dto);
                    }
                }
    }

    /**
     * 添加备注
     */
    public AjaxResult addSteelMemo(SteelMemoDto dto) {
        //设置请求参数的单号，以当前请求的时间戳为单号
        dto.setTask_no(String.valueOf(System.currentTimeMillis()));
        String url = "http://10.81.201.80:9292/com.dec.mfg.asw.wms_106.StockMemo";
        return HttpClientPost(url, dto);
    }

    /**
     * 获取分组列表
     */
    public AjaxResult getSpeGroup() {
        QuerySteelDto dto = new QuerySteelDto();
        //构建请求参数
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", UUID.randomUUID().toString());
        //时间戳
        Long timestamp = System.currentTimeMillis();
        jsonObject.put("timestamp", timestamp);
        jsonObject.put("data", dto);
        //查看请求参数
        System.out.println("获取分组列表请求参数:" + jsonObject);
        //调用第三方接口获取数据
        //获取现库存
        String result = httpClientUtil.postJson("http://10.81.201.80:9292/com.dec.mfg.asw.wms_106.Stock", jsonObject.toString());
        try {
            ApiResponse response = JSON.parseObject(result, ApiResponse.class);
            //封装返回数据
            if (response != null) {
                List<SpeGroupVo> speGroupList = new ArrayList<>();
                int i= 1;
                List<Steelplate> SteelPlate = response.getRows();
                for (Steelplate steelplate : SteelPlate) {
                    boolean found = false; //标记是否已存在相同材质

                    //遍历现有的speGroupList集合，看是否存在同名材质
                    for (int j = 0; j < speGroupList.size(); j++) {
                        SpeGroupVo groupVo = speGroupList.get(j);
                        if (steelplate.getPlateTexture().equals(groupVo.getPlateTexture())){
                            //找到相同材质，则将当前材质的厚度添加到该材质的厚度集合中
                            groupVo.getPlateThickness().add(steelplate.getPlateThickness());
                            found = true;
                            break;
                        }
                    }

                    //如果不存在，则创建新的SpeGroupVo对象，并添加到speGroupList集合中
                    if (!found){
                        SpeGroupVo speGroup = new SpeGroupVo();
                        speGroup.setId(i++);
                        speGroup.setPlateTexture(steelplate.getPlateTexture());
                        Set<String> Thickness = new HashSet<>();
                        Thickness.add(steelplate.getPlateThickness());
                        speGroup.setPlateThickness(Thickness);
                        speGroupList.add(speGroup);
                    }
                }
                System.out.println("获取分组列表成功");
                return AjaxResult.success(speGroupList);
            } else {
                System.out.println("获取分组列表失败");
                return AjaxResult.error("获取分组列表失败");
            }
        }
        catch (Exception e) {
            System.out.println("获取分组列表:JSON 解析失败: " + e.getMessage());
            return AjaxResult.error("获取分组列表:JSON 解析失败");
        }
    }

    /**
     * 获取钢板原材料，然后进行占用/释放
     */
    public AjaxResult findSteelAndUpdate(QuerySteelAndUpDto dto) {
        QuerySteelDto steelDto = new QuerySteelDto();
        BeanUtils.copyProperties(dto,steelDto);

        //构建请求参数
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", UUID.randomUUID().toString());
        //时间戳
        Long timestamp = System.currentTimeMillis();
        jsonObject.put("timestamp", timestamp);
        jsonObject.put("data", steelDto);

        System.out.println("获取钢板原材料请求参数:" + jsonObject);

        //调用第三方接口获取数据
        //获取现库存
        String result = httpClientUtil.postJson( ConstantAllocation.ESB_ZS + "/com.dec.mfg.asw.wms_106.Stock", jsonObject.toString());
        ApiResponse response = JSON.parseObject(result, ApiResponse.class);
        if (response.getRows() != null){
            System.out.println("获取钢板原材料成功");
            List<Steelplate> SteelPlates = response.getRows();

            if (SteelPlates.isEmpty()) {
                return AjaxResult.error("未找到符合规格条件的钢板");
            }

            Integer useNumber = 0; //可用钢板数量
            String url = ConstantAllocation.ESB_ZS +"/com.dec.mfg.asw.wms_106.StockUing";
            for (Steelplate steelplate : SteelPlates) {
                //判断是否是取样钢板
                if ( steelplate.getPlateNo() == null || steelplate.getPlateNo().isEmpty()){
                            //不是取样钢板，继续操作
                    //构建占用/释放钢板的请求参数
                    UpSteelNumDto steelNumDto = new UpSteelNumDto();
                    steelNumDto.setTask_no(String.valueOf(System.currentTimeMillis()));//单号
                    steelNumDto.setPlate_no(steelplate.getPlateNo());//钢板编号
                    steelNumDto.setPlate_length(steelplate.getPlateLength());//钢板长度
                    steelNumDto.setPlate_width(steelplate.getPlateWidth());//钢板宽度
                    steelNumDto.setPlate_thickness(steelplate.getPlateThickness());//钢板厚度
                    steelNumDto.setPlate_Num(dto.getPlate_Num());//分配钢板张数（负数表示释放张数）
                    steelNumDto.setPlate_texture(steelplate.getPlateTexture());//钢板材质

                    steelNumDto.setSampling_gap1(steelplate.getSamplingGap1());//取样口1离钢板南边的距离
                    steelNumDto.setSampling_length1(steelplate.getSamplingLength1());//取样口1长度
                    steelNumDto.setSampling_width1(steelplate.getSamplingWidth1());//取样口1宽度
                    steelNumDto.setSampling_position1(steelplate.getSamplingPosition1());//取样口1位置

                    steelNumDto.setSampling_gap2(steelplate.getSamplingGap2());//取样口2离钢板南边的距离
                    steelNumDto.setSampling_length2(steelplate.getSamplingLength2());//取样口2长度
                    steelNumDto.setSampling_width2(steelplate.getSamplingWidth2());//取样口2宽度
                    steelNumDto.setSampling_position2(steelplate.getSamplingPosition2());//取样口2位置

                    steelNumDto.setFile_cad(steelplate.getFileCad());//CAD文件

                    useNumber = steelplate.getPlateNum() - Integer.valueOf(steelplate.getPlateLayer());
                    if (dto.getPlate_Num()> 0){//执行的是占用操作
                            //判断占用数量是否超过了可用数量
                        if (dto.getPlate_Num() <= useNumber){//占用数量小于可用数量
                            //调用第三方接口，进行占用操作
                            return HttpClientPost(url, steelNumDto);
                        }
                        return AjaxResult.error("该钢板只有"+useNumber +"张,超出可下发范围");

                    }else {//执行的是释放操作
                                //判断释放数量是否超过了已占用数量
                        if (-dto.getPlate_Num() <= Integer.valueOf(steelplate.getPlateLayer())){//释放数量小于已占用数量
                            //调用第三方的接口，进行释放操作
                            return HttpClientPost(url, steelNumDto);
                        }
                        return AjaxResult.error("该钢板的已占用数量为："+Integer.valueOf(steelplate.getPlateLayer()) +"张,超出可释放范围");
                    }
                }
            }
            return AjaxResult.error("该钢板只有取样钢板");
        }else {
            return AjaxResult.error("查询库存失败");
        }
    }




    //调用第三方接口，进行操作
    public AjaxResult HttpClientPost(String url, Object dto){
        //构建请求参数
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", UUID.randomUUID().toString());
        //时间戳
        Long timestamp = System.currentTimeMillis();
        jsonObject.put("timestamp", timestamp);
        jsonObject.put("data", dto);
        System.out.println("请求参数:" + jsonObject);

        //调用第三方接口
        //创建httpclient对象
        try (CloseableHttpClient httpClient = HttpClients.createDefault()){
            HttpPost httpPost = new HttpPost(url);
            //配置请求格式
            StringEntity entity = new StringEntity(jsonObject.toString(),"UTF-8");
            //数据格式
            entity.setContentType("application/json; charset=UTF-8");
            httpPost.setEntity(entity);

            //发送请求
            try(CloseableHttpResponse response = httpClient.execute(httpPost)){
                //解析返回结果
                int statusCode = response.getStatusLine().getStatusCode();
                System.out.println("响应码为：" + statusCode);
                if (statusCode == 200) {
                    return AjaxResult.success("操作成功");
                } else {
                    String responseBody = EntityUtils.toString(response.getEntity(), "utf-8");
                    System.out.println("第三方接口返回错误内容：" + responseBody);
                    return AjaxResult.error("操作失败，状态码: " + statusCode);
                }
            }
        }catch (Exception e) {
            System.out.println("操作失败：" + e.getMessage());
            return AjaxResult.error("操作失败");
        }
    }
}

