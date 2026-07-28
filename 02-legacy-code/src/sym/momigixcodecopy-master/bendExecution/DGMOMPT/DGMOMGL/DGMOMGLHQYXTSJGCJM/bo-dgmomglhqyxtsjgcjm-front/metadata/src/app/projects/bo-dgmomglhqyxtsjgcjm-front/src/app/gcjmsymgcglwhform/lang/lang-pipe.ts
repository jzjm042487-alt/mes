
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmsymgcglwhform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momAffiliatedCompany_1423ffd9_8ugq":"所属公司","LookupEdit/momAffiliatedCompany_1423ffd9_8ugq/placeHolder":"","LookupEdit/momAffiliatedCompany_1423ffd9_8ugq/dialogTitle":"","associatedArea_AssociatedArea_MomBaseName_4ae78f2d_ghod":"所属基地","LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_ghod/placeHolder":"","LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_ghod/dialogTitle":"","TextBox/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/placeHolder":"","momAffiliatedBase_55cd95b9_ryw3":"所属基地","LookupEdit/momAffiliatedBase_55cd95b9_ryw3/placeHolder":"","LookupEdit/momAffiliatedBase_55cd95b9_ryw3/dialogTitle":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工厂管理维护表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momFactoryCode_3c4fce08_1n42":"工厂编码","TextBox/momFactoryCode_3c4fce08_1n42/placeHolder":"","momFactoryName_c306b650_y533":"工厂名称","TextBox/momFactoryName_c306b650_y533/placeHolder":"","momFactoryShortName_2d4f190b_eshj":"工厂短名","TextBox/momFactoryShortName_2d4f190b_eshj/placeHolder":"","momFactoryType_53fc1b37_pvfm":"工厂类型","TextBox/momFactoryType_53fc1b37_pvfm/placeHolder":"","momFactoryAddress_ea7ef11e_zesm":"工厂地址","TextBox/momFactoryAddress_ea7ef11e_zesm/placeHolder":"","associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9":"所属基地","LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/placeHolder":"","LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gcjmsymgcglwhform/" + langCode + ".json";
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
