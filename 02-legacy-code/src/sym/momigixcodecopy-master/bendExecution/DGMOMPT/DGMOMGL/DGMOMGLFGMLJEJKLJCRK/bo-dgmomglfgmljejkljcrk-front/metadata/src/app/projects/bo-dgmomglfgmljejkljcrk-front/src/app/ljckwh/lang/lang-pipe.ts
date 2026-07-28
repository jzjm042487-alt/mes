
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljckwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momDocumentState_2ee96c2a_qpgi":"单据状态","EnumField/momDocumentState_2ee96c2a_qpgi/placeHolder":"","EnumField/momDocumentState_2ee96c2a_qpgi/enumData/0":"已完成","EnumField/momDocumentState_2ee96c2a_qpgi/enumData/1":"草稿","momGoodsAllocation_a56e9294_wsee":"入库货位","GridField/momGoodsAllocation_a56e9294_wsee/editor/momGoodsAllocation_a56e9294_yn1s":"入库货位","GridField/momGoodsAllocation_a56e9294_wsee/editor/TextBox/momGoodsAllocation_a56e9294_yn1s/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_acfc0807_y2c4":"仓库名称","GridField/momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_acfc0807_y2c4/editor/momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_acfc0807_f1ku":"仓库名称","GridField/momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_acfc0807_y2c4/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_acfc0807_f1ku/placeHolder":"","TextBox/momHandledBy_MomHandledBy_Name_ff4e9a89_ecxt/placeHolder":"","TextBox/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_s19o/placeHolder":"","GridField/momPartList_MomPartList_CompName_486c60de_u102/editor/TextBox/momPartList_MomPartList_CompName_486c60de_66m8/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw/placeHolder":"","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg/placeHolder":"","modalcontainer_1537":"","button-add":"新增","button-edit":"编辑","dgmomljcrkmxsymRemoveButton":"删除","tabToolbarItem-513n":"按钮","tabToolbarItem-cny8":"按钮","momHandledBy_MomHandledBy_Name_ff4e9a89_ecxt":"申请人","LookupEdit/momHandledBy_MomHandledBy_Name_ff4e9a89_ecxt/placeHolder":"","LookupEdit/momHandledBy_MomHandledBy_Name_ff4e9a89_ecxt/dialogTitle":"","momWarehouseId_MomWarehouseId_Workshopld_7ce274dc_sasc":"数据所属车间","TextBox/momWarehouseId_MomWarehouseId_Workshopld_7ce274dc_sasc/placeHolder":"","momTotalNumber_8585f94f_7hqs":"库存总数","NumberSpinner/momTotalNumber_8585f94f_7hqs/placeHolder":"","momDocumentType_42b3c8fb_jsco":"单据类型","EnumField/momDocumentType_42b3c8fb_jsco/placeHolder":"","EnumField/momDocumentType_42b3c8fb_jsco/enumData/2":"正常出库","EnumField/momDocumentType_42b3c8fb_0kk1/enumData/3":"退库","momMaterialCode_c06e8348_qinw":"物料编码","GridField/momMaterialCode_c06e8348_qinw/editor/momMaterialCode_c06e8348_vyvw":"物料编码","GridField/momMaterialCode_c06e8348_qinw/editor/TextBox/momMaterialCode_c06e8348_vyvw/placeHolder":"","momBJGUID_b05f74c4_wdhw":"部件guid","GridField/momBJGUID_b05f74c4_wdhw/editor/momBJGUID_b05f74c4_6637":"部件guid","GridField/momBJGUID_b05f74c4_wdhw/editor/TextBox/momBJGUID_b05f74c4_6637/placeHolder":"","momMaterialCode_c06e8348_v4u0":"物料编码","GridField/momMaterialCode_c06e8348_v4u0/editor/momMaterialCode_c06e8348_7u2u":"物料编码","GridField/momMaterialCode_c06e8348_v4u0/editor/TextBox/momMaterialCode_c06e8348_7u2u/placeHolder":"","momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_s19o":"工号","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_s19o/placeHolder":"","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_s19o/dialogTitle":"","momProductionPlan_f8af019b_tgeg":"生产计划id","TextBox/momProductionPlan_f8af019b_tgeg/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件出库维护","page-header-toolbar":"","button-save":"保存","button-cancel":"取消","toolBarItem-n8ru":"存草稿","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomljcrkmxsym-tab-page":"零件出库明细","dgmomljcrkmxsym-component-ref":"","dgmomljcrkmxsym-tab-toolbar":"","tabToolbarItem-tnm4":"新增","tabToolbarItem-e7fy":"删除","tabToolbarItem-75js":"批量编辑","dgmomljcrkmxsymAddButton":"新增","tabToolbarItem-subs":"按钮","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momOutCode_f2eb51de_fiyp":"单据编号","TextBox/momOutCode_f2eb51de_fiyp/placeHolder":"","momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu":"出库仓库","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu/placeHolder":"","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu/dialogTitle":"","momDocumentType_42b3c8fb_0kk1":"单据类型","EnumField/momDocumentType_42b3c8fb_0kk1/placeHolder":"","EnumField/momDocumentType_42b3c8fb_0kk1/enumData/2":"正常出库","momHandledBy_MomHandledBy_Name_c1219947_5ohh":"申请人","LookupEdit/momHandledBy_MomHandledBy_Name_c1219947_5ohh/placeHolder":"","LookupEdit/momHandledBy_MomHandledBy_Name_c1219947_5ohh/dialogTitle":"","momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm":"工号","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm/placeHolder":"","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm/dialogTitle":"","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09":"部件图号","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero":"部件名称","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero/placeHolder":"","momDocumentTime_db28df15_fguk":"单据时间","DateBox/momDocumentTime_db28df15_fguk/placeHolder":"","momNotes_eb102186_axar":"备注","MultiTextBox/momNotes_eb102186_axar/placeHolder":"","dgmomljcrkmxsym-component":"","dgmomljcrkmxsym-component-layout":"","dataGrid_dgmomljcrkmxsym":"","DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle":"","DataGrid/dataGrid_dgmomljcrkmxsym/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomljcrkmxsym/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomljcrkmxsym/OperateColumn":"操作","momPartList_MomPartList_CompName_486c60de_u102":"零件名称","GridField/momPartList_MomPartList_CompName_486c60de_u102/editor/momPartList_MomPartList_CompName_486c60de_66m8":"零件名称","GridField/momPartList_MomPartList_CompName_486c60de_u102/editor/LookupEdit/momPartList_MomPartList_CompName_486c60de_66m8/placeHolder":"","GridField/momPartList_MomPartList_CompName_486c60de_u102/editor/LookupEdit/momPartList_MomPartList_CompName_486c60de_66m8/dialogTitle":"","momPartList_MomPartList_Drawing_b97882fa_id9z":"零件图号","GridField/momPartList_MomPartList_Drawing_b97882fa_id9z/editor/momPartList_MomPartList_Drawing_b97882fa_6xou":"零件图号","GridField/momPartList_MomPartList_Drawing_b97882fa_id9z/editor/TextBox/momPartList_MomPartList_Drawing_b97882fa_6xou/placeHolder":"","momPartList_MomPartList_CompCode_152aa73b_p4vq":"零件编码","GridField/momPartList_MomPartList_CompCode_152aa73b_p4vq/editor/momPartList_MomPartList_CompCode_152aa73b_mmlv":"零件编码","GridField/momPartList_MomPartList_CompCode_152aa73b_p4vq/editor/TextBox/momPartList_MomPartList_CompCode_152aa73b_mmlv/placeHolder":"","momPartList_MomPartList_Mrl_1b1f8f26_pc29":"材料","GridField/momPartList_MomPartList_Mrl_1b1f8f26_pc29/editor/momPartList_MomPartList_Mrl_1b1f8f26_mw5a":"材料","GridField/momPartList_MomPartList_Mrl_1b1f8f26_pc29/editor/TextBox/momPartList_MomPartList_Mrl_1b1f8f26_mw5a/placeHolder":"","momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu":"PLM零件规格","GridField/momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu/editor/momPartList_MomPartList_PlmGuige_13ffe5f4_5juk":"PLM零件规格","GridField/momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu/editor/TextBox/momPartList_MomPartList_PlmGuige_13ffe5f4_5juk/placeHolder":"","momPartList_MomPartList_SingleWeight_01aa6e84_jg09":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_01aa6e84_jg09/editor/momPartList_MomPartList_SingleWeight_01aa6e84_ore9":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_01aa6e84_jg09/editor/TextBox/momPartList_MomPartList_SingleWeight_01aa6e84_ore9/placeHolder":"","momPartList_MomPartList_RouteLine_1ac5756d_uje3":"工艺路线","GridField/momPartList_MomPartList_RouteLine_1ac5756d_uje3/editor/momPartList_MomPartList_RouteLine_1ac5756d_aym3":"工艺路线","GridField/momPartList_MomPartList_RouteLine_1ac5756d_uje3/editor/TextBox/momPartList_MomPartList_RouteLine_1ac5756d_aym3/placeHolder":"","momCurrentInventory_88224c75_kixy":"可用库存","GridField/momCurrentInventory_88224c75_kixy/editor/momCurrentInventory_88224c75_jc8n":"可用库存","GridField/momCurrentInventory_88224c75_kixy/editor/NumberSpinner/momCurrentInventory_88224c75_jc8n/placeHolder":"","momNumber_19616e9c_lghu":"出库数量","GridField/momNumber_19616e9c_lghu/editor/momNumber_19616e9c_pr63":"出库数量","GridField/momNumber_19616e9c_lghu/editor/NumberSpinner/momNumber_19616e9c_pr63/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc":"出库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw":"出库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux":"出库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg":"出库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg/placeHolder":"","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg/dialogTitle":"","momBoxNo_2e46baba_dhz0":"箱号","GridField/momBoxNo_2e46baba_dhz0/editor/momBoxNo_2e46baba_yq3q":"箱号","GridField/momBoxNo_2e46baba_dhz0/editor/TextBox/momBoxNo_2e46baba_yq3q/placeHolder":"","momNotes_25fca408_u1ro":"备注","GridField/momNotes_25fca408_u1ro/editor/momNotes_25fca408_vxf5":"备注","GridField/momNotes_25fca408_u1ro/editor/MultiTextBox/momNotes_25fca408_vxf5/placeHolder":"","HiddenContainer-form":"","helpId":"jkdHelp","LookupEdit/helpId/placeHolder":"","LookupEdit/helpId/dialogTitle":""}};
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
          const versionKey = "ljckwh/" + langCode + ".json";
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
