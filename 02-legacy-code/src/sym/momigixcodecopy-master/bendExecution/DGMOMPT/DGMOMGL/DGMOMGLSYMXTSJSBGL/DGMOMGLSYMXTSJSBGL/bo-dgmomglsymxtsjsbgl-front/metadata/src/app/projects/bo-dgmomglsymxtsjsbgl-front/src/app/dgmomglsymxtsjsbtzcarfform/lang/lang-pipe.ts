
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/dgmomglsymxtsjsbtzcarfform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momOrgsys_MomOrgsys_name_eef480ec_qerp":"名称test组织","LookupEdit/momOrgsys_MomOrgsys_name_eef480ec_qerp/placeHolder":"","LookupEdit/momOrgsys_MomOrgsys_name_eef480ec_qerp/dialogTitle":"","LookupEdit/momWorkshop_38870f62_0rz9/placeHolder":"","LookupEdit/momWorkshop_38870f62_0rz9/dialogTitle":"","momWorkshop_38870f62_0rz9":"所属车间","TextBox/momWorkshop_38870f62_0rz9/placeHolder":"","TextBox/momOrgMy_MomOrgMy_name_b7abd2ce_a11s/placeHolder":"","TextBox/momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8/placeHolder":"","momOrgMy_MomOrgMy_name_b7abd2ce_a11s":"所属车间","LookupEdit/momOrgMy_MomOrgMy_name_b7abd2ce_a11s/placeHolder":"","LookupEdit/momOrgMy_MomOrgMy_name_b7abd2ce_a11s/dialogTitle":"","TextBox/momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"设备台账维护表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-approve":"提交","button-cancel-approve":"取消提交","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p":"所属产线","LookupEdit/momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p/placeHolder":"","LookupEdit/momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p/dialogTitle":"","momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8":"所属车间","LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8/placeHolder":"","LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8/dialogTitle":"","momEquipmentNumber_9c20f833_yzxi":"设备编号","TextBox/momEquipmentNumber_9c20f833_yzxi/placeHolder":"","momTypeNumber_8365f274_47pp":"类型编号","TextBox/momTypeNumber_8365f274_47pp/placeHolder":"","momEquipmentName_cfdb8a32_3srl":"设备名称","TextBox/momEquipmentName_cfdb8a32_3srl/placeHolder":"","momTypeName_a0b69b13_gvaq":"类型名称","TextBox/momTypeName_a0b69b13_gvaq/placeHolder":"","momSpecificationModel_c806a6cc_e9pd":"规格型号","TextBox/momSpecificationModel_c806a6cc_e9pd/placeHolder":"","momEquipmentPrimarySecondary_2445bd6c_0qx0":"设备主次","TextBox/momEquipmentPrimarySecondary_2445bd6c_0qx0/placeHolder":"","momInstallationLocation_78550b8b_yac5":"安装地点","TextBox/momInstallationLocation_78550b8b_yac5/placeHolder":"","momDeviceStatus_2f9f8156_a8ea":"设备状态","TextBox/momDeviceStatus_2f9f8156_a8ea/placeHolder":"","momFunctionLocation_1b933288_hxd6":"功能位置","TextBox/momFunctionLocation_1b933288_hxd6/placeHolder":"","processingArea_f1724cf8_tcol":"加工区域","EnumField/processingArea_f1724cf8_tcol/placeHolder":"","EnumField/processingArea_f1724cf8_tcol/enumData/0":"精加工","EnumField/processingArea_f1724cf8_tcol/enumData/1":"粗加工"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymxtsjsbtzcarfform/" + langCode + ".json";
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
