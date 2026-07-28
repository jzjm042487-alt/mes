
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-tk-front/unweldtesymhqylist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"非常规焊缝模板","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_6772":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-okc6":"","list-filter-okc6":"","ListFilter/list-filter-okc6/91a96864-a11c-4135-b648-c886b6d6264c":"表单名称","ListFilter/list-filter-okc6/91a96864-a11c-4135-b648-c886b6d6264c/placeHolder":"","ListFilter/list-filter-okc6/43037e75-cc63-41db-8953-403168558c72":"部件类型","ListFilter/list-filter-okc6/43037e75-cc63-41db-8953-403168558c72/placeHolder":"","ListFilter/list-filter-okc6/ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f":"车间名称","ListFilter/list-filter-okc6/ffa8e7f2-b7a3-4a34-a3e6-a70158edbc4f/placeHolder":"","ListFilter/list-filter-okc6/e2f772b3-5102-48ba-8ed0-35cc65fc05a3":"制造标准","ListFilter/list-filter-okc6/e2f772b3-5102-48ba-8ed0-35cc65fc05a3/placeHolder":"","ListFilter/list-filter-okc6/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momFormInfo_91a96864_t8dg":"表单名称","momPartType_MomPartType_MomPartType_43037e75_n87p":"部件类型","momWorkShop_MomWorkShop_MomFactoryName_ffa8e7f2_xdi2":"车间名称","momMakeStandard_MomMakeStandard_MomLevelName_e2f772b3_dec9":"标准名称","momCreateEdit_CreatedBy_37b6aca6_1q2b":"创建人","momCreateEdit_CreatedOn_37b6aca6_zt7o":"创建时间","momCreateEdit_LastChangedBy_37b6aca6_7kni":"最后修改人","momCreateEdit_LastChangedOn_37b6aca6_neai":"最后修改时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momWeldType_MomWeldType_MomWeldTypeName_79e00e13_06qx":"焊缝类型","momWeldCode_b6cefd52_hapg":"焊缝编码","momWeldNum_72722659_jo2k":"焊缝数量","momWoodMaterial_MomWoodMaterial_MomMaterialQuality_462de280_5hvy":"母材材质","momWoodMaterialWJ_baf899e7_6em7":"母材外径","momWoodMaterialBH_e670d8b2_u9py":"母材壁厚","momSonMaterial_MomSonMaterial_MomMaterialQuality_dcfa4a9e_pksz":"子材材质","momSonMaterialWJ_3637e8b5_3czj":"子材外径","momSonMaterialBH_7c0d8fe6_88c9":"子材壁厚","momInspectionNode_MomInspectionNode_MomTsNode_6fce7e1c_6vq9":"探伤节点","momInspectionType_MomInspectionType_MomTsMethod_0afe9373_11po":"探伤方式","momBreakagePattern_e763ad26_mjap":"坡口形式","momWeldingMethod_0afba533_3p8w":"焊接方法","momInspectionper_dbb685a8_gdsd":"探伤比例","momCreateEdit_CreatedBy_f7581a38_gmgu":"创建人","momCreateEdit_CreatedOn_f7581a38_rjf8":"创建时间","momCreateEdit_LastChangedBy_f7581a38_g2ry":"最后修改人","momCreateEdit_LastChangedOn_f7581a38_mrgc":"最后修改时间","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/TextBox/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/TextBox/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/TextBox/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/TextBox/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_root-component":"","modalcontainer_6772_unweldtesymhqycard_root-layout":"","modalcontainer_6772_unweldtesymhqycard_page-header":"","modalcontainer_6772_unweldtesymhqycard_header-nav":"","modalcontainer_6772_unweldtesymhqycard_header-title-container":"","modalcontainer_6772_unweldtesymhqycard_page-header-title":"","modalcontainer_6772_unweldtesymhqycard_title":"非常规焊缝模板卡片","modalcontainer_6772_unweldtesymhqycard_page-header-toolbar":"","modalcontainer_6772_unweldtesymhqycard_button-add":"新增","modalcontainer_6772_unweldtesymhqycard_button-edit":"编辑","modalcontainer_6772_unweldtesymhqycard_button-save":"保存","modalcontainer_6772_unweldtesymhqycard_button-cancel":"取消","modalcontainer_6772_unweldtesymhqycard_main-container":"","modalcontainer_6772_unweldtesymhqycard_like-card-container":"","modalcontainer_6772_unweldtesymhqycard_basic-form-component-ref":"","modalcontainer_6772_unweldtesymhqycard_detail-container":"","modalcontainer_6772_unweldtesymhqycard_detail-section":"","modalcontainer_6772_unweldtesymhqycard_Section/detail-section/mainTitle":"","modalcontainer_6772_unweldtesymhqycard_Section/detail-section/subTitle":"","modalcontainer_6772_unweldtesymhqycard_detail-tab":"","modalcontainer_6772_unweldtesymhqycard_unweldtemsms-tab-page":"非常规焊缝模板明细","modalcontainer_6772_unweldtesymhqycard_unweldtemsms-component-ref":"","modalcontainer_6772_unweldtesymhqycard_unweldtemsms-tab-toolbar":"","modalcontainer_6772_unweldtesymhqycard_unweldtemsmsAddButton":"新增","modalcontainer_6772_unweldtesymhqycard_unweldtemsmsRemoveButton":"删除","modalcontainer_6772_unweldtesymhqycard_basic-form-component":"","modalcontainer_6772_unweldtesymhqycard_basic-form-section":"","modalcontainer_6772_unweldtesymhqycard_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_6772_unweldtesymhqycard_Section/basic-form-section/subTitle":"","modalcontainer_6772_unweldtesymhqycard_basic-form-layout":"","modalcontainer_6772_unweldtesymhqycard_momFormInfo_5d069d0e_0xp3":"表单名称","modalcontainer_6772_unweldtesymhqycard_TextBox/momFormInfo_5d069d0e_0xp3/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momPartType_MomPartType_MomPartType_a14f459c_jpq2":"部件类型","modalcontainer_6772_unweldtesymhqycard_LookupEdit/momPartType_MomPartType_MomPartType_a14f459c_jpq2/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_LookupEdit/momPartType_MomPartType_MomPartType_a14f459c_jpq2/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk":"车间名称","modalcontainer_6772_unweldtesymhqycard_LookupEdit/momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_LookupEdit/momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb":"制造标准","modalcontainer_6772_unweldtesymhqycard_LookupEdit/momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_LookupEdit/momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_unweldtemsms-component":"","modalcontainer_6772_unweldtesymhqycard_unweldtemsms-component-layout":"","modalcontainer_6772_unweldtesymhqycard_dataGrid_unweldtemsms":"","modalcontainer_6772_unweldtesymhqycard_DataGrid/dataGrid_unweldtemsms/lineNumberTitle":"","modalcontainer_6772_unweldtesymhqycard_DataGrid/dataGrid_unweldtemsms/OperateEditButton":"编辑","modalcontainer_6772_unweldtesymhqycard_DataGrid/dataGrid_unweldtemsms/OperateDeleteButton":"删除","modalcontainer_6772_unweldtesymhqycard_DataGrid/dataGrid_unweldtemsms/OperateColumn":"操作","modalcontainer_6772_unweldtesymhqycard_momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z":"焊缝类型","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p":"焊缝类型","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/LookupEdit/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/LookupEdit/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momWeldCode_c5ff1e58_hmjg":"焊缝编码","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldCode_c5ff1e58_hmjg/editor/momWeldCode_c5ff1e58_71np":"焊缝编码","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldCode_c5ff1e58_hmjg/editor/TextBox/momWeldCode_c5ff1e58_71np/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momWeldNum_e6145588_719n":"焊缝数量","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldNum_e6145588_719n/editor/momWeldNum_e6145588_sjae":"焊缝数量","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldNum_e6145588_719n/editor/NumberSpinner/momWeldNum_e6145588_sjae/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1":"母材材质","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t":"母材材质","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/LookupEdit/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/LookupEdit/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momWoodMaterialWJ_5ac207d3_fpl0":"母材外径","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterialWJ_5ac207d3_fpl0/editor/momWoodMaterialWJ_5ac207d3_eopq":"母材外径","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterialWJ_5ac207d3_fpl0/editor/TextBox/momWoodMaterialWJ_5ac207d3_eopq/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momWoodMaterialBH_4ee1ceb8_iw9x":"母材壁厚","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterialBH_4ee1ceb8_iw9x/editor/momWoodMaterialBH_4ee1ceb8_kgew":"母材壁厚","modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterialBH_4ee1ceb8_iw9x/editor/TextBox/momWoodMaterialBH_4ee1ceb8_kgew/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h":"子材材质","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0":"子材材质","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/LookupEdit/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/LookupEdit/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momSonMaterialWJ_2a02a411_eb7i":"子材外径","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterialWJ_2a02a411_eb7i/editor/momSonMaterialWJ_2a02a411_tg2m":"子材外径","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterialWJ_2a02a411_eb7i/editor/TextBox/momSonMaterialWJ_2a02a411_tg2m/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momSonMaterialBH_29482a36_n0qp":"子材壁厚","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterialBH_29482a36_n0qp/editor/momSonMaterialBH_29482a36_pvcr":"子材壁厚","modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterialBH_29482a36_n0qp/editor/TextBox/momSonMaterialBH_29482a36_pvcr/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj":"探伤节点","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t":"探伤节点","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/LookupEdit/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/LookupEdit/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer":"探伤方式","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz":"探伤方式","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/LookupEdit/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/LookupEdit/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/dialogTitle":"","modalcontainer_6772_unweldtesymhqycard_momBreakagePattern_c7365027_zxwz":"坡口形式","modalcontainer_6772_unweldtesymhqycard_GridField/momBreakagePattern_c7365027_zxwz/editor/momBreakagePattern_c7365027_pq49":"坡口形式","modalcontainer_6772_unweldtesymhqycard_GridField/momBreakagePattern_c7365027_zxwz/editor/TextBox/momBreakagePattern_c7365027_pq49/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momWeldingMethod_7418da97_38o4":"焊接方法","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldingMethod_7418da97_38o4/editor/momWeldingMethod_7418da97_effg":"焊接方法","modalcontainer_6772_unweldtesymhqycard_GridField/momWeldingMethod_7418da97_38o4/editor/TextBox/momWeldingMethod_7418da97_effg/placeHolder":"","modalcontainer_6772_unweldtesymhqycard_momInspectionper_95c47cd3_nnpi":"探伤比例","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionper_95c47cd3_nnpi/editor/momInspectionper_95c47cd3_edlb":"探伤比例","modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionper_95c47cd3_nnpi/editor/TextBox/momInspectionper_95c47cd3_edlb/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-tk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "unweldtesymhqylist/" + langCode + ".json";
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
