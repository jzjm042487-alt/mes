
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljrkwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib/placeHolder":"","TextBox/momHandledBy_MomHandledBy_Name_ae106936_1d9z/placeHolder":"","TextBox/momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_kpe9/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_pymd/placeHolder":"","EnumField/momDocumentType_d10633e0_yc2w/enumData/1":"报溢入库","modalcontainer_3473":"","button-add":"新增","dgmomljcrkmxsymRemoveButton":"删除","momDocumentState_6efc6d46_m25h":"单据状态","EnumField/momDocumentState_6efc6d46_m25h/placeHolder":"","EnumField/momDocumentState_6efc6d46_m25h/enumData/0":"已完成","EnumField/momDocumentState_6efc6d46_m25h/enumData/1":"草稿","momHandledBy_MomHandledBy_Name_ae106936_1d9z":"经手人","LookupEdit/momHandledBy_MomHandledBy_Name_ae106936_1d9z/placeHolder":"","LookupEdit/momHandledBy_MomHandledBy_Name_ae106936_1d9z/dialogTitle":"","TextBox/momHandledBy_MomHandledBy_Name_3eed1d08_1rll/placeHolder":"","momCode_57584e47_7ha7":"单据编号","TextBox/momCode_57584e47_7ha7/placeHolder":"","GridField/momPartList_MomPartList_CompName_0941fbf1_k4wz/editor/TextBox/momPartList_MomPartList_CompName_0941fbf1_upr8/placeHolder":"","helpId2":"jkdHelp2","LookupEdit/helpId2/placeHolder":"","LookupEdit/helpId2/dialogTitle":"","GridField/momBoxNo_487447b1_yn40/editor/LookupEdit/momBoxNo_487447b1_9rg4/placeHolder":"","GridField/momBoxNo_487447b1_yn40/editor/LookupEdit/momBoxNo_487447b1_9rg4/dialogTitle":"","modalcontainer_6512":"","momPartList_MomPartList_CompCode_74e7e231_r09s":"零件编码","GridField/momPartList_MomPartList_CompCode_74e7e231_r09s/editor/momPartList_MomPartList_CompCode_74e7e231_enuw":"零件编码","GridField/momPartList_MomPartList_CompCode_74e7e231_r09s/editor/TextBox/momPartList_MomPartList_CompCode_74e7e231_enuw/placeHolder":"","momMaterialCode_70dcc4b7_99u9":"零件编码","GridField/momMaterialCode_70dcc4b7_99u9/editor/momMaterialCode_70dcc4b7_hmt5":"零件编码","GridField/momMaterialCode_70dcc4b7_99u9/editor/TextBox/momMaterialCode_70dcc4b7_hmt5/placeHolder":"","momMaterialCode_70dcc4b7_fx4e":"物料编码","GridField/momMaterialCode_70dcc4b7_fx4e/editor/momMaterialCode_70dcc4b7_k1hp":"物料编码","GridField/momMaterialCode_70dcc4b7_fx4e/editor/TextBox/momMaterialCode_70dcc4b7_k1hp/placeHolder":"","momBJGUID_37e01591_0qwz":"部件guid","GridField/momBJGUID_37e01591_0qwz/editor/momBJGUID_37e01591_kfrn":"部件guid","GridField/momBJGUID_37e01591_0qwz/editor/TextBox/momBJGUID_37e01591_kfrn/placeHolder":"","momPartList_MomPartList_SsbjGuid_0c30362e_roex":"所属部件GUID","GridField/momPartList_MomPartList_SsbjGuid_0c30362e_roex/editor/momPartList_MomPartList_SsbjGuid_0c30362e_r0ez":"所属部件GUID","GridField/momPartList_MomPartList_SsbjGuid_0c30362e_roex/editor/TextBox/momPartList_MomPartList_SsbjGuid_0c30362e_r0ez/placeHolder":"","momMaterialCode_70dcc4b7_sl8c":"物料编码","GridField/momMaterialCode_70dcc4b7_sl8c/editor/momMaterialCode_70dcc4b7_y7tf":"物料编码","GridField/momMaterialCode_70dcc4b7_sl8c/editor/TextBox/momMaterialCode_70dcc4b7_y7tf/placeHolder":"","momBJGUID_37e01591_qc08":"部件guid","GridField/momBJGUID_37e01591_qc08/editor/momBJGUID_37e01591_l70c":"部件guid","GridField/momBJGUID_37e01591_qc08/editor/TextBox/momBJGUID_37e01591_l70c/placeHolder":"","TextBox/momManufacturers_7fd9872b_yzbh/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_kpe9":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_kpe9/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_pymd":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_kpe9/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_pymd/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_kpe9/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_70068022_pymd/dialogTitle":"","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum/placeHolder":"","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk/editor/LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum/dialogTitle":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件入库维护","page-header-toolbar":"","button-save":"保存","button-cancel":"取消","button-edit":"存草稿","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomljcrkmxsym-tab-page":"零件入库明细","dgmomljcrkmxsym-component-ref":"","dgmomljcrkmxsym-tab-toolbar":"","dgmomljcrkmxsymAddButton":"新增","tabToolbarItem-8sof":"新增","tabToolbarItem-s8ow":"删除","tabToolbarItem-9d0t":"批量选择货位","tabToolbarItem-eplu":"按钮","modalcontainer_5248":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib":"仓库名称","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib/placeHolder":"","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib/dialogTitle":"","momManufacturers_7fd9872b_yzbh":"厂商","LookupEdit/momManufacturers_7fd9872b_yzbh/placeHolder":"","LookupEdit/momManufacturers_7fd9872b_yzbh/dialogTitle":"","momDocumentType_d10633e0_yc2w":"单据类型","EnumField/momDocumentType_d10633e0_yc2w/placeHolder":"","EnumField/momDocumentType_d10633e0_yc2w/enumData/0":"正常入库","momDocumentTime_e41db02d_1h1d":"单据时间","DateBox/momDocumentTime_e41db02d_1h1d/placeHolder":"","momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox":"工号","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox/placeHolder":"","LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox/dialogTitle":"","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3":"部件图号","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1":"部件名称","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1/placeHolder":"","momNotes_4f4e0ae2_8w8i":"备注","MultiTextBox/momNotes_4f4e0ae2_8w8i/placeHolder":"","momHandledBy_MomHandledBy_Name_3eed1d08_1rll":"经手人","LookupEdit/momHandledBy_MomHandledBy_Name_3eed1d08_1rll/placeHolder":"","LookupEdit/momHandledBy_MomHandledBy_Name_3eed1d08_1rll/dialogTitle":"","momTotalNumber_f7752510_czbi":"库存总数","NumberSpinner/momTotalNumber_f7752510_czbi/placeHolder":"","dgmomljcrkmxsym-component":"","dgmomljcrkmxsym-component-layout":"","dataGrid_dgmomljcrkmxsym":"","DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle":"","DataGrid/dataGrid_dgmomljcrkmxsym/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomljcrkmxsym/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomljcrkmxsym/OperateColumn":"操作","momPartList_MomPartList_CompName_0941fbf1_k4wz":"零件名称","GridField/momPartList_MomPartList_CompName_0941fbf1_k4wz/editor/momPartList_MomPartList_CompName_0941fbf1_upr8":"零件名称","GridField/momPartList_MomPartList_CompName_0941fbf1_k4wz/editor/LookupEdit/momPartList_MomPartList_CompName_0941fbf1_upr8/placeHolder":"","GridField/momPartList_MomPartList_CompName_0941fbf1_k4wz/editor/LookupEdit/momPartList_MomPartList_CompName_0941fbf1_upr8/dialogTitle":"","momPartList_MomPartList_CompCode_74e7e231_uuf9":"零件编码","GridField/momPartList_MomPartList_CompCode_74e7e231_uuf9/editor/momPartList_MomPartList_CompCode_74e7e231_em9f":"零件编码","GridField/momPartList_MomPartList_CompCode_74e7e231_uuf9/editor/TextBox/momPartList_MomPartList_CompCode_74e7e231_em9f/placeHolder":"","momPartList_MomPartList_Drawing_389b0f8b_uyzd":"零件图号","GridField/momPartList_MomPartList_Drawing_389b0f8b_uyzd/editor/momPartList_MomPartList_Drawing_389b0f8b_sh6a":"零件图号","GridField/momPartList_MomPartList_Drawing_389b0f8b_uyzd/editor/TextBox/momPartList_MomPartList_Drawing_389b0f8b_sh6a/placeHolder":"","momPartList_MomPartList_Mrl_d150bff6_vq8f":"材料","GridField/momPartList_MomPartList_Mrl_d150bff6_vq8f/editor/momPartList_MomPartList_Mrl_d150bff6_ecox":"材料","GridField/momPartList_MomPartList_Mrl_d150bff6_vq8f/editor/TextBox/momPartList_MomPartList_Mrl_d150bff6_ecox/placeHolder":"","momPartList_MomPartList_PlmGuige_9761f4ec_ln4j":"规格","GridField/momPartList_MomPartList_PlmGuige_9761f4ec_ln4j/editor/momPartList_MomPartList_PlmGuige_9761f4ec_22or":"规格","GridField/momPartList_MomPartList_PlmGuige_9761f4ec_ln4j/editor/TextBox/momPartList_MomPartList_PlmGuige_9761f4ec_22or/placeHolder":"","momPartList_MomPartList_RouteLine_ed2a4645_hy4e":"工艺路线","GridField/momPartList_MomPartList_RouteLine_ed2a4645_hy4e/editor/momPartList_MomPartList_RouteLine_ed2a4645_8naw":"工艺路线","GridField/momPartList_MomPartList_RouteLine_ed2a4645_hy4e/editor/TextBox/momPartList_MomPartList_RouteLine_ed2a4645_8naw/placeHolder":"","momPartList_MomPartList_SingleWeight_9f1019f1_rv2j":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_9f1019f1_rv2j/editor/momPartList_MomPartList_SingleWeight_9f1019f1_eg2k":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_9f1019f1_rv2j/editor/TextBox/momPartList_MomPartList_SingleWeight_9f1019f1_eg2k/placeHolder":"","momCurrentInventory_f5b0eae2_3v8g":"当前库存","GridField/momCurrentInventory_f5b0eae2_3v8g/editor/momCurrentInventory_f5b0eae2_r7zz":"当前库存","GridField/momCurrentInventory_f5b0eae2_3v8g/editor/NumberSpinner/momCurrentInventory_f5b0eae2_r7zz/placeHolder":"","momNumber_5e7b061b_buek":"入库数量","GridField/momNumber_5e7b061b_buek/editor/momNumber_5e7b061b_raq8":"入库数量","GridField/momNumber_5e7b061b_buek/editor/NumberSpinner/momNumber_5e7b061b_raq8/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_0s3l":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_0s3l/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_0s3l/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk":"入库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum":"入库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_ewum/placeHolder":"","momBoxNo_487447b1_yn40":"箱号","GridField/momBoxNo_487447b1_yn40/editor/momBoxNo_487447b1_9rg4":"箱号","GridField/momBoxNo_487447b1_yn40/editor/TextBox/momBoxNo_487447b1_9rg4/placeHolder":"","momNotes_799a8c7c_57ww":"备注","GridField/momNotes_799a8c7c_57ww/editor/momNotes_799a8c7c_dd4d":"备注","GridField/momNotes_799a8c7c_57ww/editor/MultiTextBox/momNotes_799a8c7c_dd4d/placeHolder":"","HiddenContainer-form":"","helpId":"jkdHelp","LookupEdit/helpId/placeHolder":"","LookupEdit/helpId/dialogTitle":"","modalcontainer_5248_ljthhelplist_momNumber_29aaecca_e1f9":"数量","modalcontainer_5248_ljthhelplist_root-component":"","modalcontainer_5248_ljthhelplist_root-layout":"","modalcontainer_5248_ljthhelplist_query-scheme-section":"","modalcontainer_5248_ljthhelplist_Section/query-scheme-section/mainTitle":"主标题","modalcontainer_5248_ljthhelplist_Section/query-scheme-section/subTitle":"","modalcontainer_5248_ljthhelplist_query-scheme-1":"默认筛选方案","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/filterText":"筛选","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8":"ID","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00":"零件图号","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a":"工艺路线","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e":"零件编码","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1":"零件名称","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5":"零件规格","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5":"零件数量","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3":"材料","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3/placeHolder":"","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34":"重量","modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34/placeHolder":"","modalcontainer_5248_ljthhelplist_page-header":"","modalcontainer_5248_ljthhelplist_header-nav":"","modalcontainer_5248_ljthhelplist_header-title-container":"","modalcontainer_5248_ljthhelplist_page-header-title":"","modalcontainer_5248_ljthhelplist_title":"零件帮助列表","modalcontainer_5248_ljthhelplist_page-header-toolbar":"","modalcontainer_5248_ljthhelplist_button-add":"新增","modalcontainer_5248_ljthhelplist_button-edit":"编辑","modalcontainer_5248_ljthhelplist_button-view":"查看","modalcontainer_5248_ljthhelplist_button-delete":"删除","modalcontainer_5248_ljthhelplist_toolBarItem-plgq":"确定","modalcontainer_5248_ljthhelplist_toolBarItem-zej2":"按钮","modalcontainer_5248_ljthhelplist_page-main":"","modalcontainer_5248_ljthhelplist_data-grid-component-ref":"","modalcontainer_5248_ljthhelplist_data-grid-component":"","modalcontainer_5248_ljthhelplist_data-grid-section":"","modalcontainer_5248_ljthhelplist_Section/data-grid-section/mainTitle":"","modalcontainer_5248_ljthhelplist_Section/data-grid-section/subTitle":"","modalcontainer_5248_ljthhelplist_dataGrid":"","modalcontainer_5248_ljthhelplist_DataGrid/dataGrid/lineNumberTitle":"","modalcontainer_5248_ljthhelplist_DataGrid/dataGrid/OperateEditButton":"编辑","modalcontainer_5248_ljthhelplist_DataGrid/dataGrid/OperateDeleteButton":"删除","modalcontainer_5248_ljthhelplist_DataGrid/dataGrid/OperateColumn":"操作","modalcontainer_5248_ljthhelplist_partDrawingNumber_4e9b5cb2_vp3t":"零件图号","modalcontainer_5248_ljthhelplist_partDrawingName_bc36ada7_dxmh":"零件名称","modalcontainer_5248_ljthhelplist_momMaterial_86594f87_1uh9":"材料","modalcontainer_5248_ljthhelplist_partSpecifications_3fb80bc9_3hwx":"零件规格","modalcontainer_5248_ljthhelplist_partNumber_1da6dfac_mxn6":"零件数量","modalcontainer_5248_ljthhelplist_processRouteLine_96ff9ce9_je36":"工艺路线","modalcontainer_5248_ljthhelplist_partDrawingCode_bb236412_iybk":"零件编码"}};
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
          const versionKey = "ljrkwh/" + langCode + ".json";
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
