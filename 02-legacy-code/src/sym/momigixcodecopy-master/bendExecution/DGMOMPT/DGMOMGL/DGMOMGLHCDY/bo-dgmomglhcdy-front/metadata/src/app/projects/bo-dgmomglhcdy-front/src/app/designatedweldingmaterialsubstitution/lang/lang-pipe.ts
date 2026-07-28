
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhcdy-front/designatedweldingmaterialsubstitution/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momMateriallD_MomMateriallD_ID_0466ebbc_gmny":"主键","TextBox/momMateriallD_MomMateriallD_ID_0466ebbc_gmny/placeHolder":"","momPartPlanld_MomPartPlanld_ID_6fd161c0_bu5d":"主键","TextBox/momPartPlanld_MomPartPlanld_ID_6fd161c0_bu5d/placeHolder":"","momMateriallD_cafff762_yziu":"物料id（基础数据维护）","TextBox/momMateriallD_cafff762_yziu/placeHolder":"","momPartPlanld_9ba3fa77_5sm0":"部件id（生产管理）","TextBox/momPartPlanld_9ba3fa77_5sm0/placeHolder":"","momSubstituteMateriallD_a0f4d40c_f7zv":"代用物料id（基础数据维护）","GridField/momSubstituteMateriallD_a0f4d40c_f7zv/editor/momSubstituteMateriallD_a0f4d40c_6mx4":"代用物料id（基础数据维护）","GridField/momSubstituteMateriallD_a0f4d40c_f7zv/editor/TextBox/momSubstituteMateriallD_a0f4d40c_6mx4/placeHolder":"","TextBox/momMateriallD_MomMateriallD_MomMaterialCode_86216cde_r5ai/placeHolder":"","momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_6f2p":"工号","TextBox/momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_6f2p/placeHolder":"","TextBox/momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6/placeHolder":"","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5/editor/TextBox/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu/placeHolder":"","toolBarItem-3vat":"添加物料","toolBarItem-mydd":"添加部件","momNotes_8beebaf5_jen1":"备注","MultiTextBox/momNotes_8beebaf5_jen1/placeHolder":"","tabToolbarItem-s71a":"焊材代用查询","momMateriallD_MomMateriallD_MomMaterialCode_86216cde_r5ai":"物料编码","LookupEdit/momMateriallD_MomMateriallD_MomMaterialCode_86216cde_r5ai/placeHolder":"","LookupEdit/momMateriallD_MomMateriallD_MomMaterialCode_86216cde_r5ai/dialogTitle":"","momMateriallD_MomMateriallD_MomMaterialName_49f8c360_pv9s":"物料名称","TextBox/momMateriallD_MomMateriallD_MomMaterialName_49f8c360_pv9s/placeHolder":"","momMateriallD_MomMateriallD_MomMark_378f9e31_jw7d":"焊材牌号","TextBox/momMateriallD_MomMateriallD_MomMark_378f9e31_jw7d/placeHolder":"","momMateriallD_MomMateriallD_MomSpecifications_87af7408_kdyb":"物料规格","TextBox/momMateriallD_MomMateriallD_MomSpecifications_87af7408_kdyb/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"指定焊材代用","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","HiddenContainer-form":"","helpId":"userHelp","LookupEdit/helpId/placeHolder":"","LookupEdit/helpId/dialogTitle":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglhcdymx-tab-page":"焊材代用信息","dgmomglhcdymx-component-ref":"","dgmomglhcdymx-tab-toolbar":"","dgmomglhcdymxAddButton":"新增","dgmomglhcdymxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"焊材信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momUseCode_8bec3ee2_i5yn":"代用编码","TextBox/momUseCode_8bec3ee2_i5yn/placeHolder":"","momSubstituteType_af30ab90_rxv1":"代用类型","EnumField/momSubstituteType_af30ab90_rxv1/placeHolder":"","EnumField/momSubstituteType_af30ab90_rxv1/enumData/0":"指定代用","EnumField/momSubstituteType_af30ab90_rxv1/enumData/1":"普通代用","EnumField/momSubstituteType_af30ab90_rxv1/enumData/2":"组合代用","momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6":"部件名称","LookupEdit/momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6/placeHolder":"","LookupEdit/momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6/dialogTitle":"","momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik":"工号","TextBox/momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik/placeHolder":"","momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d":"部件图号","TextBox/momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d/placeHolder":"","momTime_75d4f601_3h9s":"新增时间","DateBox/momTime_75d4f601_3h9s/placeHolder":"","momNotes_8beebaf5_p06z":"备注","MultiTextBox/momNotes_8beebaf5_p06z/placeHolder":"","dgmomglhcdymx-component":"","dgmomglhcdymx-component-layout":"","dataGrid_dgmomglhcdymx":"","DataGrid/dataGrid_dgmomglhcdymx/lineNumberTitle":"","DataGrid/dataGrid_dgmomglhcdymx/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglhcdymx/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglhcdymx/OperateColumn":"操作","momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5":"物料编码","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5/editor/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu":"物料编码","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5/editor/LookupEdit/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu/placeHolder":"","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5/editor/LookupEdit/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu/dialogTitle":"","momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq":"物料名称","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq/editor/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_9lgi":"物料名称","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq/editor/TextBox/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_9lgi/placeHolder":"","momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7":"物料牌号","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7/editor/momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_pbac":"物料牌号","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7/editor/TextBox/momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_pbac/placeHolder":"","momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42":"物料规格","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42/editor/momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_txc9":"物料规格","GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42/editor/TextBox/momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_txc9/placeHolder":"","momNotes_08ac6116_s66x":"备注","GridField/momNotes_08ac6116_s66x/editor/momNotes_08ac6116_4dzq":"备注","GridField/momNotes_08ac6116_s66x/editor/MultiTextBox/momNotes_08ac6116_4dzq/placeHolder":"","momTime_9cc0c11d_595e":"新增时间","GridField/momTime_9cc0c11d_595e/editor/momTime_9cc0c11d_r9v4":"新增时间","GridField/momTime_9cc0c11d_595e/editor/DateBox/momTime_9cc0c11d_r9v4/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhcdy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "designatedweldingmaterialsubstitution/" + langCode + ".json";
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
