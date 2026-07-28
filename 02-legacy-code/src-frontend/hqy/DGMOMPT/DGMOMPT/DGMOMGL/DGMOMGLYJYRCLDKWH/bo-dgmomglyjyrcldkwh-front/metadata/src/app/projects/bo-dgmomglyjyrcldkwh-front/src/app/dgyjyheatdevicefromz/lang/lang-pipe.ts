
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromz/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-add":"新增","button-view":"查看","button-approve":"提交审批","button-cancel-approve":"取消提交审批","button-delete":"删除","QueryScheme/query-scheme-1/cef0aab1-70e4-4612-b3bc-21957887545d":"安装位置","QueryScheme/query-scheme-1/cef0aab1-70e4-4612-b3bc-21957887545d/placeHolder":"","QueryScheme/query-scheme-1/3cfa60bc-7329-4366-9078-ff46fea43535":"工作中心","QueryScheme/query-scheme-1/3cfa60bc-7329-4366-9078-ff46fea43535/placeHolder":"","momInstallationSitePlace_cef0aab1_53r3":"安装位置","momLationSiteJob_3cfa60bc_7xmr":"工作中心","momEquipment_fce0a42a_fhg7":"炉型","GridField/momEquipment_fce0a42a_fhg7/enumData/0":"正火","GridField/momEquipment_fce0a42a_fhg7/enumData/1":"淬火","GridField/momEquipment_fce0a42a_fhg7/enumData/2":"回火","GridField/momEquipment_fce0a42a_fhg7/enumData/3":"退火","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c":"主键","QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c/placeHolder":"","QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee":"版本","QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee/placeHolder":"","QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c":"设备编号","QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c/placeHolder":"","QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2":"设备名称","QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2/placeHolder":"","QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a":"规格型号","QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a/placeHolder":"","QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd":"类型编号","QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd/placeHolder":"","QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17":"类型名称","QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17/placeHolder":"","QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1":"设备主次","QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1/placeHolder":"","QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94":"功能位置","QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94/placeHolder":"","QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b":"安装地点","QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b/placeHolder":"","QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc":"所属车间","QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc/placeHolder":"","QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4":"主键","QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4/placeHolder":"","QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e":"工厂名称","QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e/placeHolder":"","QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1":"分管部门","QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1/placeHolder":"","QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d":"供货商","QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d/placeHolder":"","QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d":"生产日期","QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d/placeHolder":"","QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e":"设备状态","QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e/placeHolder":"","QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc":"数据当前操作状态","QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc/placeHolder":"","QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30":"备用字段2","QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30/placeHolder":"","QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426":"备用字段3","QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426/placeHolder":"","QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb":"备用字段4","QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb/placeHolder":"","QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c":"备用字段5","QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c/placeHolder":"","QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b":"备用字段6","QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b/placeHolder":"","QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e":"备用字段7","QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e/placeHolder":"","QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4":"备用字段8","QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4/placeHolder":"","QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816":"备用字段9","QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816/placeHolder":"","QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8":"备用字段10","QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8/placeHolder":"","QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b/placeHolder":"","QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f/placeHolder":"","QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c":"所属车间组织","QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c/placeHolder":"","QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181":"ID","QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181/placeHolder":"","QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0":"编号","QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0/placeHolder":"","QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98":"名称","QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98/placeHolder":"","QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c":"父节点字段","QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c/placeHolder":"","QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa":"顺序号","QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa/placeHolder":"","QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d":"级数","QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d/placeHolder":"","QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f":"是否明细","QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/placeHolder":"","QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/true":"true","QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/false":"false","QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64":"逻辑删除","QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/placeHolder":"","QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/true":"true","QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/false":"false","QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256":"设备更新人","QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256/placeHolder":"","QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5":"关联产线管理","QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5/placeHolder":"","QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693":"主键","QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693/placeHolder":"","QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e":"产线名称","QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e/placeHolder":"","QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748":"启用状态","QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/placeHolder":"","QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/0":"启用","QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/1":"禁用","QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf":"炉型","QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/placeHolder":"","QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/0":"正火","QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/1":"淬火","QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/2":"回火","QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/3":"退火","QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f":"设备尺寸","QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f/placeHolder":"","QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd":"热处理长度","QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd/placeHolder":"","QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2":"热处理高度","QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2/placeHolder":"","QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e":"热处理宽度","QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e/placeHolder":"","QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46":"最大可承重","QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理设备","page-header-toolbar":"","button-edit":"编辑","page-main":"","data-grid-component-ref":"","modalcontainer_8082":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momBy10_4aeb19b1_e3oa":"炉型","momEnableStatus_7f5a0041_8hj7":"启用状态","GridField/momEnableStatus_7f5a0041_8hj7/enumData/0":"启用","GridField/momEnableStatus_7f5a0041_8hj7/enumData/1":"禁用","momEquipmentName_14b39f0e_lv9k":"设备名称","momEquipmentNumber_7de89932_1ev1":"设备编号","momEquipmentSize_31218955_lw30":"设备尺寸","momMaxiWeighing_97ba8190_1pvu":"最大可承重","momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824":"班组名称","momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i":"工作中心名称","momHeatLength_8c35a4e8_w8uu":"热处理长度","momHeatHeight_b7979d0b_n0lk":"热处理高度","momHeatWidth_9a0f74b0_7vz7":"热处理宽度","momRemarks_4bd74698_z8f5":"备注","modalcontainer_8082_dgyjyheatdevicefromt_button-add":"新增","modalcontainer_8082_dgyjyheatdevicefromt_button-edit":"编辑","modalcontainer_8082_dgyjyheatdevicefromt_button-approve":"提交审批","modalcontainer_8082_dgyjyheatdevicefromt_button-cancel-approve":"取消提交审批","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipment_b0af8dfa_86bo/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_74fe379e_papf":"安装位置","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momInstallationSitePlace_74fe379e_papf/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_e98f0990_xb5w":"工作中心","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momLationSiteJob_e98f0990_xb5w/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momEquipment_b0af8dfa_86bo":"炉型","modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/0":"正火","modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/1":"淬火","modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/2":"回火","modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/3":"退火","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momEquipmentSize_a3453a22_5vln/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momEquipmentSize_a3453a22_5vln/dialogTitle":"","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momBy10_654e9973_fylp/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_root-component":"","modalcontainer_8082_dgyjyheatdevicefromt_root-layout":"","modalcontainer_8082_dgyjyheatdevicefromt_page-header":"","modalcontainer_8082_dgyjyheatdevicefromt_header-nav":"","modalcontainer_8082_dgyjyheatdevicefromt_header-title-container":"","modalcontainer_8082_dgyjyheatdevicefromt_page-header-title":"","modalcontainer_8082_dgyjyheatdevicefromt_title":"热处理设备维护","modalcontainer_8082_dgyjyheatdevicefromt_page-header-toolbar":"","modalcontainer_8082_dgyjyheatdevicefromt_button-save":"保存","modalcontainer_8082_dgyjyheatdevicefromt_button-cancel":"取消","modalcontainer_8082_dgyjyheatdevicefromt_main-container":"","modalcontainer_8082_dgyjyheatdevicefromt_like-card-container":"","modalcontainer_8082_dgyjyheatdevicefromt_basic-form-component-ref":"","modalcontainer_8082_dgyjyheatdevicefromt_basic-form-component":"","modalcontainer_8082_dgyjyheatdevicefromt_basic-form-section":"","modalcontainer_8082_dgyjyheatdevicefromt_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_8082_dgyjyheatdevicefromt_Section/basic-form-section/subTitle":"","modalcontainer_8082_dgyjyheatdevicefromt_basic-form-layout":"","modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentNumber_b5dcc878_ajv3":"设备编号","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentName_92359b1f_hqez":"设备名称","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentName_92359b1f_hqez/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momBy10_654e9973_fylp":"炉型","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/dialogTitle":"","modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentSize_a3453a22_5vln":"炉型尺寸","modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentSize_a3453a22_5vln/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4":"工作中心","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/dialogTitle":"","modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla":"安装位置","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/dialogTitle":"","modalcontainer_8082_dgyjyheatdevicefromt_momHeatLength_03b6c777_o2ru":"热处理长度","modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatLength_03b6c777_o2ru/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momHeatHeight_5e30170b_jn5f":"热处理高度","modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatHeight_5e30170b_jn5f/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momHeatWidth_4b0c944d_pcl3":"热处理宽度","modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatWidth_4b0c944d_pcl3/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momMaxiWeighing_8ceb0ab2_xfas":"最大可承重","modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momMaxiWeighing_8ceb0ab2_xfas/placeHolder":"","modalcontainer_8082_dgyjyheatdevicefromt_momRemarks_1d5e26d8_t62p":"备注","modalcontainer_8082_dgyjyheatdevicefromt_MultiTextBox/momRemarks_1d5e26d8_t62p/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjyheatdevicefromz/" + langCode + ".json";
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
