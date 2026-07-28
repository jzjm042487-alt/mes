
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/dgmomglhqyhbjlkgzy/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1":"主键","QueryScheme/query-scheme-1/dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1/placeHolder":"","QueryScheme/query-scheme-1/66949638-c605-4f6c-b3e4-5ac3d699b864":"版本","QueryScheme/query-scheme-1/66949638-c605-4f6c-b3e4-5ac3d699b864/placeHolder":"","QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f":"烘机管理id","QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f/placeHolder":"","QueryScheme/query-scheme-1/eb4788b8-b3bf-4175-b8ce-bad316e610a0":"主键","QueryScheme/query-scheme-1/eb4788b8-b3bf-4175-b8ce-bad316e610a0/placeHolder":"","QueryScheme/query-scheme-1/3ef0ba06-8600-4b8c-a711-7ddf2372aff9":"烘机编号","QueryScheme/query-scheme-1/3ef0ba06-8600-4b8c-a711-7ddf2372aff9/placeHolder":"","QueryScheme/query-scheme-1/2541255c-2045-4d2b-a3ad-86002d58d233":"烘机名称","QueryScheme/query-scheme-1/2541255c-2045-4d2b-a3ad-86002d58d233/placeHolder":"","QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f":"烘机类型","QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/placeHolder":"","QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/control/enumValues/0":"常规","QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/control/enumValues/1":"核电","QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06":"库存明细id","QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06/placeHolder":"","QueryScheme/query-scheme-1/22f10d7e-7e3f-4e60-9720-59bd12fd7cdf":"主键","QueryScheme/query-scheme-1/22f10d7e-7e3f-4e60-9720-59bd12fd7cdf/placeHolder":"","QueryScheme/query-scheme-1/98d18c53-03ad-4fc4-b4f4-489a77ad6caf":"实物库存","QueryScheme/query-scheme-1/98d18c53-03ad-4fc4-b4f4-489a77ad6caf/placeHolder":"","QueryScheme/query-scheme-1/44c39542-0d0b-4acb-a0c2-d4bf59d8a639":"物料信息id","QueryScheme/query-scheme-1/44c39542-0d0b-4acb-a0c2-d4bf59d8a639/placeHolder":"","QueryScheme/query-scheme-1/94bc3cf6-b6f9-45da-b207-1418965ba4f8":"货位id","QueryScheme/query-scheme-1/94bc3cf6-b6f9-45da-b207-1418965ba4f8/placeHolder":"","QueryScheme/query-scheme-1/329bbddf-03cc-4128-94a5-e9dcca29857f":"检验编码","QueryScheme/query-scheme-1/329bbddf-03cc-4128-94a5-e9dcca29857f/placeHolder":"","QueryScheme/query-scheme-1/b994176d-d077-436d-a0e6-6c3d614fe70a":"有效期","QueryScheme/query-scheme-1/b994176d-d077-436d-a0e6-6c3d614fe70a/placeHolder":"","QueryScheme/query-scheme-1/ccbf7673-55b5-424a-9c93-4f7d77f1d9ad":"物料编码","QueryScheme/query-scheme-1/ccbf7673-55b5-424a-9c93-4f7d77f1d9ad/placeHolder":"","QueryScheme/query-scheme-1/148686ce-a71a-429a-a6f4-75c590cdc841":"物料名称","QueryScheme/query-scheme-1/148686ce-a71a-429a-a6f4-75c590cdc841/placeHolder":"","QueryScheme/query-scheme-1/fa2ae8b1-58e1-4e59-9eda-9b6414c04de9":"牌号","QueryScheme/query-scheme-1/fa2ae8b1-58e1-4e59-9eda-9b6414c04de9/placeHolder":"","QueryScheme/query-scheme-1/60ed8635-f1bf-4e93-9bc9-0597b88023f4":"规格","QueryScheme/query-scheme-1/60ed8635-f1bf-4e93-9bc9-0597b88023f4/placeHolder":"","QueryScheme/query-scheme-1/4a5f1b93-6772-4306-ac7e-383152643e1e":"单位","QueryScheme/query-scheme-1/4a5f1b93-6772-4306-ac7e-383152643e1e/placeHolder":"","QueryScheme/query-scheme-1/a951d5ff-6079-4e57-9504-17ee2fd32fd7":"货位","QueryScheme/query-scheme-1/a951d5ff-6079-4e57-9504-17ee2fd32fd7/placeHolder":"","QueryScheme/query-scheme-1/18e44939-d69e-4449-a5d1-9e7d057e8893":"开始烘焙时间","QueryScheme/query-scheme-1/18e44939-d69e-4449-a5d1-9e7d057e8893/placeHolder":"","QueryScheme/query-scheme-1/3bb82c5f-e9aa-4af2-9a25-3e092064f8a9":"完成烘焙时间","QueryScheme/query-scheme-1/3bb82c5f-e9aa-4af2-9a25-3e092064f8a9/placeHolder":"","QueryScheme/query-scheme-1/02389d4e-4915-4460-89e2-92b2c44064fc":"实际最低温度","QueryScheme/query-scheme-1/02389d4e-4915-4460-89e2-92b2c44064fc/placeHolder":"","QueryScheme/query-scheme-1/0bd4ba71-9403-4225-8e63-38f4b8b3ba3d":"实际最高温度","QueryScheme/query-scheme-1/0bd4ba71-9403-4225-8e63-38f4b8b3ba3d/placeHolder":"","QueryScheme/query-scheme-1/5be90a23-8796-461c-a0e6-95598f1d8229":"达到温度时间","QueryScheme/query-scheme-1/5be90a23-8796-461c-a0e6-95598f1d8229/placeHolder":"","QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38":"操作人","QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38/placeHolder":"","QueryScheme/query-scheme-1/1e847470-5d44-45f2-ae11-6b182a7ac77b":"ID","QueryScheme/query-scheme-1/1e847470-5d44-45f2-ae11-6b182a7ac77b/placeHolder":"","QueryScheme/query-scheme-1/9ee3d91d-0a00-417b-8c5d-417e541d4df8":"编号","QueryScheme/query-scheme-1/9ee3d91d-0a00-417b-8c5d-417e541d4df8/placeHolder":"","QueryScheme/query-scheme-1/5b829ce0-5a03-401c-af68-2d7e88e5ffae":"名称","QueryScheme/query-scheme-1/5b829ce0-5a03-401c-af68-2d7e88e5ffae/placeHolder":"","QueryScheme/query-scheme-1/9b7d73e4-9e82-4c96-928e-354ee82b518e":"数据新增和更新的人和时间","QueryScheme/query-scheme-1/9b7d73e4-9e82-4c96-928e-354ee82b518e/placeHolder":"","QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521/placeHolder":"","QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521/control/enumValues/true":"true","QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521/control/enumValues/false":"false","QueryScheme/query-scheme-1/6b44afb3-4f0d-4c95-aee6-bf2f913a8348":"移库任务主表Id","QueryScheme/query-scheme-1/6b44afb3-4f0d-4c95-aee6-bf2f913a8348/placeHolder":"","QueryScheme/query-scheme-1/acfe5874-6d43-4456-a4ba-0940fcff4f78":"主键","QueryScheme/query-scheme-1/acfe5874-6d43-4456-a4ba-0940fcff4f78/placeHolder":"","QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286":"执行状态 (0: 未开始 1：执行中 2：已完成）","QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/placeHolder":"","QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/control/enumValues/0":"未开始","QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/control/enumValues/1":"执行中","QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/control/enumValues/2":"已完成","QueryScheme/query-scheme-1/e91e6d10-4d3f-402c-bbaa-fd619d2397dc":"移库时间","QueryScheme/query-scheme-1/e91e6d10-4d3f-402c-bbaa-fd619d2397dc/placeHolder":"","QueryScheme/query-scheme-1/7a8b77d3-0204-44d1-9b11-95995559bbd3":"任务时间","QueryScheme/query-scheme-1/7a8b77d3-0204-44d1-9b11-95995559bbd3/placeHolder":"","QueryScheme/query-scheme-1/6515b128-2285-4fbc-9d58-6d8ad4663fff":"申请人","QueryScheme/query-scheme-1/6515b128-2285-4fbc-9d58-6d8ad4663fff/placeHolder":"","QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238":"生成方式 (0: 手动生成 1：自动生成）","QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238/placeHolder":"","QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238/control/enumValues/0":"手动生成","QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238/control/enumValues/1":"自动生成","QueryScheme/query-scheme-1/bcc0ecb1-3955-4b52-bd91-dcf962840307":"任务编号","QueryScheme/query-scheme-1/bcc0ecb1-3955-4b52-bd91-dcf962840307/placeHolder":"","QueryScheme/query-scheme-1/075d9be0-3608-4b77-9901-45cc65ba5db5":"作业仓库","QueryScheme/query-scheme-1/075d9be0-3608-4b77-9901-45cc65ba5db5/placeHolder":"","QueryScheme/query-scheme-1/54a57387-fa0b-4d32-b68e-25190ef80122":"烘焙时间","QueryScheme/query-scheme-1/54a57387-fa0b-4d32-b68e-25190ef80122/placeHolder":"","QueryScheme/query-scheme-1/46dcfe96-8886-4b20-b7f1-cb80ae648bbc":"烘焙温度","QueryScheme/query-scheme-1/46dcfe96-8886-4b20-b7f1-cb80ae648bbc/placeHolder":"","QueryScheme/query-scheme-1/cf9a3475-73ff-445f-81c1-e711a04507ba":"总烘焙量","QueryScheme/query-scheme-1/cf9a3475-73ff-445f-81c1-e711a04507ba/placeHolder":"","QueryScheme/query-scheme-1/8051bc83-b343-4461-ab9d-f01f8af8c5b3":"待烘焙量","QueryScheme/query-scheme-1/8051bc83-b343-4461-ab9d-f01f8af8c5b3/placeHolder":"","QueryScheme/query-scheme-1/8f8d5859-64ce-49c5-952e-db3e75cd4f27":"烘焙明细","QueryScheme/query-scheme-1/8f8d5859-64ce-49c5-952e-db3e75cd4f27/placeHolder":"","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d":"烘焙状态（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/placeHolder":"","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/0":"待烘焙","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/1":"烘焙中","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/2":"停炉中","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/3":"保温中","QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/4":"已结束","QueryScheme/query-scheme-1/f665732b-f667-4b5f-b8c0-b61cfef1852d":"烘焙开始时间（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/f665732b-f667-4b5f-b8c0-b61cfef1852d/placeHolder":"","QueryScheme/query-scheme-1/a17aa565-471b-44ee-9459-f2ba11e9b176":"烘焙结束时间（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/a17aa565-471b-44ee-9459-f2ba11e9b176/placeHolder":"","QueryScheme/query-scheme-1/5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd":"保温开始时间（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd/placeHolder":"","QueryScheme/query-scheme-1/7977ac46-df02-480d-92f1-2d7f0421b996":"最大保温时间（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/7977ac46-df02-480d-92f1-2d7f0421b996/placeHolder":"","QueryScheme/query-scheme-1/09009124-fbca-4130-b904-fff55fe49476":"最大装炉量（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/09009124-fbca-4130-b904-fff55fe49476/placeHolder":"","QueryScheme/query-scheme-1/39c43cd9-d9fc-4f00-9282-4b6a28a9868e":"实际装炉量（郭老板，烘焙执行app用）","QueryScheme/query-scheme-1/39c43cd9-d9fc-4f00-9282-4b6a28a9868e/placeHolder":"","QueryScheme/query-scheme-1/ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7":"数据区分（列表过滤用-----正常烘焙）","QueryScheme/query-scheme-1/ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"烘焙记录卡郭老板用","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","id_dc2ec69a_55sw":"主键","version_66949638_iajm":"版本","momHJGLId_1a02c1b9_zruz":"烘机管理id","momHJGLId_MomHJGLId_ID_eb4788b8_23ce":"主键","momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79":"烘机编号","momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb":"烘机名称","momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44":"烘机类型","GridField/momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44/enumData/0":"常规","GridField/momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44/enumData/1":"核电","momInventoryId_794967ec_wtlf":"库存明细id","momInventoryId_MomInventoryId_ID_22f10d7e_spst":"主键","momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz":"实物库存","momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm":"物料信息id","momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5":"货位id","momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna":"检验编码","momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k":"有效期","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf":"物料编码","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh":"物料名称","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li":"牌号","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f":"规格","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l":"单位","momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r":"货位","momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81":"开始烘焙时间","momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk":"完成烘焙时间","momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h":"实际最低温度","momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux":"实际最高温度","momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm":"达到温度时间","momEmployeeId_6f2af5fd_jkld":"操作人","momEmployeeId_MomEmployeeId_ID_1e847470_bwac":"ID","momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3":"编号","momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia":"名称","momCreateEdit_9b7d73e4_2xcs":"数据新增和更新的人和时间","momDataState_05b9b511_s22g":"数据状态(0:有效，1:无效)","GridField/momDataState_05b9b511_s22g/formatter/trueText":"是","GridField/momDataState_05b9b511_s22g/formatter/falseText":"否","momMigrationTaskId_6b44afb3_h4zh":"移库任务主表Id","momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb":"主键","momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i":"执行状态 (0: 未开始 1：执行中 2：已完成）","GridField/momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i/enumData/0":"未开始","GridField/momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i/enumData/1":"执行中","GridField/momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i/enumData/2":"已完成","momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i":"移库时间","momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy":"任务时间","momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2":"申请人","momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627":"生成方式 (0: 手动生成 1：自动生成）","GridField/momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627/enumData/0":"手动生成","GridField/momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627/enumData/1":"自动生成","momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t":"任务编号","momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq":"作业仓库","momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r":"烘焙时间","momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg":"烘焙温度","momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh":"总烘焙量","momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad":"待烘焙量","momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo":"烘焙明细","momBakingStatus_a66717e1_6khh":"烘焙状态（郭老板，烘焙执行app用）","GridField/momBakingStatus_a66717e1_6khh/enumData/0":"待烘焙","GridField/momBakingStatus_a66717e1_6khh/enumData/1":"烘焙中","GridField/momBakingStatus_a66717e1_6khh/enumData/2":"停炉中","GridField/momBakingStatus_a66717e1_6khh/enumData/3":"保温中","GridField/momBakingStatus_a66717e1_6khh/enumData/4":"已结束","momBakingStartTime_f665732b_7pvm":"烘焙开始时间（郭老板，烘焙执行app用）","momBakingEndTime_a17aa565_bqtu":"烘焙结束时间（郭老板，烘焙执行app用）","momBWStartTime_5b2f7a2d_zve0":"保温开始时间（郭老板，烘焙执行app用）","momMaxBWTime_7977ac46_golj":"最大保温时间（郭老板，烘焙执行app用）","momMaxFurnacesNum_09009124_wq7m":"最大装炉量（郭老板，烘焙执行app用）","momActualFurnacesNum_39c43cd9_isu3":"实际装炉量（郭老板，烘焙执行app用）","momType_ad7d6a3e_i78x":"数据区分（列表过滤用-----正常烘焙）"}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyhbjlkgzy/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
