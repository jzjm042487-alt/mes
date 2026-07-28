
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-tk-front/unweldtesymhqycard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/TextBox/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/placeHolder":"","GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/TextBox/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/placeHolder":"","GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/TextBox/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/placeHolder":"","GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/TextBox/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"非常规焊缝模板卡片","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","unweldtemsms-tab-page":"非常规焊缝模板明细","unweldtemsms-component-ref":"","unweldtemsms-tab-toolbar":"","unweldtemsmsAddButton":"新增","unweldtemsmsRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momFormInfo_5d069d0e_0xp3":"表单名称","TextBox/momFormInfo_5d069d0e_0xp3/placeHolder":"","momPartType_MomPartType_MomPartType_a14f459c_jpq2":"部件类型","LookupEdit/momPartType_MomPartType_MomPartType_a14f459c_jpq2/placeHolder":"","LookupEdit/momPartType_MomPartType_MomPartType_a14f459c_jpq2/dialogTitle":"","momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk":"车间名称","LookupEdit/momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk/placeHolder":"","LookupEdit/momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk/dialogTitle":"","momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb":"制造标准","LookupEdit/momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb/placeHolder":"","LookupEdit/momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb/dialogTitle":"","unweldtemsms-component":"","unweldtemsms-component-layout":"","dataGrid_unweldtemsms":"","DataGrid/dataGrid_unweldtemsms/lineNumberTitle":"","DataGrid/dataGrid_unweldtemsms/OperateEditButton":"编辑","DataGrid/dataGrid_unweldtemsms/OperateDeleteButton":"删除","DataGrid/dataGrid_unweldtemsms/OperateColumn":"操作","momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z":"焊缝类型","GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p":"焊缝类型","GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/LookupEdit/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p/placeHolder":"","GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/LookupEdit/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p/dialogTitle":"","momWeldCode_c5ff1e58_hmjg":"焊缝编码","GridField/momWeldCode_c5ff1e58_hmjg/editor/momWeldCode_c5ff1e58_71np":"焊缝编码","GridField/momWeldCode_c5ff1e58_hmjg/editor/TextBox/momWeldCode_c5ff1e58_71np/placeHolder":"","momWeldNum_e6145588_719n":"焊缝数量","GridField/momWeldNum_e6145588_719n/editor/momWeldNum_e6145588_sjae":"焊缝数量","GridField/momWeldNum_e6145588_719n/editor/NumberSpinner/momWeldNum_e6145588_sjae/placeHolder":"","momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1":"母材材质","GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t":"母材材质","GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/LookupEdit/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/placeHolder":"","GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/LookupEdit/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/dialogTitle":"","momWoodMaterialWJ_5ac207d3_fpl0":"母材外径","GridField/momWoodMaterialWJ_5ac207d3_fpl0/editor/momWoodMaterialWJ_5ac207d3_eopq":"母材外径","GridField/momWoodMaterialWJ_5ac207d3_fpl0/editor/TextBox/momWoodMaterialWJ_5ac207d3_eopq/placeHolder":"","momWoodMaterialBH_4ee1ceb8_iw9x":"母材壁厚","GridField/momWoodMaterialBH_4ee1ceb8_iw9x/editor/momWoodMaterialBH_4ee1ceb8_kgew":"母材壁厚","GridField/momWoodMaterialBH_4ee1ceb8_iw9x/editor/TextBox/momWoodMaterialBH_4ee1ceb8_kgew/placeHolder":"","momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h":"子材材质","GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0":"子材材质","GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/LookupEdit/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/placeHolder":"","GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/LookupEdit/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/dialogTitle":"","momSonMaterialWJ_2a02a411_eb7i":"子材外径","GridField/momSonMaterialWJ_2a02a411_eb7i/editor/momSonMaterialWJ_2a02a411_tg2m":"子材外径","GridField/momSonMaterialWJ_2a02a411_eb7i/editor/TextBox/momSonMaterialWJ_2a02a411_tg2m/placeHolder":"","momSonMaterialBH_29482a36_n0qp":"子材壁厚","GridField/momSonMaterialBH_29482a36_n0qp/editor/momSonMaterialBH_29482a36_pvcr":"子材壁厚","GridField/momSonMaterialBH_29482a36_n0qp/editor/TextBox/momSonMaterialBH_29482a36_pvcr/placeHolder":"","momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj":"探伤节点","GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t":"探伤节点","GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/LookupEdit/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/placeHolder":"","GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/LookupEdit/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/dialogTitle":"","momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer":"探伤方式","GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz":"探伤方式","GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/LookupEdit/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/placeHolder":"","GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/LookupEdit/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/dialogTitle":"","momBreakagePattern_c7365027_zxwz":"坡口形式","GridField/momBreakagePattern_c7365027_zxwz/editor/momBreakagePattern_c7365027_pq49":"坡口形式","GridField/momBreakagePattern_c7365027_zxwz/editor/TextBox/momBreakagePattern_c7365027_pq49/placeHolder":"","momWeldingMethod_7418da97_38o4":"焊接方法","GridField/momWeldingMethod_7418da97_38o4/editor/momWeldingMethod_7418da97_effg":"焊接方法","GridField/momWeldingMethod_7418da97_38o4/editor/TextBox/momWeldingMethod_7418da97_effg/placeHolder":"","momInspectionper_95c47cd3_nnpi":"探伤比例","GridField/momInspectionper_95c47cd3_nnpi/editor/momInspectionper_95c47cd3_edlb":"探伤比例","GridField/momInspectionper_95c47cd3_nnpi/editor/TextBox/momInspectionper_95c47cd3_edlb/placeHolder":""}};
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
          const versionKey = "unweldtesymhqycard/" + langCode + ".json";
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
