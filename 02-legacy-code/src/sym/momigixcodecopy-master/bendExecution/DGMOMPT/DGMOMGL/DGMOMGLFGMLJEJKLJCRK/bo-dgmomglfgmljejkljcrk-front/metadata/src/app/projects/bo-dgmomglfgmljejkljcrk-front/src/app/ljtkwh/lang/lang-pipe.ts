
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljtkwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","momHandledBy_MomHandledBy_Name_1ac4d904_vj4f":"申请人","TextBox/momHandledBy_MomHandledBy_Name_1ac4d904_vj4f/placeHolder":"","TextBox/momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si/placeHolder":"","momPartList_MomPartList_CompCode_577789c0_eclo":"零件编码","GridField/momPartList_MomPartList_CompCode_577789c0_eclo/editor/momPartList_MomPartList_CompCode_577789c0_q3he":"零件编码","GridField/momPartList_MomPartList_CompCode_577789c0_eclo/editor/TextBox/momPartList_MomPartList_CompCode_577789c0_q3he/placeHolder":"","momPartList_MomPartList_PlmGuige_a1bf688a_c7rg":"PLM零件规格","GridField/momPartList_MomPartList_PlmGuige_a1bf688a_c7rg/editor/momPartList_MomPartList_PlmGuige_a1bf688a_75xo":"PLM零件规格","GridField/momPartList_MomPartList_PlmGuige_a1bf688a_c7rg/editor/TextBox/momPartList_MomPartList_PlmGuige_a1bf688a_75xo/placeHolder":"","momCurrentInventory_9c763386_4g0m":"当前库存","GridField/momCurrentInventory_9c763386_4g0m/editor/momCurrentInventory_9c763386_0x1c":"当前库存","GridField/momCurrentInventory_9c763386_4g0m/editor/NumberSpinner/momCurrentInventory_9c763386_0x1c/placeHolder":"","TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m/placeHolder":"","momPartList_MomPartList_CompCode_577789c0_xtny":"零件编码","GridField/momPartList_MomPartList_CompCode_577789c0_xtny/editor/momPartList_MomPartList_CompCode_577789c0_nkdo":"零件编码","GridField/momPartList_MomPartList_CompCode_577789c0_xtny/editor/TextBox/momPartList_MomPartList_CompCode_577789c0_nkdo/placeHolder":"","GridField/momPartList_MomPartList_CompName_4b96e95b_1j3x/editor/TextBox/momPartList_MomPartList_CompName_4b96e95b_q2pi/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_e4ty/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_sknl/placeHolder":"","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w/placeHolder":"","EnumField/momDocumentType_99524d13_qis8/enumData/0":"正常入库","EnumField/momDocumentType_99524d13_qis8/enumData/2":"正常出库","EnumField/momDocumentType_99524d13_qis8/enumData/4":"报损入库","EnumField/momDocumentType_99524d13_qis8/enumData/5":"报溢入库","title":"退库维护","momBJGUID_709b9055_cq2g":"部件guid","GridField/momBJGUID_709b9055_cq2g/editor/momBJGUID_709b9055_87w5":"部件guid","GridField/momBJGUID_709b9055_cq2g/editor/TextBox/momBJGUID_709b9055_87w5/placeHolder":"","momMaterialCode_8a892b28_jlkr":"物料编码","GridField/momMaterialCode_8a892b28_jlkr/editor/momMaterialCode_8a892b28_baao":"物料编码","GridField/momMaterialCode_8a892b28_jlkr/editor/TextBox/momMaterialCode_8a892b28_baao/placeHolder":"","modalcontainer_5786":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_e4ty":"退库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_e4ty/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_sknl":"退库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_e4ty/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_sknl/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_e4ty/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8524cdd4_sknl/dialogTitle":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","page-header-toolbar":"","toolBarItem-q6dt":"保存","toolBarItem-98xq":"取消","toolBarItem-ipy6":"存草稿","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomljcrkmxsym-tab-page":"零件退库明细","dgmomljcrkmxsym-component-ref":"","dgmomljcrkmxsym-tab-toolbar":"","dgmomljcrkmxsymAddButton":"新增","tabToolbarItem-8tgu":"新增","dgmomljcrkmxsymRemoveButton":"删除","tabToolbarItem-hce8":"批量选择货位","tabToolbarItem-6143":"按钮","modalcontainer_8700":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momReturnNumber_8091463d_h74t":"退库编号","TextBox/momReturnNumber_8091463d_h74t/placeHolder":"","momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m":"退库仓库","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m/placeHolder":"","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m/dialogTitle":"","momDocumentType_99524d13_qis8":"单据类型","EnumField/momDocumentType_99524d13_qis8/placeHolder":"","EnumField/momDocumentType_99524d13_qis8/enumData/3":"退库","momDocumentTime_28ec3128_18v6":"单据时间","DateBox/momDocumentTime_28ec3128_18v6/placeHolder":"","momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si":"工号","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si/placeHolder":"","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si/dialogTitle":"","momHandledBy_MomHandledBy_Name_a2d776bf_mbkw":"申请人","LookupEdit/momHandledBy_MomHandledBy_Name_a2d776bf_mbkw/placeHolder":"","LookupEdit/momHandledBy_MomHandledBy_Name_a2d776bf_mbkw/dialogTitle":"","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j":"部件图号","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x":"部件名称","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x/placeHolder":"","momNotes_f812212d_c9ri":"备注","MultiTextBox/momNotes_f812212d_c9ri/placeHolder":"","momTotalNumber_912b73d1_pa7w":"库存总数","NumberSpinner/momTotalNumber_912b73d1_pa7w/placeHolder":"","dgmomljcrkmxsym-component":"","dgmomljcrkmxsym-component-layout":"","dataGrid_dgmomljcrkmxsym":"","DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle":"","DataGrid/dataGrid_dgmomljcrkmxsym/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomljcrkmxsym/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomljcrkmxsym/OperateColumn":"操作","momPartList_MomPartList_CompName_4b96e95b_1j3x":"零件名称","GridField/momPartList_MomPartList_CompName_4b96e95b_1j3x/editor/momPartList_MomPartList_CompName_4b96e95b_q2pi":"零件名称","GridField/momPartList_MomPartList_CompName_4b96e95b_1j3x/editor/LookupEdit/momPartList_MomPartList_CompName_4b96e95b_q2pi/placeHolder":"","GridField/momPartList_MomPartList_CompName_4b96e95b_1j3x/editor/LookupEdit/momPartList_MomPartList_CompName_4b96e95b_q2pi/dialogTitle":"","momPartList_MomPartList_Drawing_70827b69_sjjq":"零件图号","GridField/momPartList_MomPartList_Drawing_70827b69_sjjq/editor/momPartList_MomPartList_Drawing_70827b69_ceao":"零件图号","GridField/momPartList_MomPartList_Drawing_70827b69_sjjq/editor/TextBox/momPartList_MomPartList_Drawing_70827b69_ceao/placeHolder":"","momPartList_MomPartList_Mrl_d6dc37e2_3f92":"材料","GridField/momPartList_MomPartList_Mrl_d6dc37e2_3f92/editor/momPartList_MomPartList_Mrl_d6dc37e2_jitf":"材料","GridField/momPartList_MomPartList_Mrl_d6dc37e2_3f92/editor/TextBox/momPartList_MomPartList_Mrl_d6dc37e2_jitf/placeHolder":"","momNumber_a6da2f1e_3wmt":"退库数量","GridField/momNumber_a6da2f1e_3wmt/editor/momNumber_a6da2f1e_x72n":"退库数量","GridField/momNumber_a6da2f1e_3wmt/editor/NumberSpinner/momNumber_a6da2f1e_x72n/placeHolder":"","momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k/editor/momPartList_MomPartList_SingleWeight_c4c94e9e_iee9":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k/editor/TextBox/momPartList_MomPartList_SingleWeight_c4c94e9e_iee9/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9":"退库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba":"退库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu":"退库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w":"退库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w/placeHolder":"","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w/dialogTitle":"","momBoxNo_e8da4a7a_i56h":"箱号","GridField/momBoxNo_e8da4a7a_i56h/editor/momBoxNo_e8da4a7a_e9oi":"箱号","GridField/momBoxNo_e8da4a7a_i56h/editor/TextBox/momBoxNo_e8da4a7a_e9oi/placeHolder":"","momNotes_de56bff2_nz31":"备注","GridField/momNotes_de56bff2_nz31/editor/momNotes_de56bff2_nfza":"备注","GridField/momNotes_de56bff2_nz31/editor/MultiTextBox/momNotes_de56bff2_nfza/placeHolder":"","HiddenContainer-form":"","helpId":"jkdHelp","LookupEdit/helpId/placeHolder":"","LookupEdit/helpId/dialogTitle":"","modalcontainer_8700_ljthhelplist_momNumber_29aaecca_e1f9":"数量","modalcontainer_8700_ljthhelplist_root-component":"","modalcontainer_8700_ljthhelplist_root-layout":"","modalcontainer_8700_ljthhelplist_query-scheme-section":"","modalcontainer_8700_ljthhelplist_Section/query-scheme-section/mainTitle":"主标题","modalcontainer_8700_ljthhelplist_Section/query-scheme-section/subTitle":"","modalcontainer_8700_ljthhelplist_query-scheme-1":"默认筛选方案","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/filterText":"筛选","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8":"ID","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00":"零件图号","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a":"工艺路线","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e":"零件编码","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1":"零件名称","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5":"零件规格","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5":"零件数量","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3":"材料","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3/placeHolder":"","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34":"重量","modalcontainer_8700_ljthhelplist_QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34/placeHolder":"","modalcontainer_8700_ljthhelplist_page-header":"","modalcontainer_8700_ljthhelplist_header-nav":"","modalcontainer_8700_ljthhelplist_header-title-container":"","modalcontainer_8700_ljthhelplist_page-header-title":"","modalcontainer_8700_ljthhelplist_title":"零件帮助列表","modalcontainer_8700_ljthhelplist_page-header-toolbar":"","modalcontainer_8700_ljthhelplist_button-add":"新增","modalcontainer_8700_ljthhelplist_button-edit":"编辑","modalcontainer_8700_ljthhelplist_button-view":"查看","modalcontainer_8700_ljthhelplist_button-delete":"删除","modalcontainer_8700_ljthhelplist_toolBarItem-plgq":"确定","modalcontainer_8700_ljthhelplist_toolBarItem-zej2":"按钮","modalcontainer_8700_ljthhelplist_page-main":"","modalcontainer_8700_ljthhelplist_data-grid-component-ref":"","modalcontainer_8700_ljthhelplist_data-grid-component":"","modalcontainer_8700_ljthhelplist_data-grid-section":"","modalcontainer_8700_ljthhelplist_Section/data-grid-section/mainTitle":"","modalcontainer_8700_ljthhelplist_Section/data-grid-section/subTitle":"","modalcontainer_8700_ljthhelplist_dataGrid":"","modalcontainer_8700_ljthhelplist_DataGrid/dataGrid/lineNumberTitle":"","modalcontainer_8700_ljthhelplist_DataGrid/dataGrid/OperateEditButton":"编辑","modalcontainer_8700_ljthhelplist_DataGrid/dataGrid/OperateDeleteButton":"删除","modalcontainer_8700_ljthhelplist_DataGrid/dataGrid/OperateColumn":"操作","modalcontainer_8700_ljthhelplist_partDrawingNumber_4e9b5cb2_vp3t":"零件图号","modalcontainer_8700_ljthhelplist_partDrawingName_bc36ada7_dxmh":"零件名称","modalcontainer_8700_ljthhelplist_momMaterial_86594f87_1uh9":"材料","modalcontainer_8700_ljthhelplist_partSpecifications_3fb80bc9_3hwx":"零件规格","modalcontainer_8700_ljthhelplist_partNumber_1da6dfac_mxn6":"零件数量","modalcontainer_8700_ljthhelplist_processRouteLine_96ff9ce9_je36":"工艺路线","modalcontainer_8700_ljthhelplist_partDrawingCode_bb236412_iybk":"零件编码"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljtkwh/" + langCode + ".json";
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
