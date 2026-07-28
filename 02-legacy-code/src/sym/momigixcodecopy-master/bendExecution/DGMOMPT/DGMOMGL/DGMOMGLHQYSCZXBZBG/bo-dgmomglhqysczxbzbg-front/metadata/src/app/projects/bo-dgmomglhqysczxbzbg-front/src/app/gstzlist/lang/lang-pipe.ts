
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/gstzlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/2a69b20d-3aba-4bd1-aab6-cbf601ff466f":"主键","QueryScheme/query-scheme-1/2a69b20d-3aba-4bd1-aab6-cbf601ff466f/placeHolder":"","QueryScheme/query-scheme-1/b7969caf-5906-4e27-a766-c785aa6e4ca6":"版本","QueryScheme/query-scheme-1/b7969caf-5906-4e27-a766-c785aa6e4ca6/placeHolder":"","QueryScheme/query-scheme-1/a224968b-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/a224968b-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/a224968b-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/a224968b-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/a224968b-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/a224968b-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/a224968b-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/a224968b-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2/placeHolder":"","QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2/control/enumValues/true":"true","QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2/control/enumValues/false":"false","QueryScheme/query-scheme-1/3aa22b5b-f042-4db2-968f-10269976497f":"派工单Id","QueryScheme/query-scheme-1/3aa22b5b-f042-4db2-968f-10269976497f/placeHolder":"","QueryScheme/query-scheme-1/591525cc-3faf-41b5-8240-7a866e631d69":"主键","QueryScheme/query-scheme-1/591525cc-3faf-41b5-8240-7a866e631d69/placeHolder":"","QueryScheme/query-scheme-1/97d71b78-d16b-4e6c-bf7e-76829c38b1cd":"零件订单分批ID","QueryScheme/query-scheme-1/97d71b78-d16b-4e6c-bf7e-76829c38b1cd/placeHolder":"","QueryScheme/query-scheme-1/178470e4-90ab-45c4-b73d-4ec8e325caae":"部件订单ID","QueryScheme/query-scheme-1/178470e4-90ab-45c4-b73d-4ec8e325caae/placeHolder":"","QueryScheme/query-scheme-1/ad7f7176-9514-424b-b528-dd9a2c4d2409":"物料ID","QueryScheme/query-scheme-1/ad7f7176-9514-424b-b528-dd9a2c4d2409/placeHolder":"","QueryScheme/query-scheme-1/16f7a357-9b89-40d0-b40c-a1dce8baffe6":"零件清单ID","QueryScheme/query-scheme-1/16f7a357-9b89-40d0-b40c-a1dce8baffe6/placeHolder":"","QueryScheme/query-scheme-1/10655bf8-68ea-4b5e-b36e-37816267da6f":"工艺路线明细ID","QueryScheme/query-scheme-1/10655bf8-68ea-4b5e-b36e-37816267da6f/placeHolder":"","QueryScheme/query-scheme-1/a6e362fd-d6f3-4201-ae21-3b837391f33f":"焊接任务ID","QueryScheme/query-scheme-1/a6e362fd-d6f3-4201-ae21-3b837391f33f/placeHolder":"","QueryScheme/query-scheme-1/e9437e84-9ad5-45eb-a0b2-5707e3e06cb8":"批次号","QueryScheme/query-scheme-1/e9437e84-9ad5-45eb-a0b2-5707e3e06cb8/placeHolder":"","QueryScheme/query-scheme-1/67c3981d-39e2-4314-81df-cf7c26dec5dd":"计划数量","QueryScheme/query-scheme-1/67c3981d-39e2-4314-81df-cf7c26dec5dd/placeHolder":"","QueryScheme/query-scheme-1/4db781fc-ceb2-4e3d-be89-eb9c667a0117":"已报数量","QueryScheme/query-scheme-1/4db781fc-ceb2-4e3d-be89-eb9c667a0117/placeHolder":"","QueryScheme/query-scheme-1/7442756d-8b45-4179-9123-04aca0ac4f8e":"报废数量","QueryScheme/query-scheme-1/7442756d-8b45-4179-9123-04aca0ac4f8e/placeHolder":"","QueryScheme/query-scheme-1/ad0e85d3-99e0-4e2f-af79-bbe237e206e0":"工号","QueryScheme/query-scheme-1/ad0e85d3-99e0-4e2f-af79-bbe237e206e0/placeHolder":"","QueryScheme/query-scheme-1/63d339cf-c75c-4dee-8de9-feb75d58dd83":"部件图号","QueryScheme/query-scheme-1/63d339cf-c75c-4dee-8de9-feb75d58dd83/placeHolder":"","QueryScheme/query-scheme-1/98dcb29b-6284-4d3d-abf7-cf037af4cb8d":"部件名称","QueryScheme/query-scheme-1/98dcb29b-6284-4d3d-abf7-cf037af4cb8d/placeHolder":"","QueryScheme/query-scheme-1/128c886c-1ef6-48c6-8646-a019560093b5":"零件图号","QueryScheme/query-scheme-1/128c886c-1ef6-48c6-8646-a019560093b5/placeHolder":"","QueryScheme/query-scheme-1/78a2fa82-96a9-4263-8756-2e7d23be8bc5":"零件名称","QueryScheme/query-scheme-1/78a2fa82-96a9-4263-8756-2e7d23be8bc5/placeHolder":"","QueryScheme/query-scheme-1/eed4238b-c3ec-48f6-9337-92ae2305de1d":"工序名称","QueryScheme/query-scheme-1/eed4238b-c3ec-48f6-9337-92ae2305de1d/placeHolder":"","QueryScheme/query-scheme-1/2596915c-06ce-4f41-a161-b72172dff4ed":"工序内容","QueryScheme/query-scheme-1/2596915c-06ce-4f41-a161-b72172dff4ed/placeHolder":"","QueryScheme/query-scheme-1/549133d3-e739-4e2a-b771-dfe09aaa821d":"工序编码","QueryScheme/query-scheme-1/549133d3-e739-4e2a-b771-dfe09aaa821d/placeHolder":"","QueryScheme/query-scheme-1/e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb":"工序序号","QueryScheme/query-scheme-1/e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb/placeHolder":"","QueryScheme/query-scheme-1/6ace948d-252e-4fd9-92f7-16bc87c233df":"单件工时(分钟)","QueryScheme/query-scheme-1/6ace948d-252e-4fd9-92f7-16bc87c233df/placeHolder":"","QueryScheme/query-scheme-1/bd7c670b-77de-4bc7-8441-30642494f1ae":"准结工时(分钟)","QueryScheme/query-scheme-1/bd7c670b-77de-4bc7-8441-30642494f1ae/placeHolder":"","QueryScheme/query-scheme-1/909bec01-4516-4399-9322-4f1a04b8cb0f":"合计工时(分钟)","QueryScheme/query-scheme-1/909bec01-4516-4399-9322-4f1a04b8cb0f/placeHolder":"","QueryScheme/query-scheme-1/9cfbe670-7e00-4c17-a173-90e25e4c146d":"计划开始时间","QueryScheme/query-scheme-1/9cfbe670-7e00-4c17-a173-90e25e4c146d/placeHolder":"","QueryScheme/query-scheme-1/b62a7f0d-e467-4771-a4e3-a2221882d56e":"计划结束时间","QueryScheme/query-scheme-1/b62a7f0d-e467-4771-a4e3-a2221882d56e/placeHolder":"","QueryScheme/query-scheme-1/f25fb2fb-27ea-46a9-84ba-2408afbeb030":"原始工时","QueryScheme/query-scheme-1/f25fb2fb-27ea-46a9-84ba-2408afbeb030/placeHolder":"","QueryScheme/query-scheme-1/d64dff96-7ed2-4dc4-9910-9d6c0683c5f0":"调整工时","QueryScheme/query-scheme-1/d64dff96-7ed2-4dc4-9910-9d6c0683c5f0/placeHolder":"","QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9":"审核状态","QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/placeHolder":"","QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/0":"未审核","QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/1":"审核通过","QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/2":"驳回","QueryScheme/query-scheme-1/76ec2074-48e7-45c9-80d5-cffc42cb66e9":"审核人","QueryScheme/query-scheme-1/76ec2074-48e7-45c9-80d5-cffc42cb66e9/placeHolder":"","QueryScheme/query-scheme-1/d1d4ee53-cabc-4e1a-ae4d-babce215dec0":"ID","QueryScheme/query-scheme-1/d1d4ee53-cabc-4e1a-ae4d-babce215dec0/placeHolder":"","QueryScheme/query-scheme-1/e5488b0a-69b5-410d-b070-f460b6cf0c7c":"编号","QueryScheme/query-scheme-1/e5488b0a-69b5-410d-b070-f460b6cf0c7c/placeHolder":"","QueryScheme/query-scheme-1/d3deeec7-8223-45a4-a93c-bc50206d97ab":"名称","QueryScheme/query-scheme-1/d3deeec7-8223-45a4-a93c-bc50206d97ab/placeHolder":"","QueryScheme/query-scheme-1/ad5d78e3-de74-48af-9d45-8d56b6a12e75":"审核时间","QueryScheme/query-scheme-1/ad5d78e3-de74-48af-9d45-8d56b6a12e75/placeHolder":"","QueryScheme/query-scheme-1/3c91fd35-5dd0-4fdd-82bd-46048a488156":"调整人","QueryScheme/query-scheme-1/3c91fd35-5dd0-4fdd-82bd-46048a488156/placeHolder":"","QueryScheme/query-scheme-1/6cf1b78b-965d-49d0-b458-2525506414fb":"ID","QueryScheme/query-scheme-1/6cf1b78b-965d-49d0-b458-2525506414fb/placeHolder":"","QueryScheme/query-scheme-1/ee92e061-b30b-4afa-af9d-3ecfe05ce627":"编号","QueryScheme/query-scheme-1/ee92e061-b30b-4afa-af9d-3ecfe05ce627/placeHolder":"","QueryScheme/query-scheme-1/100b6506-24ef-45cd-8b0a-e2c9a8378d2f":"名称","QueryScheme/query-scheme-1/100b6506-24ef-45cd-8b0a-e2c9a8378d2f/placeHolder":"","QueryScheme/query-scheme-1/7e6d52ae-9b37-46f4-82c2-d813b43842e2":"调整时间","QueryScheme/query-scheme-1/7e6d52ae-9b37-46f4-82c2-d813b43842e2/placeHolder":"","QueryScheme/query-scheme-1/30939dac-57f9-4ed8-8361-437fbcaa760f":"流程号","QueryScheme/query-scheme-1/30939dac-57f9-4ed8-8361-437fbcaa760f/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工时调整列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","toolBarItem-dur7":"修改","button-delete":"删除","page-main":"","modalcontainer_2173":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momDispatcherOrderId_MomDispatcherOrderId_jobNumber_ad0e85d3_ph0r":"工号","momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_63d339cf_1shb":"部件图号","momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_128c886c_hcg9":"零件图号","momCodeNumber_30939dac_glor":"流程号","momDispatcherOrderId_MomDispatcherOrderId_processName_eed4238b_vvov":"工序名称","momDispatcherOrderId_MomDispatcherOrderId_processNo_549133d3_82ay":"工序编码","momOriginalWorkHours_f25fb2fb_1o56":"原始工时","momActualHour_d64dff96_3qqb":"调整工时","momAuditStatus_6e16b968_e7af":"审核状态","GridField/momAuditStatus_6e16b968_e7af/enumData/0":"未审核","GridField/momAuditStatus_6e16b968_e7af/enumData/1":"审核通过","GridField/momAuditStatus_6e16b968_e7af/enumData/2":"驳回","momAdjuster_MomAdjuster_Name_100b6506_c6mc":"调整人","momAdjustTime_7e6d52ae_w8xe":"调整时间","momAuditUser_MomAuditUser_Name_d3deeec7_b152":"审核人","momAuditTime_ad5d78e3_civa":"审核时间","modalcontainer_2173_gstzwh_query-scheme-container-ii9e":"","modalcontainer_2173_gstzwh_Section/query-scheme-container-ii9e/mainTitle":"","modalcontainer_2173_gstzwh_Section/query-scheme-container-ii9e/subTitle":"","modalcontainer_2173_gstzwh_query-scheme-ii9e":"默认筛选方案","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/875a0fda-074b-4ade-afcf-3882825a386f":"工号","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/d8b46e3b-0f31-4e6e-8205-a84bf534fda1":"部件图号","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/3b683989-3012-4b8f-bfd7-c2a58ebea042":"流程号","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/0d619d23-fe77-4f55-bc80-2f7aa6f050af":"工序编码","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ii9e/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder":"","modalcontainer_2173_gstzwh_momActualHour_c88e7e27_4jbi":"调整工时","modalcontainer_2173_gstzwh_GridField/momActualHour_c88e7e27_4jbi/editor/momActualHour_c88e7e27_zqw7":"调整工时","modalcontainer_2173_gstzwh_GridField/momActualHour_c88e7e27_4jbi/editor/NumberSpinner/momActualHour_c88e7e27_zqw7/placeHolder":"","modalcontainer_2173_gstzwh_root-component":"","modalcontainer_2173_gstzwh_root-layout":"","modalcontainer_2173_gstzwh_query-scheme-container-ykat":"","modalcontainer_2173_gstzwh_Section/query-scheme-container-ykat/mainTitle":"","modalcontainer_2173_gstzwh_Section/query-scheme-container-ykat/subTitle":"","modalcontainer_2173_gstzwh_query-scheme-ykat":"默认筛选方案","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/filterText":"筛选","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f":"工号","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1":"部件图号","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af":"工序编码","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042":"流程号","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder":"","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63":"工序名称","modalcontainer_2173_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63/placeHolder":"","modalcontainer_2173_gstzwh_page-header":"","modalcontainer_2173_gstzwh_header-nav":"","modalcontainer_2173_gstzwh_header-title-container":"","modalcontainer_2173_gstzwh_page-header-title":"","modalcontainer_2173_gstzwh_title":"工时调整维护","modalcontainer_2173_gstzwh_page-header-toolbar":"","modalcontainer_2173_gstzwh_button-add":"新增","modalcontainer_2173_gstzwh_button-edit":"编辑","modalcontainer_2173_gstzwh_button-save":"保存","modalcontainer_2173_gstzwh_button-cancel":"取消","modalcontainer_2173_gstzwh_button-delete":"删除","modalcontainer_2173_gstzwh_page-main":"","modalcontainer_2173_gstzwh_data-grid-component-ref":"","modalcontainer_2173_gstzwh_data-grid-component":"","modalcontainer_2173_gstzwh_data-grid-section":"","modalcontainer_2173_gstzwh_Section/data-grid-section/mainTitle":"","modalcontainer_2173_gstzwh_Section/data-grid-section/subTitle":"","modalcontainer_2173_gstzwh_dataGrid":"","modalcontainer_2173_gstzwh_DataGrid/dataGrid/lineNumberTitle":"","modalcontainer_2173_gstzwh_DataGrid/dataGrid/OperateEditButton":"编辑","modalcontainer_2173_gstzwh_DataGrid/dataGrid/OperateDeleteButton":"删除","modalcontainer_2173_gstzwh_DataGrid/dataGrid/OperateColumn":"操作","modalcontainer_2173_gstzwh_jobNumber_875a0fda_q4lc":"工号","modalcontainer_2173_gstzwh_GridField/jobNumber_875a0fda_q4lc/editor/jobNumber_875a0fda_py5z":"工号","modalcontainer_2173_gstzwh_GridField/jobNumber_875a0fda_q4lc/editor/TextBox/jobNumber_875a0fda_py5z/placeHolder":"","modalcontainer_2173_gstzwh_partsDrawingNumber_d8b46e3b_qmeu":"部件图号","modalcontainer_2173_gstzwh_GridField/partsDrawingNumber_d8b46e3b_qmeu/editor/partsDrawingNumber_d8b46e3b_9nu9":"部件图号","modalcontainer_2173_gstzwh_GridField/partsDrawingNumber_d8b46e3b_qmeu/editor/TextBox/partsDrawingNumber_d8b46e3b_9nu9/placeHolder":"","modalcontainer_2173_gstzwh_componentDrawingNumber_df733ad2_tc2n":"零件图号","modalcontainer_2173_gstzwh_GridField/componentDrawingNumber_df733ad2_tc2n/editor/componentDrawingNumber_df733ad2_ebqt":"零件图号","modalcontainer_2173_gstzwh_GridField/componentDrawingNumber_df733ad2_tc2n/editor/TextBox/componentDrawingNumber_df733ad2_ebqt/placeHolder":"","modalcontainer_2173_gstzwh_momCodeNumber_3b683989_0gcd":"流程号","modalcontainer_2173_gstzwh_GridField/momCodeNumber_3b683989_0gcd/editor/momCodeNumber_3b683989_fl3k":"流程号","modalcontainer_2173_gstzwh_GridField/momCodeNumber_3b683989_0gcd/editor/TextBox/momCodeNumber_3b683989_fl3k/placeHolder":"","modalcontainer_2173_gstzwh_processNo_0d619d23_pcu7":"工序编码","modalcontainer_2173_gstzwh_GridField/processNo_0d619d23_pcu7/editor/processNo_0d619d23_itty":"工序编码","modalcontainer_2173_gstzwh_GridField/processNo_0d619d23_pcu7/editor/TextBox/processNo_0d619d23_itty/placeHolder":"","modalcontainer_2173_gstzwh_processName_0c73fd36_zzyw":"工序名称","modalcontainer_2173_gstzwh_GridField/processName_0c73fd36_zzyw/editor/processName_0c73fd36_ge90":"工序名称","modalcontainer_2173_gstzwh_GridField/processName_0c73fd36_zzyw/editor/TextBox/processName_0c73fd36_ge90/placeHolder":"","modalcontainer_2173_gstzwh_baseTotalManHour_7491b9bf_j26j":"原工时（min）","modalcontainer_2173_gstzwh_GridField/baseTotalManHour_7491b9bf_j26j/editor/baseTotalManHour_7491b9bf_benc":"原工时（min）","modalcontainer_2173_gstzwh_GridField/baseTotalManHour_7491b9bf_j26j/editor/NumberSpinner/baseTotalManHour_7491b9bf_benc/placeHolder":"","modalcontainer_2173_gstzwh_momActualHour_c88e7e27_g51i":"调整工时(min)","modalcontainer_2173_gstzwh_GridField/momActualHour_c88e7e27_g51i/editor/momActualHour_c88e7e27_rnxo":"调整工时(min)","modalcontainer_2173_gstzwh_GridField/momActualHour_c88e7e27_g51i/editor/NumberSpinner/momActualHour_c88e7e27_rnxo/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gstzlist/" + langCode + ".json";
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
